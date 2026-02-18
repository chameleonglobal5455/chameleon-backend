package com.chameleonglobal.chameleonsetsearchengine.service;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.Constants;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetsearchengine.domain.model.CompanyCom;
import com.chameleonglobal.chameleonsetsearchengine.domain.model.CompanymarketplaceCmp;
import com.chameleonglobal.chameleonsetsearchengine.domain.model.CompanyuserCou;
import com.chameleonglobal.chameleonsetsearchengine.domain.redis.CalculatedPrice;
import com.chameleonglobal.chameleonsetsearchengine.domain.redis.CurrencyConvert;
import com.chameleonglobal.chameleonsetsearchengine.domain.redis.Money;
import com.chameleonglobal.chameleonsetsearchengine.exception.ChameleonException;
import com.chameleonglobal.chameleonsetsearchengine.repository.CalculatedPriceRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyComRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyuserCouRepository;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Component
@Slf4j
public class CalculatePrice implements Serializable {
    @Setter
    private Constants.PRODUCT_TYPE productType;
    @Setter
    private UUID companyId;
    @Setter
    private UUID userId;
    @Setter
    private Money net;
    @Getter
    private Money sales;
    @Getter
    private CalculatedPrice calculatedPrice;
    final CompanyComRepository companyComRepository;
    final CompanyuserCouRepository companyuserCouRepository;
    final CurrencyConvertService currencyConvertService;
    final CalculatedPriceRepository calculatedPriceRepository;
    private CompanyCom companyCom;
    private CompanyuserCou companyuserCou;

    public CalculatePrice(CompanyComRepository companyComRepository, CompanyuserCouRepository companyuserCouRepository, CurrencyConvertService currencyConvertService, CalculatedPriceRepository calculatedPriceRepository) {
        this.companyComRepository = companyComRepository;
        this.companyuserCouRepository = companyuserCouRepository;
        this.currencyConvertService = currencyConvertService;
        this.calculatedPriceRepository = calculatedPriceRepository;
    }

