package com.chameleonglobal.chameleonsetsearchengine.service;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail.DailyTourDetailsRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelCancellationPolicy.CancellationPolicyRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SearchAvailRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.DailyTourAvailAsyncWithPaginationResponse;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.transferAvail.TransferAvailRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.model.*;
import com.chameleonglobal.chameleonsetsearchengine.exception.ChameleonException;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyComRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyintegratorCinRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyuserCouRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.SuppliercitySciRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
public abstract class MainChameleonService {
    @Value("${spring.key.environment}")
    private String ENVIRONMENT;

    protected DefaultRecord.ChameleonConnectionParameters chameleonConnectionParameters;

    protected String companyId;

    protected String userId;

    protected String supplierHubId;

    final CompanyintegratorCinRepository companyintegratorCinRepository;

    protected CompanyintegratorCin companyintegratorCin;

    protected final WebClient.Builder webClientBuilder;

    protected WebClient webClient;

    final SuppliercitySciRepository suppliercitySciRepository;

    protected SuppliercitySci suppliercitySci;

    protected CompanyCom companyCom;
    protected CompanyuserCou companyuserCou;
    final CompanyComRepository companyComRepository;
    final CompanyuserCouRepository companyuserCouRepository;

    protected MainChameleonService(CompanyintegratorCinRepository companyintegratorCinRepository,
                                   WebClient.Builder webClientBuilder, SuppliercitySciRepository suppliercitySciRepository, CompanyComRepository companyComRepository, CompanyuserCouRepository companyuserCouRepository) {
        this.companyintegratorCinRepository = companyintegratorCinRepository;
        this.webClientBuilder = webClientBuilder;
        this.suppliercitySciRepository = suppliercitySciRepository;
        this.companyComRepository = companyComRepository;
        this.companyuserCouRepository = companyuserCouRepository;
    }

    protected void loadAllConfig(String cityId) throws Exception {
        loadCompanyIntegrator();

        loadConnectionParameters();

        loadSupplierCity(cityId);

        makeWebClient();

        loadCompanyAndUser();
    }

    protected void loadAllConfig() throws Exception {
        loadCompanyIntegrator();

        loadConnectionParameters();

        makeWebClient();

        loadCompanyAndUser();
    }

    private void loadCompanyAndUser() {
        this.companyCom = this.companyComRepository.findByCompanyCom(UUID.fromString(this.companyId), (long) 0);
        if (companyCom == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Company Not Found");

        if (this.userId != null) {
            companyuserCou = this.companyuserCouRepository.findByCouId(UUID.fromString(userId));
            if (companyuserCou == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "User not found.");
        } else {
            companyuserCou = null;
        }
    }

    private void loadSupplierCity(String cityId) throws Exception {
        if ((this.companyintegratorCin != null) && (cityId != null)) {
            this.suppliercitySci = this.suppliercitySciRepository.findSuppliercitySci(
                    this.companyintegratorCin.getId(), UUID.fromString(cityId));

            if (suppliercitySci == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "City not found!");
        }
    }

    protected void loadCompanyIntegrator() throws Exception {
        if ((companyId != null) && (supplierHubId != null)) {
            this.companyintegratorCin = this.companyintegratorCinRepository.findByComId(UUID.fromString(this.companyId), this.supplierHubId);
            if (companyintegratorCin == null)
                throw new ChameleonException(HttpStatusCode.valueOf(409), "CompanyintegratorCin not found!");
        }
    }

    protected void loadConnectionParameters() {
        if (this.chameleonConnectionParameters == null) {
            CompanyintegratorCin companyintegratorCin = companyintegratorCinRepository.findByComId(
                    UUID.fromString(this.companyId), this.supplierHubId);

            if (companyintegratorCin == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "HubId not found!");

            if (CollectionUtils.isEmpty(companyintegratorCin.getCompanyintegratorparamCips()))
                throw new ChameleonException(HttpStatus.NOT_FOUND, "HubId Params not found!");

            Set<CompanyintegratorparamCip> companyintegratorparamCips = companyintegratorCin.getCompanyintegratorparamCips()
                    .stream().filter(companyintegratorparamCip -> {
                        return companyintegratorparamCip.getId().getCipEnvironment().equals(this.ENVIRONMENT);
                    })
                    .collect(Collectors.toSet());

            if (CollectionUtils.isEmpty(companyintegratorparamCips))
                throw new ChameleonException(HttpStatus.NOT_FOUND, "Params not informed to environment: " + this.ENVIRONMENT);

            CompanyintegratorparamCip cipUsername = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("USERNAME"))
                    .findFirst().orElse(null);
            CompanyintegratorparamCip cepPassword = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("PASSWORD"))
                    .findFirst().orElse(null);
            CompanyintegratorparamCip cepURL = companyintegratorparamCips
                    .stream().filter(companyintegratorparamCip -> companyintegratorparamCip.getId().getCipCode().equals("URL"))
                    .findFirst().orElse(null);

            if (cipUsername == null || cepPassword == null || cepURL == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "One or more connection parameters not informed");

            this.chameleonConnectionParameters = new DefaultRecord.ChameleonConnectionParameters(
                    cipUsername.getId().getCipValue(), cepPassword.getId().getCipValue(), cepURL.getId().getCipValue()
            );
        }
    }

    private void makeWebClient() {
        this.webClient = webClientBuilder
//                .baseUrl(this.chameleonConnectionParameters.URL())
                .baseUrl("http://23.227.177.26:8080/ChameleonHubXML")
//                .baseUrl("http://localhost:8080/ChameleonHubXML")
                .exchangeStrategies(ExchangeStrategies.builder()
                        .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(Integer.MAX_VALUE)) // ~2 GB
                        .build())
                .build();
    }

    public abstract DailyTourAvailAsyncWithPaginationResponse searchDailyTour(DefaultRecord.ProductRequest productRequest) throws Exception;

    public abstract SearchAvailRS searchHotel(DefaultRecord.ProductRequest productRequest, EventEve eventEve, GlobalparametersGlp radius) throws Exception;

    public abstract TransferAvailRS searchTransfer(DefaultRecord.TransferRequest transferRequest) throws Exception;

    public abstract DailyTourDetailsRS searchDailyTourDetail(DefaultRecord.DetailRequest productRequest) throws Exception;

    public abstract CancellationPolicyRS searchHotelCancellationPolicy(DefaultRecord.HotelDetailRequest hotelDetailRequest) throws Exception;

}