    public synchronized void calculate() {
        if (productType == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Product type is null");

        //Now we need to get hte company information to get all markup values to the client
        if ((this.companyCom == null) || (!this.companyCom.getId().getComId().equals(companyId))) {
            this.companyCom = companyComRepository.findByCompanyCom(companyId, (long) 0);
            if (this.companyCom == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found.");
        }

        if (this.userId != null) {
            if ((this.companyuserCou == null) || (!this.companyuserCou.getId().getCouId().equals(userId))) {
                companyuserCou = companyuserCouRepository.findByCouId(userId);
                if (companyuserCou == null)
                    throw new ChameleonException(HttpStatus.NOT_FOUND, "Company User Not Found.");
            }
        }

        this.calculatedPrice = new CalculatedPrice();
        this.calculatedPrice.setCompositions(new ArrayList<>());
        this.calculatedPrice.setProductType(productType);

        this.calculatedPrice.setNet(this.net);
        this.calculatedPrice.setRate(0.0);

        //We need to check if we have the Rate Conversion, if we have we need to get the RATE with Process
        if (!companyCom.getComSalesCurrency().equals(net.getCurrency())) {
            CurrencyConvert currencyConvert = currencyConvertService.searchCurrencyConvert(net.getCurrency(), companyCom.getComSalesCurrency());
            this.calculatedPrice.setRate(currencyConvert.getAmount());
        }

        double finalPrice = net.getAmount();

        if (this.calculatedPrice.getRate() != 0.0)
            finalPrice = finalPrice * this.calculatedPrice.getRate();

        //If he have the user informed, we will get the mkp by user, if the user it's now informed we need to get the B2C mkp
        DefaultRecord.MarkupConfig markupConfig;
        if (companyuserCou == null) {
            markupConfig = markupConfigB2C(companyCom);
        } else {
            markupConfig = markupConfig(companyCom);
        }

        finalPrice = calculatedPrice(companyCom.getId().getComId().toString(), markupConfig, finalPrice, Constants.CALCULATED_TYPE.MARKUP.code);

        //Now we need to check if we have any commission inside Company and User
        DefaultRecord.MarkupConfig configCompany = commissionMarkupConfig(companyCom);
        finalPrice = calculatedPrice(companyCom.getId().getComId().toString(), configCompany, finalPrice, Constants.CALCULATED_TYPE.COMMISSION.code);

        if (companyuserCou != null) {
            DefaultRecord.MarkupConfig configCompanyUser = commissionMarkupConfig(companyuserCou);
            finalPrice = calculatedPrice(companyCom.getId().getComId().toString(), configCompanyUser, finalPrice, Constants.CALCULATED_TYPE.COMMISSION_USER.code);
        }

        this.calculatedPrice.setSales(new Money(
                null,
                companyCom.getComSalesCurrency(),
                finalPrice
        ));

        //We will save on Redis to send back to the user
        this.calculatedPrice.setId(UUID.randomUUID().toString());

        this.calculatedPriceRepository.save(this.calculatedPrice);
        this.calculatedPriceRepository.setExpiration(this.calculatedPrice.getId(), (long) 3, TimeUnit.HOURS);
    }

    public double calculatedPrice(String companyId, DefaultRecord.MarkupConfig markupConfig, double finalPrice, String calculatedType) {
        if (markupConfig != null) {
            if (markupConfig.mkpValue().doubleValue() > 0.0) {
                double markupCalculated = finalPrice;

                //Markup Price
                if (markupConfig.mkpType().equals(Constants.MARKUP_TYPE.PERCENT.code)) {
                    /* Cal => (net value / (1 - (percent value / 100)) */
                    finalPrice = new BigDecimal(finalPrice / (1 - (markupConfig.mkpValue().doubleValue() / 100)))
                            .setScale(2, RoundingMode.HALF_UP).doubleValue();

                    //Round by 2
                    markupCalculated = (finalPrice - markupCalculated);
                } else if (markupConfig.mkpType().equals(Constants.MARKUP_TYPE.AMOUNT.code)) {
                    //We need to sum the value into the total
                    finalPrice += markupConfig.mkpValue().doubleValue();

                    markupCalculated = markupConfig.mkpValue().doubleValue();
                } else {
                    throw new ChameleonException(HttpStatus.NOT_FOUND, "Markup Type Not Found.");
                }

                this.calculatedPrice.getCompositions().add(new CalculatedPrice.Composition(
                        companyId,
                        calculatedType,
                        markupConfig.mkpType(),
                        markupConfig.mkpValue().doubleValue(),
                        markupCalculated
                ));
            }
        }

        return finalPrice;
    }

    private DefaultRecord.MarkupConfig markupConfig(CompanyCom companyCom) {
        return switch (this.productType) {
            case TICKET -> new DefaultRecord.MarkupConfig(companyCom.getComMkpTicketType(), companyCom.getComMkpTicketValue());
            case TOUR -> new DefaultRecord.MarkupConfig(companyCom.getComMkpTourType(), companyCom.getComMkpTourValue());
            case HOTEL -> new DefaultRecord.MarkupConfig(companyCom.getComMkpHotelType(), companyCom.getComMkpHotelValue());
            case TRANSFER -> new DefaultRecord.MarkupConfig(companyCom.getComMkpTransferType(), companyCom.getComMkpTransferValue());
            case FLIGHT -> new DefaultRecord.MarkupConfig(companyCom.getComMkpFlightType(), companyCom.getComMkpFlightValue());
        };
    }

    private DefaultRecord.MarkupConfig markupConfigB2C(CompanyCom companyCom) {
        return switch (this.productType) {
            case TICKET -> new DefaultRecord.MarkupConfig(companyCom.getComMkpB2CTicketType(), companyCom.getComMkpB2CTicketValue());
            case TOUR -> new DefaultRecord.MarkupConfig(companyCom.getComMkpB2CTourType(), companyCom.getComMkpB2CTourValue());
            case HOTEL -> new DefaultRecord.MarkupConfig(companyCom.getComMkpB2CHotelType(), companyCom.getComMkpB2CHotelValue());
            case TRANSFER -> new DefaultRecord.MarkupConfig(companyCom.getComMkpB2CTransferType(), companyCom.getComMkpB2CTransferValue());
            case FLIGHT -> new DefaultRecord.MarkupConfig(companyCom.getComMkpB2CFlightType(), companyCom.getComMkpB2CFlightValue());
        };
    }

    public DefaultRecord.MarkupConfig commissionMarkupConfig(Object object) {
        if (object instanceof CompanyCom companyCom) {
            return switch (this.productType) {
                case TICKET -> new DefaultRecord.MarkupConfig(companyCom.getComCommTicketType(), companyCom.getComCommTicketValue());
                case TOUR -> new DefaultRecord.MarkupConfig(companyCom.getComCommTourType(), companyCom.getComCommTourValue());
                case HOTEL -> new DefaultRecord.MarkupConfig(companyCom.getComCommHotelType(), companyCom.getComCommHotelValue());
                case TRANSFER -> new DefaultRecord.MarkupConfig(companyCom.getComCommTransferType(), companyCom.getComCommTransferValue());
                case FLIGHT -> new DefaultRecord.MarkupConfig(companyCom.getComCommFlightType(), companyCom.getComCommFlightValue());
            };
        } else if (object instanceof CompanyuserCou companyuserCou) {
            return switch (this.productType) {
                case TICKET -> new DefaultRecord.MarkupConfig(companyuserCou.getCouCommTicketType(), companyuserCou.getCouCommTicketValue());
                case TOUR -> new DefaultRecord.MarkupConfig(companyuserCou.getCouCommTourType(), companyuserCou.getCouCommTourValue());
                case HOTEL -> new DefaultRecord.MarkupConfig(companyuserCou.getCouCommHotelType(), companyuserCou.getCouCommHotelValue());
                case TRANSFER -> new DefaultRecord.MarkupConfig(companyuserCou.getCouCommTransferType(), companyuserCou.getCouCommTransferValue());
                case FLIGHT -> new DefaultRecord.MarkupConfig(companyuserCou.getCouCommFlightType(), companyuserCou.getCouCommFlightValue());
            };
        } else if (object instanceof CompanymarketplaceCmp companymarketplaceCmp) {
            return switch (this.productType) {
                case TICKET -> new DefaultRecord.MarkupConfig(companymarketplaceCmp.getCmpMkpTicketType(), companymarketplaceCmp.getCmpMkpTicketValue());
                case TOUR -> new DefaultRecord.MarkupConfig(companymarketplaceCmp.getCmpMkpTourType(), companymarketplaceCmp.getCmpMkpTourValue());
                case HOTEL -> new DefaultRecord.MarkupConfig(companymarketplaceCmp.getCmpMkpHotelType(), companymarketplaceCmp.getCmpMkpHotelValue());
                case TRANSFER -> new DefaultRecord.MarkupConfig(companymarketplaceCmp.getCmpMkpTransferType(), companymarketplaceCmp.getCmpMkpTransferValue());
                case FLIGHT -> new DefaultRecord.MarkupConfig(companymarketplaceCmp.getCmpMkpFlightType(), companymarketplaceCmp.getCmpMkpFlightValue());
            };
        }

        return null;
    }
}
