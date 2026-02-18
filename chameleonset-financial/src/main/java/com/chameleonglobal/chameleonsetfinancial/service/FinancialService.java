package com.chameleonglobal.chameleonsetfinancial.service;

import com.chameleonglobal.chameleonsetfinancial.domain.dto.Constants;
import com.chameleonglobal.chameleonsetfinancial.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetfinancial.domain.model.*;
import com.chameleonglobal.chameleonsetfinancial.repository.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

@Slf4j
@Service
public class FinancialService {
    private BookingBok bookingBok;
    private DefaultRecord.Financial financialResponse;
    private final BookingBokRepository bookingBokRepository;
    private final FinancialaccountFiaRepository financialaccountFiaRepository;
    private final AccountsreceivableAcrRepository accountsreceivableAcrRepository;
    private final AccountspayableAcpRepository accountspayableAcpRepository;
    private final AccountsreceivableinvoiceAriRepository accountsreceivableinvoiceAriRepository;

    public FinancialService(BookingBokRepository bookingBokRepository, FinancialaccountFiaRepository financialaccountFiaRepository, AccountsreceivableAcrRepository accountsreceivableAcrRepository, AccountspayableAcpRepository accountspayableAcpRepository, AccountsreceivableinvoiceAriRepository accountsreceivableinvoiceAriRepository) {
        this.bookingBokRepository = bookingBokRepository;
        this.financialaccountFiaRepository = financialaccountFiaRepository;
        this.accountsreceivableAcrRepository = accountsreceivableAcrRepository;
        this.accountspayableAcpRepository = accountspayableAcpRepository;
        this.accountsreceivableinvoiceAriRepository = accountsreceivableinvoiceAriRepository;
    }

    public DefaultRecord.Financial createFinancialRecord(DefaultRecord.FinancialRequest financialRequest) {
        if (financialRequest != null) {
            if (financialRequest.bookingId() != null) {
                log.info("Process: [financial] / Create Financial Record | Booking Id: [{}] ", financialRequest.bookingId());

                //Get the booking information
                this.bookingBok = this.bookingBokRepository.findById(financialRequest.bookingId()).orElse(null);
                if (this.bookingBok != null) {
                    return createFinancial();
                } else {
                    return createResponseWithError(Constants.ERROR_MESSAGES.BOOKING_NOT_FOUND);
                }
            }
        }

        return createResponseWithError(Constants.ERROR_MESSAGES.BOOKING_NOT_FOUND);
    }

    private DefaultRecord.Financial createFinancial() {
        this.financialResponse = new DefaultRecord.Financial(
                new ArrayList<>(),
                new ArrayList<>(),
                null
        );

        if (!CollectionUtils.isEmpty(this.bookingBok.getBookingeventBevs()))
            createFinancialForBookingEvent();

        if (!CollectionUtils.isEmpty(this.bookingBok.getBookingflightBfls()))
            createFinancialForBookingFlight();

        if (!CollectionUtils.isEmpty(this.bookingBok.getBookinghotelBkhs()))
            createFinancialForBookingHotel();

        if (!CollectionUtils.isEmpty(this.bookingBok.getBookingtransferBkts()))
            createFinancialForBookingTransfer();

        return this.financialResponse;
    }

    private void createFinancialForBookingTransfer() {
        this.bookingBok.getBookingtransferBkts().stream()
                .filter(bookingtransferBkt -> !bookingtransferBkt.getBktStatus().equals(Constants.BOOKING_STATUS.CANCELLED.codeToSave))
                .forEach(bookingtransferBkt -> bookingtransferBkt.getBookingtransferpriceBtps().stream()
                        .sorted((btp1, btp2) -> Integer.compare(btp1.getId().getBtpSequence(), btp2.getId().getBtpSequence()))
                        .forEach(bookingtransferpriceBtp -> {
                            DefaultRecord.AccountsPayable accountsPayable = createAPByTransfer(bookingtransferpriceBtp);
                            if (accountsPayable != null)
                                this.financialResponse.accountsPayableList().add(accountsPayable);

                            DefaultRecord.AccountsReceivable accountsReceivable = createARByTransfer(bookingtransferpriceBtp);
                            if (accountsReceivable != null)
                                this.financialResponse.accountsReceivableList().add(accountsReceivable);

                            DefaultRecord.AccountsPayable commissionPayable = createCommissionPayableByTransfer(bookingtransferpriceBtp);
                            if (commissionPayable != null)
                                this.financialResponse.accountsPayableList().add(commissionPayable);

                            DefaultRecord.AccountsReceivable commissionReceivable = createCommissionReceivableByTransfer(bookingtransferpriceBtp);
                            if (commissionReceivable != null)
                                this.financialResponse.accountsReceivableList().add(commissionReceivable);
                        }));
    }

    private DefaultRecord.AccountsReceivable createCommissionReceivableByTransfer(BookingtransferpriceBtp bookingtransferpriceBtp) {
        DefaultRecord.AccountsReceivable accountsReceivable = null;

        if ((bookingtransferpriceBtp.getCompanyComFrom() != null) && (bookingtransferpriceBtp.getCompanyuserCouTo() != null) &&
                (bookingtransferpriceBtp.getBtpCommValue() != null)) {
            if (bookingtransferpriceBtp.getBtpCommValue() > 0.0) {
                DefaultRecord.FinancialAccountSimple faFrom = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getCompanyuserCouTo());
                DefaultRecord.FinancialAccountSimple faTo = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getCompanyComFrom());
                List<DefaultRecord.AccountsReceivableInvoice> receivableInvoices = new ArrayList<>();

                DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                        bookingtransferpriceBtp.getId().getBtpBooking(),
                        0,
                        Constants.PRODUCT_TYPE.EVENT,
                        bookingtransferpriceBtp.getBookingtransferBkt().getBktName(),
                        new DefaultRecord.BookingReference(
                                bookingtransferpriceBtp.getBookingtransferBkt().getId().getBktBooking(),
                                bookingtransferpriceBtp.getBookingtransferBkt().getId().getBktTransfer(),
                                bookingtransferpriceBtp.getBookingtransferBkt().getBktSequence()
                        ),
                        new DefaultRecord.Money(
                                bookingtransferpriceBtp.getBtpCurrencysales(),
                                BigDecimal.valueOf(bookingtransferpriceBtp.getBtpSales()).setScale(2, RoundingMode.HALF_UP)
                        )
                );

                if ((faFrom != null) && (faTo != null)) {
                    DefaultRecord.Money money = new DefaultRecord.Money(
                            bookingtransferpriceBtp.getBtpCurrencysales(),
                            BigDecimal.valueOf(bookingtransferpriceBtp.getBtpCommCalculated()).setScale(2, RoundingMode.HALF_UP)
                    );

                    receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                            new DefaultRecord.Invoice(
                                    UUID.randomUUID(),
                                    bookingtransferpriceBtp.getId().getBtpBooking().toString(),
                                    Constants.PAYMENT_STATUS.UNPAID,
                                    LocalDateTime.now(),
                                    bookingtransferpriceBtp.getBookingtransferBkt().getBktDate(),
                                    LocalDateTime.now(),
                                    money,
                                    BigDecimal.ZERO,
                                    BigDecimal.ZERO,
                                    "Booking: " + bookingtransferpriceBtp.getId().getBtpBooking(),
                                    null
                            ),
                            LocalDate.now()
                    ));

                    accountsReceivable = new DefaultRecord.AccountsReceivable(
                            UUID.randomUUID(),
                            faFrom,
                            faTo,
                            Constants.FINANCIAL_TO_TYPE.COMMISSION,
                            null,
                            Constants.RECEIVE_STATUS.NOT_RECEIVED,
                            LocalDateTime.now(),
                            bookingtransferpriceBtp.getBookingtransferBkt().getBktDate(),
                            money,
                            new ArrayList<>(List.of(new DefaultRecord.Log(
                                    LocalDateTime.now(),
                                    Constants.LOG_TYPE.INFO,
                                    "Create document"
                            ))),
                            new ArrayList<>(List.of(accountsItem)),
                            receivableInvoices,
                            null
                    );
                }
            }
        }

        return accountsReceivable;
    }

    private DefaultRecord.AccountsPayable createCommissionPayableByTransfer(BookingtransferpriceBtp bookingtransferpriceBtp) {
        DefaultRecord.AccountsPayable accountsPayable = null;

        if ((bookingtransferpriceBtp.getCompanyComFrom() != null) &&
                (bookingtransferpriceBtp.getCompanyuserCouTo() != null) &&
                (bookingtransferpriceBtp.getBtpCommValue() != null)) {
            if (bookingtransferpriceBtp.getBtpCommValue() > 0.0) {
                DefaultRecord.FinancialAccountSimple faFrom = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getCompanyComFrom());
                DefaultRecord.FinancialAccountSimple faTo = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getCompanyuserCouTo());

                DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                        bookingtransferpriceBtp.getId().getBtpBooking(),
                        0,
                        Constants.PRODUCT_TYPE.EVENT,
                        bookingtransferpriceBtp.getBookingtransferBkt().getBktName(),
                        new DefaultRecord.BookingReference(
                                bookingtransferpriceBtp.getBookingtransferBkt().getId().getBktBooking(),
                                bookingtransferpriceBtp.getBookingtransferBkt().getId().getBktTransfer(),
                                bookingtransferpriceBtp.getBookingtransferBkt().getBktSequence()
                        ),
                        new DefaultRecord.Money(
                                bookingtransferpriceBtp.getBtpCurrencysales(),
                                BigDecimal.valueOf(bookingtransferpriceBtp.getBtpSales()).setScale(2, RoundingMode.HALF_UP)
                        )
                );

                if ((faFrom != null) && (faTo != null)) {
                    accountsPayable = new DefaultRecord.AccountsPayable(
                            UUID.randomUUID(),
                            faFrom,
                            faTo,
                            Constants.FINANCIAL_TO_TYPE.COMMISSION,
                            null,
                            Constants.PAYMENT_STATUS.UNPAID,
                            LocalDateTime.now(),
                            bookingtransferpriceBtp.getBookingtransferBkt().getBktDate(),
                            new DefaultRecord.Money(
                                    bookingtransferpriceBtp.getBtpCurrencysales(),
                                    BigDecimal.valueOf(bookingtransferpriceBtp.getBtpCommCalculated()).setScale(2, RoundingMode.HALF_UP)
                            ),
                            new ArrayList<>(List.of(new DefaultRecord.Log(
                                    LocalDateTime.now(),
                                    Constants.LOG_TYPE.INFO,
                                    "Create document"
                            ))),
                            new ArrayList<>(List.of(accountsItem)),
                            null,
                            null
                    );
                }
            }
        }

        return accountsPayable;
    }

    private DefaultRecord.AccountsReceivable createARByTransfer(BookingtransferpriceBtp bookingtransferpriceBtp) {
        DefaultRecord.AccountsReceivable accountsReceivable = null;
        DefaultRecord.FinancialAccountSimple faFrom = null;
        DefaultRecord.FinancialAccountSimple faTo = null;
        DefaultRecord.Money money;
        Constants.RECEIVE_STATUS receiveStatus = Constants.RECEIVE_STATUS.NOT_RECEIVED;
        List<DefaultRecord.AccountsReceivableInvoice> receivableInvoices = new ArrayList<>();

        if ((bookingtransferpriceBtp.getBtpIntegratorfrom() != null) && (bookingtransferpriceBtp.getCompanyComTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getBtpIntegratorfrom());
            faTo = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getCompanyComTo());

            money = new DefaultRecord.Money(
                    bookingtransferpriceBtp.getBtpCurrencyNet(),
                    BigDecimal.valueOf(bookingtransferpriceBtp.getBtpNet()).setScale(2, RoundingMode.HALF_UP)
            );

            receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                    new DefaultRecord.Invoice(
                            UUID.randomUUID(),
                            bookingtransferpriceBtp.getId().getBtpBooking().toString(),
                            Constants.PAYMENT_STATUS.UNPAID,
                            LocalDateTime.now(),
                            bookingtransferpriceBtp.getBookingtransferBkt().getBktDate(),
                            LocalDateTime.now(),
                            money,
                            BigDecimal.ZERO,
                            BigDecimal.ZERO,
                            "Booking: " + bookingtransferpriceBtp.getId().getBtpBooking(),
                            null
                    ),
                    LocalDate.now()
            ));
        } else if ((bookingtransferpriceBtp.getCompanyComFrom() != null) && (bookingtransferpriceBtp.getCompanyuserCouTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getCompanyComFrom());
            faTo = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getCompanyuserCouTo());

            money = new DefaultRecord.Money(
                    bookingtransferpriceBtp.getBtpCurrencysales(),
                    BigDecimal.valueOf(bookingtransferpriceBtp.getBtpSales()).setScale(2, RoundingMode.HALF_UP)
            );

            //We need to check if the booking it's already paid
            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingpaymentBkps())) {
                bookingBok.getBookingpaymentBkps()
                        .forEach(bookingpaymentBkp -> {
                            String description = "Booking: " + bookingpaymentBkp.getId().getBkpBooking();

                            if (StringUtils.hasText(bookingpaymentBkp.getBkpLastCreditCardNumber())) {
                                description += " - Credit Card: " + bookingpaymentBkp.getBkpLastCreditCardNumber() +
                                        " - Authorization : " + bookingpaymentBkp.getBkpAuthorization();
                            }

                            receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                                    new DefaultRecord.Invoice(
                                            UUID.randomUUID(),
                                            bookingtransferpriceBtp.getId().getBtpBooking().toString(),
                                            Arrays.stream(Constants.PAYMENT_STATUS.values())
                                                    .filter(e -> e.code.equals(bookingpaymentBkp.getBkpStatus()))
                                                    .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                                            LocalDateTime.now(),
                                            bookingtransferpriceBtp.getBookingtransferBkt().getBktDate(),
                                            LocalDateTime.now(),
                                            money,
                                            BigDecimal.ZERO,
                                            BigDecimal.ZERO,
                                            description,
                                            new ArrayList<>(List.of(new DefaultRecord.InvoiceReceive(
                                                    0,
                                                    LocalDate.now(),
                                                    Arrays.stream(Constants.PAYMENT_TYPE.values())
                                                            .filter(e -> e.toSaveCode.equals(bookingpaymentBkp.getBkpPaidby()))
                                                            .findFirst().orElse(Constants.PAYMENT_TYPE.INVOICED),
                                                    money,
                                                    description,
                                                    null
                                            )))
                                    ),
                                    LocalDate.now()
                            ));
                        });

                double totalReceived = bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .mapToDouble(BookingpaymentBkp::getBkpAmount)
                        .sum();

                if (totalReceived > 0.0)
                    receiveStatus = (totalReceived >= money.value().doubleValue()) ? Constants.RECEIVE_STATUS.RECEIVED : Constants.RECEIVE_STATUS.PARTIAL_RECEIVED;
            } else {
                receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                        new DefaultRecord.Invoice(
                                UUID.randomUUID(),
                                bookingtransferpriceBtp.getId().getBtpBooking().toString(),
                                Constants.PAYMENT_STATUS.UNPAID,
                                LocalDateTime.now(),
                                bookingtransferpriceBtp.getBookingtransferBkt().getBktDate(),
                                LocalDateTime.now(),
                                money,
                                BigDecimal.ZERO,
                                BigDecimal.ZERO,
                                "Booking: " + bookingtransferpriceBtp.getId().getBtpBooking(),
                                null
                        ),
                        LocalDate.now()
                ));
            }
        } else {
            money = null;
        }

        DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                bookingtransferpriceBtp.getId().getBtpBooking(),
                0,
                Constants.PRODUCT_TYPE.EVENT,
                bookingtransferpriceBtp.getBookingtransferBkt().getBktName(),
                new DefaultRecord.BookingReference(
                        bookingtransferpriceBtp.getBookingtransferBkt().getId().getBktBooking(),
                        bookingtransferpriceBtp.getBookingtransferBkt().getId().getBktTransfer(),
                        bookingtransferpriceBtp.getBookingtransferBkt().getBktSequence()
                ),
                money
        );

        if ((faFrom != null) && (faTo != null)) {
            accountsReceivable = new DefaultRecord.AccountsReceivable(
                    UUID.randomUUID(),
                    faFrom,
                    faTo,
                    Constants.FINANCIAL_TO_TYPE.SUPPLIER,
                    null,
                    receiveStatus,
                    LocalDateTime.now(),
                    bookingtransferpriceBtp.getBookingtransferBkt().getBktDate(),
                    money,
                    new ArrayList<>(List.of(new DefaultRecord.Log(
                            LocalDateTime.now(),
                            Constants.LOG_TYPE.INFO,
                            "Create document"
                    ))),
                    new ArrayList<>(List.of(accountsItem)),
                    !receivableInvoices.isEmpty() ? receivableInvoices : null,
                    null
            );
        }

        return accountsReceivable;
    }

    private DefaultRecord.AccountsPayable createAPByTransfer(BookingtransferpriceBtp bookingtransferpriceBtp) {
        DefaultRecord.AccountsPayable accountsPayable = null;
        DefaultRecord.FinancialAccountSimple faFrom = null;
        DefaultRecord.FinancialAccountSimple faTo = null;
        DefaultRecord.Money money = null;
        Constants.PAYMENT_STATUS paymentStatus = Constants.PAYMENT_STATUS.UNPAID;
        List<DefaultRecord.Payment> payments = new ArrayList<>();

        if ((bookingtransferpriceBtp.getBtpIntegratorfrom() != null) && (bookingtransferpriceBtp.getCompanyComTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getCompanyComTo());
            faTo = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getBtpIntegratorfrom());

            money = new DefaultRecord.Money(
                    bookingtransferpriceBtp.getBtpCurrencyNet(),
                    BigDecimal.valueOf(bookingtransferpriceBtp.getBtpNet()).setScale(2, RoundingMode.HALF_UP)
            );
        } else if ((bookingtransferpriceBtp.getCompanyComFrom() != null) && (bookingtransferpriceBtp.getCompanyuserCouTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getCompanyuserCouTo());
            faTo = checkOrCreateFinancialAccount(bookingtransferpriceBtp.getCompanyComFrom());

            money = new DefaultRecord.Money(
                    bookingtransferpriceBtp.getBtpCurrencysales(),
                    BigDecimal.valueOf(bookingtransferpriceBtp.getBtpSales()).setScale(2, RoundingMode.HALF_UP)
            );

            //We need to check if the booking it's already paid
            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingpaymentBkps())) {
                bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .forEach(bookingpaymentBkp -> {
                            String description = "Booking: " + bookingpaymentBkp.getId().getBkpBooking();

                            if (StringUtils.hasText(bookingpaymentBkp.getBkpLastCreditCardNumber())) {
                                description += " - Credit Card: " + bookingpaymentBkp.getBkpLastCreditCardNumber() +
                                        " - Authorization : " + bookingpaymentBkp.getBkpAuthorization();
                            }

                            payments.add(new DefaultRecord.Payment(
                                    payments.size(),
                                    bookingpaymentBkp.getBkpDate(),
                                    bookingpaymentBkp.getBkpDate(),
                                    Arrays.stream(Constants.PAYMENT_STATUS.values())
                                            .filter(e -> e.code.equals(bookingpaymentBkp.getBkpStatus()))
                                            .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                                    Arrays.stream(Constants.PAYMENT_METHOD.values())
                                            .filter(e -> e.code.equals(bookingpaymentBkp.getBkpPaidby()))
                                            .findFirst().orElse(Constants.PAYMENT_METHOD.INVOICE),
                                    new DefaultRecord.Money(
                                            bookingpaymentBkp.getBkpCurrency(),
                                            BigDecimal.valueOf(bookingpaymentBkp.getBkpAmount()).setScale(2, RoundingMode.HALF_UP)
                                    ),
                                    null,
                                    description,
                                    null
                            ));
                        });

                double totalPaid = bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .mapToDouble(BookingpaymentBkp::getBkpAmount)
                        .sum();

                if (totalPaid > 0.0)
                    paymentStatus = (totalPaid >= money.value().doubleValue()) ? Constants.PAYMENT_STATUS.PAID : Constants.PAYMENT_STATUS.PARTIAL_PAID;
            }
        }

        DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                bookingtransferpriceBtp.getId().getBtpBooking(),
                0,
                Constants.PRODUCT_TYPE.FLIGHT,
                bookingtransferpriceBtp.getBookingtransferBkt().getBktName(),
                new DefaultRecord.BookingReference(
                        bookingtransferpriceBtp.getBookingtransferBkt().getId().getBktBooking(),
                        bookingtransferpriceBtp.getBookingtransferBkt().getId().getBktTransfer(),
                        bookingtransferpriceBtp.getBookingtransferBkt().getBktSequence()
                ),
                money
        );

        if ((faFrom != null) && (faTo != null)) {
            accountsPayable = new DefaultRecord.AccountsPayable(
                    UUID.randomUUID(),
                    faFrom,
                    faTo,
                    Constants.FINANCIAL_TO_TYPE.SUPPLIER,
                    null,
                    paymentStatus,
                    LocalDateTime.now(),
                    bookingtransferpriceBtp.getBookingtransferBkt().getBktDate(),
                    money,
                    new ArrayList<>(List.of(new DefaultRecord.Log(
                            LocalDateTime.now(),
                            Constants.LOG_TYPE.INFO,
                            "Create document"
                    ))),
                    new ArrayList<>(List.of(accountsItem)),
                    !payments.isEmpty() ? payments : null,
                    null
            );
        }

        return accountsPayable;
    }

    private void createFinancialForBookingHotel() {
        this.bookingBok.getBookinghotelBkhs().stream()
                .filter(bookinghotelBkh -> !bookinghotelBkh.getBkhStatus().equals(Constants.BOOKING_STATUS.CANCELLED.codeToSave))
                .forEach(bookinghotelBkh -> bookinghotelBkh.getBookinghotelpriceBhps().stream()
                        .sorted((bhp1, bhp2) -> Integer.compare(bhp1.getId().getBhpSequence(), bhp2.getId().getBhpSequence()))
                        .forEach(bookinghotelpriceBhp -> {
                            DefaultRecord.AccountsPayable accountsPayable = createAPByHotel(bookinghotelpriceBhp);
                            if (accountsPayable != null)
                                this.financialResponse.accountsPayableList().add(accountsPayable);

                            DefaultRecord.AccountsReceivable accountsReceivable = createARByHotel(bookinghotelpriceBhp);
                            if (accountsReceivable != null)
                                this.financialResponse.accountsReceivableList().add(accountsReceivable);

                            DefaultRecord.AccountsPayable commissionPayable = createCommissionPayableByHotel(bookinghotelpriceBhp);
                            if (commissionPayable != null)
                                this.financialResponse.accountsPayableList().add(commissionPayable);

                            DefaultRecord.AccountsReceivable commissionReceivable = createCommissionReceivableByHotel(bookinghotelpriceBhp);
                            if (commissionReceivable != null)
                                this.financialResponse.accountsReceivableList().add(commissionReceivable);
                        })
                );
    }

    private DefaultRecord.AccountsReceivable createCommissionReceivableByHotel(BookinghotelpriceBhp bookinghotelpriceBhp) {
        DefaultRecord.AccountsReceivable accountsReceivable = null;

        if ((bookinghotelpriceBhp.getCompanyComFrom() != null) && (bookinghotelpriceBhp.getCompanyuserCouTo() != null) &&
                (bookinghotelpriceBhp.getBhpCommValue() != null)) {
            if (bookinghotelpriceBhp.getBhpCommValue() > 0.0) {
                DefaultRecord.FinancialAccountSimple faFrom = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getCompanyuserCouTo());
                DefaultRecord.FinancialAccountSimple faTo = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getCompanyComFrom());
                List<DefaultRecord.AccountsReceivableInvoice> receivableInvoices = new ArrayList<>();

                DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                        bookinghotelpriceBhp.getId().getBhpBooking(),
                        0,
                        Constants.PRODUCT_TYPE.EVENT,
                        bookinghotelpriceBhp.getBookinghotelBkh().getBkhName(),
                        new DefaultRecord.BookingReference(
                                bookinghotelpriceBhp.getBookinghotelBkh().getId().getBkhBooking(),
                                bookinghotelpriceBhp.getBookinghotelBkh().getId().getBkhId(),
                                bookinghotelpriceBhp.getBookinghotelBkh().getBkhSequence()
                        ),
                        new DefaultRecord.Money(
                                bookinghotelpriceBhp.getBhpCurrencysales(),
                                BigDecimal.valueOf(bookinghotelpriceBhp.getBhpSales()).setScale(2, RoundingMode.HALF_UP)
                        )
                );

                if ((faFrom != null) && (faTo != null)) {
                    DefaultRecord.Money money = new DefaultRecord.Money(
                            bookinghotelpriceBhp.getBhpCurrencysales(),
                            BigDecimal.valueOf(bookinghotelpriceBhp.getBhpCommCalculated()).setScale(2, RoundingMode.HALF_UP)
                    );

                    receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                            new DefaultRecord.Invoice(
                                    UUID.randomUUID(),
                                    bookinghotelpriceBhp.getId().getBhpBooking().toString(),
                                    Constants.PAYMENT_STATUS.UNPAID,
                                    LocalDateTime.now(),
                                    bookinghotelpriceBhp.getBookinghotelBkh().getBkhCheckin(),
                                    LocalDateTime.now(),
                                    money,
                                    BigDecimal.ZERO,
                                    BigDecimal.ZERO,
                                    "Booking: " + bookinghotelpriceBhp.getId().getBhpBooking(),
                                    null
                            ),
                            LocalDate.now()
                    ));

                    accountsReceivable = new DefaultRecord.AccountsReceivable(
                            UUID.randomUUID(),
                            faFrom,
                            faTo,
                            Constants.FINANCIAL_TO_TYPE.COMMISSION,
                            null,
                            Constants.RECEIVE_STATUS.NOT_RECEIVED,
                            LocalDateTime.now(),
                            bookinghotelpriceBhp.getBookinghotelBkh().getBkhCheckin(),
                            money,
                            new ArrayList<>(List.of(new DefaultRecord.Log(
                                    LocalDateTime.now(),
                                    Constants.LOG_TYPE.INFO,
                                    "Create document"
                            ))),
                            new ArrayList<>(List.of(accountsItem)),
                            receivableInvoices,
                            null
                    );
                }
            }
        }

        return accountsReceivable;
    }

    private DefaultRecord.AccountsPayable createCommissionPayableByHotel(BookinghotelpriceBhp bookinghotelpriceBhp) {
        DefaultRecord.AccountsPayable accountsPayable = null;

        if ((bookinghotelpriceBhp.getCompanyComFrom() != null) &&
                (bookinghotelpriceBhp.getCompanyuserCouTo() != null) &&
                (bookinghotelpriceBhp.getBhpCommValue() != null)) {
            if (bookinghotelpriceBhp.getBhpCommValue() > 0.0) {
                DefaultRecord.FinancialAccountSimple faFrom = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getCompanyComFrom());
                DefaultRecord.FinancialAccountSimple faTo = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getCompanyuserCouTo());

                DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                        bookinghotelpriceBhp.getId().getBhpBooking(),
                        0,
                        Constants.PRODUCT_TYPE.EVENT,
                        bookinghotelpriceBhp.getBookinghotelBkh().getBkhName(),
                        new DefaultRecord.BookingReference(
                                bookinghotelpriceBhp.getBookinghotelBkh().getId().getBkhBooking(),
                                bookinghotelpriceBhp.getBookinghotelBkh().getId().getBkhId(),
                                bookinghotelpriceBhp.getBookinghotelBkh().getBkhSequence()
                        ),
                        new DefaultRecord.Money(
                                bookinghotelpriceBhp.getBhpCurrencysales(),
                                BigDecimal.valueOf(bookinghotelpriceBhp.getBhpSales()).setScale(2, RoundingMode.HALF_UP)
                        )
                );

                if ((faFrom != null) && (faTo != null)) {
                    accountsPayable = new DefaultRecord.AccountsPayable(
                            UUID.randomUUID(),
                            faFrom,
                            faTo,
                            Constants.FINANCIAL_TO_TYPE.COMMISSION,
                            null,
                            Constants.PAYMENT_STATUS.UNPAID,
                            LocalDateTime.now(),
                            bookinghotelpriceBhp.getBookinghotelBkh().getBkhCheckin(),
                            new DefaultRecord.Money(
                                    bookinghotelpriceBhp.getBhpCurrencysales(),
                                    BigDecimal.valueOf(bookinghotelpriceBhp.getBhpCommCalculated()).setScale(2, RoundingMode.HALF_UP)
                            ),
                            new ArrayList<>(List.of(new DefaultRecord.Log(
                                    LocalDateTime.now(),
                                    Constants.LOG_TYPE.INFO,
                                    "Create document"
                            ))),
                            new ArrayList<>(List.of(accountsItem)),
                            null,
                            null
                    );
                }
            }
        }

        return accountsPayable;
    }

    private DefaultRecord.AccountsReceivable createARByHotel(BookinghotelpriceBhp bookinghotelpriceBhp) {
        DefaultRecord.AccountsReceivable accountsReceivable = null;
        DefaultRecord.FinancialAccountSimple faFrom = null;
        DefaultRecord.FinancialAccountSimple faTo = null;
        DefaultRecord.Money money;
        Constants.RECEIVE_STATUS receiveStatus = Constants.RECEIVE_STATUS.NOT_RECEIVED;
        List<DefaultRecord.AccountsReceivableInvoice> receivableInvoices = new ArrayList<>();

        if ((bookinghotelpriceBhp.getBhpIntegratorfrom() != null) && (bookinghotelpriceBhp.getCompanyComTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getBhpIntegratorfrom());
            faTo = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getCompanyComTo());

            money = new DefaultRecord.Money(
                    bookinghotelpriceBhp.getBhpCurrencyNet(),
                    BigDecimal.valueOf(bookinghotelpriceBhp.getBhpNet()).setScale(2, RoundingMode.HALF_UP)
            );

            receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                    new DefaultRecord.Invoice(
                            UUID.randomUUID(),
                            bookinghotelpriceBhp.getId().getBhpBooking().toString(),
                            Constants.PAYMENT_STATUS.UNPAID,
                            LocalDateTime.now(),
                            bookinghotelpriceBhp.getBookinghotelBkh().getBkhCheckin(),
                            LocalDateTime.now(),
                            money,
                            BigDecimal.ZERO,
                            BigDecimal.ZERO,
                            "Booking: " + bookinghotelpriceBhp.getId().getBhpBooking(),
                            null
                    ),
                    LocalDate.now()
            ));
        } else if ((bookinghotelpriceBhp.getCompanyComFrom() != null) && (bookinghotelpriceBhp.getCompanyuserCouTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getCompanyComFrom());
            faTo = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getCompanyuserCouTo());

            money = new DefaultRecord.Money(
                    bookinghotelpriceBhp.getBhpCurrencysales(),
                    BigDecimal.valueOf(bookinghotelpriceBhp.getBhpSales()).setScale(2, RoundingMode.HALF_UP)
            );

            //We need to check if the booking it's already paid
            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingpaymentBkps())) {
                bookingBok.getBookingpaymentBkps()
                        .forEach(bookingpaymentBkp -> {
                            String description = "Booking: " + bookingpaymentBkp.getId().getBkpBooking();

                            if (StringUtils.hasText(bookingpaymentBkp.getBkpLastCreditCardNumber())) {
                                description += " - Credit Card: " + bookingpaymentBkp.getBkpLastCreditCardNumber() +
                                        " - Authorization : " + bookingpaymentBkp.getBkpAuthorization();
                            }

                            receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                                    new DefaultRecord.Invoice(
                                            UUID.randomUUID(),
                                            bookinghotelpriceBhp.getId().getBhpBooking().toString(),
                                            Arrays.stream(Constants.PAYMENT_STATUS.values())
                                                    .filter(e -> e.code.equals(bookingpaymentBkp.getBkpStatus()))
                                                    .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                                            LocalDateTime.now(),
                                            bookinghotelpriceBhp.getBookinghotelBkh().getBkhCheckin(),
                                            LocalDateTime.now(),
                                            money,
                                            BigDecimal.ZERO,
                                            BigDecimal.ZERO,
                                            description,
                                            new ArrayList<>(List.of(new DefaultRecord.InvoiceReceive(
                                                    0,
                                                    LocalDate.now(),
                                                    Arrays.stream(Constants.PAYMENT_TYPE.values())
                                                            .filter(e -> e.toSaveCode.equals(bookingpaymentBkp.getBkpPaidby()))
                                                            .findFirst().orElse(Constants.PAYMENT_TYPE.INVOICED),
                                                    money,
                                                    description,
                                                    null
                                            )))
                                    ),
                                    LocalDate.now()
                            ));
                        });

                double totalReceived = bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .mapToDouble(BookingpaymentBkp::getBkpAmount)
                        .sum();

                if (totalReceived > 0.0)
                    receiveStatus = (totalReceived >= money.value().doubleValue()) ? Constants.RECEIVE_STATUS.RECEIVED : Constants.RECEIVE_STATUS.PARTIAL_RECEIVED;
            } else {
                receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                        new DefaultRecord.Invoice(
                                UUID.randomUUID(),
                                bookinghotelpriceBhp.getId().getBhpBooking().toString(),
                                Constants.PAYMENT_STATUS.UNPAID,
                                LocalDateTime.now(),
                                bookinghotelpriceBhp.getBookinghotelBkh().getBkhCheckin(),
                                LocalDateTime.now(),
                                money,
                                BigDecimal.ZERO,
                                BigDecimal.ZERO,
                                "Booking: " + bookinghotelpriceBhp.getId().getBhpBooking(),
                                null
                        ),
                        LocalDate.now()
                ));
            }
        } else {
            money = null;
        }

        DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                bookinghotelpriceBhp.getId().getBhpBooking(),
                0,
                Constants.PRODUCT_TYPE.EVENT,
                bookinghotelpriceBhp.getBookinghotelBkh().getBkhName(),
                new DefaultRecord.BookingReference(
                        bookinghotelpriceBhp.getBookinghotelBkh().getId().getBkhBooking(),
                        bookinghotelpriceBhp.getBookinghotelBkh().getId().getBkhId(),
                        bookinghotelpriceBhp.getBookinghotelBkh().getBkhSequence()
                ),
                money
        );

        if ((faFrom != null) && (faTo != null)) {
            accountsReceivable = new DefaultRecord.AccountsReceivable(
                    UUID.randomUUID(),
                    faFrom,
                    faTo,
                    Constants.FINANCIAL_TO_TYPE.SUPPLIER,
                    null,
                    receiveStatus,
                    LocalDateTime.now(),
                    bookinghotelpriceBhp.getBookinghotelBkh().getBkhCheckin(),
                    money,
                    new ArrayList<>(List.of(new DefaultRecord.Log(
                            LocalDateTime.now(),
                            Constants.LOG_TYPE.INFO,
                            "Create document"
                    ))),
                    new ArrayList<>(List.of(accountsItem)),
                    !receivableInvoices.isEmpty() ? receivableInvoices : null,
                    null
            );
        }

        return accountsReceivable;
    }

    private DefaultRecord.AccountsPayable createAPByHotel(BookinghotelpriceBhp bookinghotelpriceBhp) {
        DefaultRecord.AccountsPayable accountsPayable = null;
        DefaultRecord.FinancialAccountSimple faFrom = null;
        DefaultRecord.FinancialAccountSimple faTo = null;
        DefaultRecord.Money money = null;
        Constants.PAYMENT_STATUS paymentStatus = Constants.PAYMENT_STATUS.UNPAID;
        List<DefaultRecord.Payment> payments = new ArrayList<>();

        if ((bookinghotelpriceBhp.getBhpIntegratorfrom() != null) && (bookinghotelpriceBhp.getCompanyComTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getCompanyComTo());
            faTo = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getBhpIntegratorfrom());

            money = new DefaultRecord.Money(
                    bookinghotelpriceBhp.getBhpCurrencyNet(),
                    BigDecimal.valueOf(bookinghotelpriceBhp.getBhpNet()).setScale(2, RoundingMode.HALF_UP)
            );
        } else if ((bookinghotelpriceBhp.getCompanyComFrom() != null) && (bookinghotelpriceBhp.getCompanyuserCouTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getCompanyuserCouTo());
            faTo = checkOrCreateFinancialAccount(bookinghotelpriceBhp.getCompanyComFrom());

            money = new DefaultRecord.Money(
                    bookinghotelpriceBhp.getBhpCurrencysales(),
                    BigDecimal.valueOf(bookinghotelpriceBhp.getBhpSales()).setScale(2, RoundingMode.HALF_UP)
            );

            //We need to check if the booking it's already paid
            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingpaymentBkps())) {
                bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .forEach(bookingpaymentBkp -> {
                            String description = "Booking: " + bookingpaymentBkp.getId().getBkpBooking();

                            if (StringUtils.hasText(bookingpaymentBkp.getBkpLastCreditCardNumber())) {
                                description += " - Credit Card: " + bookingpaymentBkp.getBkpLastCreditCardNumber() +
                                        " - Authorization : " + bookingpaymentBkp.getBkpAuthorization();
                            }

                            payments.add(new DefaultRecord.Payment(
                                    payments.size(),
                                    bookingpaymentBkp.getBkpDate(),
                                    bookingpaymentBkp.getBkpDate(),
                                    Arrays.stream(Constants.PAYMENT_STATUS.values())
                                            .filter(e -> e.code.equals(bookingpaymentBkp.getBkpStatus()))
                                            .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                                    Arrays.stream(Constants.PAYMENT_METHOD.values())
                                            .filter(e -> e.code.equals(bookingpaymentBkp.getBkpPaidby()))
                                            .findFirst().orElse(Constants.PAYMENT_METHOD.INVOICE),
                                    new DefaultRecord.Money(
                                            bookingpaymentBkp.getBkpCurrency(),
                                            BigDecimal.valueOf(bookingpaymentBkp.getBkpAmount()).setScale(2, RoundingMode.HALF_UP)
                                    ),
                                    null,
                                    description,
                                    null
                            ));
                        });

                double totalPaid = bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .mapToDouble(BookingpaymentBkp::getBkpAmount)
                        .sum();

                if (totalPaid > 0.0)
                    paymentStatus = (totalPaid >= money.value().doubleValue()) ? Constants.PAYMENT_STATUS.PAID : Constants.PAYMENT_STATUS.PARTIAL_PAID;
            }
        }

        DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                bookinghotelpriceBhp.getId().getBhpBooking(),
                0,
                Constants.PRODUCT_TYPE.FLIGHT,
                bookinghotelpriceBhp.getBookinghotelBkh().getBkhName(),
                new DefaultRecord.BookingReference(
                        bookinghotelpriceBhp.getBookinghotelBkh().getId().getBkhBooking(),
                        bookinghotelpriceBhp.getBookinghotelBkh().getId().getBkhId(),
                        bookinghotelpriceBhp.getBookinghotelBkh().getBkhSequence()
                ),
                money
        );

        if ((faFrom != null) && (faTo != null)) {
            accountsPayable = new DefaultRecord.AccountsPayable(
                    UUID.randomUUID(),
                    faFrom,
                    faTo,
                    Constants.FINANCIAL_TO_TYPE.SUPPLIER,
                    null,
                    paymentStatus,
                    LocalDateTime.now(),
                    bookinghotelpriceBhp.getBookinghotelBkh().getBkhCheckin(),
                    money,
                    new ArrayList<>(List.of(new DefaultRecord.Log(
                            LocalDateTime.now(),
                            Constants.LOG_TYPE.INFO,
                            "Create document"
                    ))),
                    new ArrayList<>(List.of(accountsItem)),
                    !payments.isEmpty() ? payments : null,
                    null
            );
        }

        return accountsPayable;
    }

    private void createFinancialForBookingFlight() {
        this.bookingBok.getBookingflightBfls().stream()
                .filter(bookingflightBfl -> !bookingflightBfl.getBflStatus().equals(Constants.BOOKING_STATUS.CANCELLED.codeToSave))
                .forEach(bookingflightBfl -> bookingflightBfl.getBookingflightpriceBfps().stream()
                        .sorted((bev1, bev2) -> Integer.compare(bev1.getId().getBfpSequence(), bev2.getId().getBfpSequence()))
                        .forEach(bookingflightpriceBfp -> {
                            DefaultRecord.AccountsPayable accountsPayable = createAPByFlight(bookingflightpriceBfp);
                            if (accountsPayable != null)
                                this.financialResponse.accountsPayableList().add(accountsPayable);

                            DefaultRecord.AccountsReceivable accountsReceivable = createARByFlight(bookingflightpriceBfp);
                            if (accountsReceivable != null)
                                this.financialResponse.accountsReceivableList().add(accountsReceivable);

                            DefaultRecord.AccountsPayable commissionPayable = createCommissionPayableByFlight(bookingflightpriceBfp);
                            if (commissionPayable != null)
                                this.financialResponse.accountsPayableList().add(commissionPayable);

                            DefaultRecord.AccountsReceivable commissionReceivable = createCommissionReceivableByFlight(bookingflightpriceBfp);
                            if (commissionReceivable != null)
                                this.financialResponse.accountsReceivableList().add(commissionReceivable);
                        }));
    }

    private DefaultRecord.AccountsReceivable createCommissionReceivableByFlight(BookingflightpriceBfp bookingflightpriceBfp) {
        DefaultRecord.AccountsReceivable accountsReceivable = null;

        if ((bookingflightpriceBfp.getCompanyComFrom() != null) && (bookingflightpriceBfp.getCompanyuserCouTo() != null) &&
                (bookingflightpriceBfp.getBfpCommValue() != null)) {
            if (bookingflightpriceBfp.getBfpCommValue() > 0.0) {
                DefaultRecord.FinancialAccountSimple faFrom = checkOrCreateFinancialAccount(bookingflightpriceBfp.getCompanyuserCouTo());
                DefaultRecord.FinancialAccountSimple faTo = checkOrCreateFinancialAccount(bookingflightpriceBfp.getCompanyComFrom());
                List<DefaultRecord.AccountsReceivableInvoice> receivableInvoices = new ArrayList<>();

                DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                        bookingflightpriceBfp.getBookingflightBfl().getId().getBflId(),
                        0,
                        Constants.PRODUCT_TYPE.EVENT,
                        bookingflightpriceBfp.getBookingflightBfl().getBflRecordLocator(),
                        new DefaultRecord.BookingReference(
                                bookingflightpriceBfp.getBookingflightBfl().getId().getBflBooking(),
                                bookingflightpriceBfp.getBookingflightBfl().getId().getBflId(),
                                bookingflightpriceBfp.getBookingflightBfl().getBflSequence()
                        ),
                        new DefaultRecord.Money(
                                bookingflightpriceBfp.getBfpCurrencysales(),
                                BigDecimal.valueOf(bookingflightpriceBfp.getBfpSales()).setScale(2, RoundingMode.HALF_UP)
                        )
                );

                if ((faFrom != null) && (faTo != null)) {
                    Optional<BookingflightsegmentBf> item = bookingflightpriceBfp.getBookingflightBfl().getBookingflightsegmentBfs().stream().findFirst();
                    LocalDateTime dueDate = null;
                    if (item.isPresent())
                        dueDate = item.get().getBfsArrivalDate();

                    DefaultRecord.Money money = new DefaultRecord.Money(
                            bookingflightpriceBfp.getBfpCurrencysales(),
                            BigDecimal.valueOf(bookingflightpriceBfp.getBfpCommCalculated()).setScale(2, RoundingMode.HALF_UP)
                    );

                    receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                            new DefaultRecord.Invoice(
                                    UUID.randomUUID(),
                                    bookingflightpriceBfp.getId().getBfpBooking().toString(),
                                    Constants.PAYMENT_STATUS.UNPAID,
                                    LocalDateTime.now(),
                                    dueDate != null ? dueDate.toLocalDate() : null,
                                    LocalDateTime.now(),
                                    money,
                                    BigDecimal.ZERO,
                                    BigDecimal.ZERO,
                                    "Booking: " + bookingflightpriceBfp.getId().getBfpBooking(),
                                    null
                            ),
                            LocalDate.now()
                    ));

                    accountsReceivable = new DefaultRecord.AccountsReceivable(
                            UUID.randomUUID(),
                            faFrom,
                            faTo,
                            Constants.FINANCIAL_TO_TYPE.COMMISSION,
                            null,
                            Constants.RECEIVE_STATUS.NOT_RECEIVED,
                            LocalDateTime.now(),
                            dueDate != null ? dueDate.toLocalDate() : null,
                            money,
                            new ArrayList<>(List.of(new DefaultRecord.Log(
                                    LocalDateTime.now(),
                                    Constants.LOG_TYPE.INFO,
                                    "Create document"
                            ))),
                            new ArrayList<>(List.of(accountsItem)),
                            receivableInvoices,
                            null
                    );
                }
            }
        }

        return accountsReceivable;
    }

    private DefaultRecord.AccountsPayable createCommissionPayableByFlight(BookingflightpriceBfp bookingflightpriceBfp) {
        DefaultRecord.AccountsPayable accountsPayable = null;

        if ((bookingflightpriceBfp.getCompanyComFrom() != null) &&
                (bookingflightpriceBfp.getCompanyuserCouTo() != null) &&
                (bookingflightpriceBfp.getBfpCommValue() != null)) {
            if (bookingflightpriceBfp.getBfpCommValue() > 0.0) {
                DefaultRecord.FinancialAccountSimple faFrom = checkOrCreateFinancialAccount(bookingflightpriceBfp.getCompanyComFrom());
                DefaultRecord.FinancialAccountSimple faTo = checkOrCreateFinancialAccount(bookingflightpriceBfp.getCompanyuserCouTo());

                DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                        bookingflightpriceBfp.getBookingflightBfl().getId().getBflId(),
                        0,
                        Constants.PRODUCT_TYPE.EVENT,
                        bookingflightpriceBfp.getBookingflightBfl().getBflRecordLocator(),
                        new DefaultRecord.BookingReference(
                                bookingflightpriceBfp.getBookingflightBfl().getId().getBflBooking(),
                                bookingflightpriceBfp.getBookingflightBfl().getId().getBflId(),
                                bookingflightpriceBfp.getBookingflightBfl().getBflSequence()
                        ),
                        new DefaultRecord.Money(
                                bookingflightpriceBfp.getBfpCurrencysales(),
                                BigDecimal.valueOf(bookingflightpriceBfp.getBfpSales()).setScale(2, RoundingMode.HALF_UP)
                        )
                );

                if ((faFrom != null) && (faTo != null)) {
                    Optional<BookingflightsegmentBf> item = bookingflightpriceBfp.getBookingflightBfl().getBookingflightsegmentBfs().stream().findFirst();
                    LocalDateTime dueDate = null;
                    if (item.isPresent())
                        dueDate = item.get().getBfsArrivalDate();

                    accountsPayable = new DefaultRecord.AccountsPayable(
                            UUID.randomUUID(),
                            faFrom,
                            faTo,
                            Constants.FINANCIAL_TO_TYPE.COMMISSION,
                            null,
                            Constants.PAYMENT_STATUS.UNPAID,
                            LocalDateTime.now(),
                            dueDate != null ? dueDate.toLocalDate() : null,
                            new DefaultRecord.Money(
                                    bookingflightpriceBfp.getBfpCurrencysales(),
                                    BigDecimal.valueOf(bookingflightpriceBfp.getBfpCommCalculated()).setScale(2, RoundingMode.HALF_UP)
                            ),
                            new ArrayList<>(List.of(new DefaultRecord.Log(
                                    LocalDateTime.now(),
                                    Constants.LOG_TYPE.INFO,
                                    "Create document"
                            ))),
                            new ArrayList<>(List.of(accountsItem)),
                            null,
                            null
                    );
                }
            }
        }

        return accountsPayable;
    }

    private DefaultRecord.AccountsReceivable createARByFlight(BookingflightpriceBfp bookingflightpriceBfp) {
        DefaultRecord.AccountsReceivable accountsReceivable = null;
        DefaultRecord.FinancialAccountSimple faFrom = null;
        DefaultRecord.FinancialAccountSimple faTo = null;
        DefaultRecord.Money money;
        Constants.RECEIVE_STATUS receiveStatus = Constants.RECEIVE_STATUS.NOT_RECEIVED;
        List<DefaultRecord.AccountsReceivableInvoice> receivableInvoices = new ArrayList<>();

        Optional<BookingflightsegmentBf> item = bookingflightpriceBfp.getBookingflightBfl().getBookingflightsegmentBfs().stream().findFirst();
        LocalDateTime dueDate = LocalDateTime.now();
        if (item.isPresent())
            dueDate = item.get().getBfsArrivalDate();

        if ((bookingflightpriceBfp.getBfpIntegratorfrom() != null) && (bookingflightpriceBfp.getCompanyComTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingflightpriceBfp.getBfpIntegratorfrom());
            faTo = checkOrCreateFinancialAccount(bookingflightpriceBfp.getCompanyComTo());

            money = new DefaultRecord.Money(
                    bookingflightpriceBfp.getBfpCurrencyNet(),
                    BigDecimal.valueOf(bookingflightpriceBfp.getBfpNet()).setScale(2, RoundingMode.HALF_UP)
            );

            receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                    new DefaultRecord.Invoice(
                            UUID.randomUUID(),
                            bookingflightpriceBfp.getId().getBfpBooking().toString(),
                            Constants.PAYMENT_STATUS.UNPAID,
                            LocalDateTime.now(),
                            dueDate != null ? dueDate.toLocalDate() : null,
                            LocalDateTime.now(),
                            money,
                            BigDecimal.ZERO,
                            BigDecimal.ZERO,
                            "Booking: " + bookingflightpriceBfp.getId().getBfpBooking(),
                            null
                    ),
                    LocalDate.now()
            ));
        } else if ((bookingflightpriceBfp.getCompanyComFrom() != null) && (bookingflightpriceBfp.getCompanyuserCouTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingflightpriceBfp.getCompanyComFrom());
            faTo = checkOrCreateFinancialAccount(bookingflightpriceBfp.getCompanyuserCouTo());

            money = new DefaultRecord.Money(
                    bookingflightpriceBfp.getBfpCurrencysales(),
                    BigDecimal.valueOf(bookingflightpriceBfp.getBfpSales()).setScale(2, RoundingMode.HALF_UP)
            );

            //We need to check if the booking it's already paid
            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingpaymentBkps())) {
                LocalDateTime finalDueDate = dueDate;
                bookingBok.getBookingpaymentBkps()
                        .forEach(bookingpaymentBkp -> {
                            String description = "Booking: " + bookingpaymentBkp.getId().getBkpBooking();

                            if (StringUtils.hasText(bookingpaymentBkp.getBkpLastCreditCardNumber())) {
                                description += " - Credit Card: " + bookingpaymentBkp.getBkpLastCreditCardNumber() +
                                        " - Authorization : " + bookingpaymentBkp.getBkpAuthorization();
                            }

                            receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                                    new DefaultRecord.Invoice(
                                            UUID.randomUUID(),
                                            bookingflightpriceBfp.getId().getBfpBooking().toString(),
                                            Arrays.stream(Constants.PAYMENT_STATUS.values())
                                                    .filter(e -> e.code.equals(bookingpaymentBkp.getBkpStatus()))
                                                    .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                                            LocalDateTime.now(),
                                            finalDueDate.toLocalDate(),
                                            LocalDateTime.now(),
                                            money,
                                            BigDecimal.ZERO,
                                            BigDecimal.ZERO,
                                            description,
                                            new ArrayList<>(List.of(new DefaultRecord.InvoiceReceive(
                                                    0,
                                                    LocalDate.now(),
                                                    Arrays.stream(Constants.PAYMENT_TYPE.values())
                                                            .filter(e -> e.toSaveCode.equals(bookingpaymentBkp.getBkpPaidby()))
                                                            .findFirst().orElse(Constants.PAYMENT_TYPE.INVOICED),
                                                    money,
                                                    description,
                                                    null
                                            )))
                                    ),
                                    LocalDate.now()
                            ));
                        });

                double totalReceived = bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .mapToDouble(BookingpaymentBkp::getBkpAmount)
                        .sum();

                if (totalReceived > 0.0)
                    receiveStatus = (totalReceived >= money.value().doubleValue()) ? Constants.RECEIVE_STATUS.RECEIVED : Constants.RECEIVE_STATUS.PARTIAL_RECEIVED;
            } else {
                receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                        new DefaultRecord.Invoice(
                                UUID.randomUUID(),
                                bookingflightpriceBfp.getId().getBfpBooking().toString(),
                                Constants.PAYMENT_STATUS.UNPAID,
                                LocalDateTime.now(),
                                dueDate.toLocalDate(),
                                LocalDateTime.now(),
                                money,
                                BigDecimal.ZERO,
                                BigDecimal.ZERO,
                                "Booking: " + bookingflightpriceBfp.getId().getBfpBooking(),
                                null
                        ),
                        LocalDate.now()
                ));
            }
        } else {
            money = null;
        }

        DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                bookingflightpriceBfp.getBookingflightBfl().getId().getBflId(),
                0,
                Constants.PRODUCT_TYPE.EVENT,
                bookingflightpriceBfp.getBookingflightBfl().getBflRecordLocator(),
                new DefaultRecord.BookingReference(
                        bookingflightpriceBfp.getBookingflightBfl().getId().getBflBooking(),
                        bookingflightpriceBfp.getBookingflightBfl().getId().getBflId(),
                        bookingflightpriceBfp.getBookingflightBfl().getBflSequence()
                ),
                money
        );

        if ((faFrom != null) && (faTo != null)) {
            accountsReceivable = new DefaultRecord.AccountsReceivable(
                    UUID.randomUUID(),
                    faFrom,
                    faTo,
                    Constants.FINANCIAL_TO_TYPE.SUPPLIER,
                    null,
                    receiveStatus,
                    LocalDateTime.now(),
                    dueDate != null ? dueDate.toLocalDate() : null,
                    money,
                    new ArrayList<>(List.of(new DefaultRecord.Log(
                            LocalDateTime.now(),
                            Constants.LOG_TYPE.INFO,
                            "Create document"
                    ))),
                    new ArrayList<>(List.of(accountsItem)),
                    !receivableInvoices.isEmpty() ? receivableInvoices : null,
                    null
            );
        }

        return accountsReceivable;
    }

    private DefaultRecord.AccountsPayable createAPByFlight(BookingflightpriceBfp bookingflightpriceBfp) {
        DefaultRecord.AccountsPayable accountsPayable = null;
        DefaultRecord.FinancialAccountSimple faFrom = null;
        DefaultRecord.FinancialAccountSimple faTo = null;
        DefaultRecord.Money money = null;
        Constants.PAYMENT_STATUS paymentStatus = Constants.PAYMENT_STATUS.UNPAID;
        List<DefaultRecord.Payment> payments = new ArrayList<>();

        if ((bookingflightpriceBfp.getBfpIntegratorfrom() != null) && (bookingflightpriceBfp.getCompanyComTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingflightpriceBfp.getCompanyComTo());
            faTo = checkOrCreateFinancialAccount(bookingflightpriceBfp.getBfpIntegratorfrom());

            money = new DefaultRecord.Money(
                    bookingflightpriceBfp.getBfpCurrencyNet(),
                    BigDecimal.valueOf(bookingflightpriceBfp.getBfpNet()).setScale(2, RoundingMode.HALF_UP)
            );
        } else if ((bookingflightpriceBfp.getCompanyComFrom() != null) && (bookingflightpriceBfp.getCompanyuserCouTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingflightpriceBfp.getCompanyuserCouTo());
            faTo = checkOrCreateFinancialAccount(bookingflightpriceBfp.getCompanyComFrom());

            money = new DefaultRecord.Money(
                    bookingflightpriceBfp.getBfpCurrencysales(),
                    BigDecimal.valueOf(bookingflightpriceBfp.getBfpSales()).setScale(2, RoundingMode.HALF_UP)
            );

            //We need to check if the booking it's already paid
            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingpaymentBkps())) {
                bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .forEach(bookingpaymentBkp -> {
                            String description = "Booking: " + bookingpaymentBkp.getId().getBkpBooking();

                            if (StringUtils.hasText(bookingpaymentBkp.getBkpLastCreditCardNumber())) {
                                description += " - Credit Card: " + bookingpaymentBkp.getBkpLastCreditCardNumber() +
                                        " - Authorization : " + bookingpaymentBkp.getBkpAuthorization();
                            }

                            payments.add(new DefaultRecord.Payment(
                                    payments.size(),
                                    bookingpaymentBkp.getBkpDate(),
                                    bookingpaymentBkp.getBkpDate(),
                                    Arrays.stream(Constants.PAYMENT_STATUS.values())
                                            .filter(e -> e.code.equals(bookingpaymentBkp.getBkpStatus()))
                                            .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                                    Arrays.stream(Constants.PAYMENT_METHOD.values())
                                            .filter(e -> e.code.equals(bookingpaymentBkp.getBkpPaidby()))
                                            .findFirst().orElse(Constants.PAYMENT_METHOD.INVOICE),
                                    new DefaultRecord.Money(
                                            bookingpaymentBkp.getBkpCurrency(),
                                            BigDecimal.valueOf(bookingpaymentBkp.getBkpAmount()).setScale(2, RoundingMode.HALF_UP)
                                    ),
                                    null,
                                    description,
                                    null
                            ));
                        });

                double totalPaid = bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .mapToDouble(BookingpaymentBkp::getBkpAmount)
                        .sum();

                if (totalPaid > 0.0)
                    paymentStatus = (totalPaid >= money.value().doubleValue()) ? Constants.PAYMENT_STATUS.PAID : Constants.PAYMENT_STATUS.PARTIAL_PAID;
            }
        }

        DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                bookingflightpriceBfp.getBookingflightBfl().getId().getBflId(),
                0,
                Constants.PRODUCT_TYPE.FLIGHT,
                bookingflightpriceBfp.getBookingflightBfl().getBflRecordLocator(),
                new DefaultRecord.BookingReference(
                        bookingflightpriceBfp.getBookingflightBfl().getId().getBflBooking(),
                        bookingflightpriceBfp.getBookingflightBfl().getId().getBflId(),
                        bookingflightpriceBfp.getBookingflightBfl().getBflSequence()
                ),
                money
        );

        if ((faFrom != null) && (faTo != null)) {
            Optional<BookingflightsegmentBf> item = bookingflightpriceBfp.getBookingflightBfl().getBookingflightsegmentBfs().stream().findFirst();
            LocalDateTime dueDate = null;
            if (item.isPresent())
                dueDate = item.get().getBfsArrivalDate();

            accountsPayable = new DefaultRecord.AccountsPayable(
                    UUID.randomUUID(),
                    faFrom,
                    faTo,
                    Constants.FINANCIAL_TO_TYPE.SUPPLIER,
                    null,
                    paymentStatus,
                    LocalDateTime.now(),
                    dueDate != null ? dueDate.toLocalDate() : LocalDate.now(),
                    money,
                    new ArrayList<>(List.of(new DefaultRecord.Log(
                            LocalDateTime.now(),
                            Constants.LOG_TYPE.INFO,
                            "Create document"
                    ))),
                    new ArrayList<>(List.of(accountsItem)),
                    !payments.isEmpty() ? payments : null,
                    null
            );
        }

        return accountsPayable;
    }

    private void createFinancialForBookingEvent() {
        this.bookingBok.getBookingeventBevs().stream()
                .filter(bookingeventBev -> !bookingeventBev.getBevStatus().equals(Constants.BOOKING_STATUS.CANCELLED.codeToSave))
                .forEach(bookingeventBev -> bookingeventBev.getBookingeventpriceBeps().stream()
                        .sorted((bev1, bev2) -> Integer.compare(bev1.getId().getBepSequence(), bev2.getId().getBepSequence()))
                        .forEach(bookingeventpriceBep -> {
                            DefaultRecord.AccountsPayable accountsPayable = createAPByEvent(bookingeventpriceBep);
                            if (accountsPayable != null)
                                this.financialResponse.accountsPayableList().add(accountsPayable);

                            DefaultRecord.AccountsReceivable accountsReceivable = createARByEvent(bookingeventpriceBep);
                            if (accountsReceivable != null)
                                this.financialResponse.accountsReceivableList().add(accountsReceivable);

                            DefaultRecord.AccountsPayable commissionPayable = createCommissionPayableByEvent(bookingeventpriceBep);
                            if (commissionPayable != null)
                                this.financialResponse.accountsPayableList().add(commissionPayable);

                            DefaultRecord.AccountsReceivable commissionReceivable = createCommissionReceivableByEvent(bookingeventpriceBep);
                            if (commissionReceivable != null)
                                this.financialResponse.accountsReceivableList().add(commissionReceivable);
                        }));
    }

    private DefaultRecord.AccountsReceivable createCommissionReceivableByEvent(BookingeventpriceBep bookingeventpriceBep) {
        DefaultRecord.AccountsReceivable accountsReceivable = null;

        if ((bookingeventpriceBep.getCompanyComFrom() != null) && (bookingeventpriceBep.getCompanyuserCouTo() != null) &&
                (bookingeventpriceBep.getBepCommValue() != null)) {
            if (bookingeventpriceBep.getBepCommValue() > 0.0) {
                DefaultRecord.FinancialAccountSimple faFrom = checkOrCreateFinancialAccount(bookingeventpriceBep.getCompanyuserCouTo());
                DefaultRecord.FinancialAccountSimple faTo = checkOrCreateFinancialAccount(bookingeventpriceBep.getCompanyComFrom());
                List<DefaultRecord.AccountsReceivableInvoice> receivableInvoices = new ArrayList<>();

                DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                        bookingeventpriceBep.getBookingeventBev().getId().getBevId(),
                        0,
                        Constants.PRODUCT_TYPE.EVENT,
                        bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveNameEn(),
                        new DefaultRecord.BookingReference(
                                bookingeventpriceBep.getBookingeventBev().getId().getBevBooking(),
                                bookingeventpriceBep.getBookingeventBev().getId().getBevId(),
                                bookingeventpriceBep.getBookingeventBev().getBevSequence()
                        ),
                        new DefaultRecord.Money(
                                bookingeventpriceBep.getBepCurrencysales(),
                                BigDecimal.valueOf(bookingeventpriceBep.getBepSales()).setScale(2, RoundingMode.HALF_UP)
                        )
                );

                if ((faFrom != null) && (faTo != null)) {
                    DefaultRecord.Money money = new DefaultRecord.Money(
                            bookingeventpriceBep.getBepCurrencysales(),
                            BigDecimal.valueOf(bookingeventpriceBep.getBepCommCalculated()).setScale(2, RoundingMode.HALF_UP)
                    );

                    receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                            new DefaultRecord.Invoice(
                                    UUID.randomUUID(),
                                    bookingeventpriceBep.getId().getBepBooking().toString(),
                                    Constants.PAYMENT_STATUS.UNPAID,
                                    LocalDateTime.now(),
                                    bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveDate().atZone(ZoneId.systemDefault()).toLocalDate(),
                                    LocalDateTime.now(),
                                    money,
                                    BigDecimal.ZERO,
                                    BigDecimal.ZERO,
                                    "Booking: " + bookingeventpriceBep.getId().getBepBooking(),
                                    null
                            ),
                            LocalDate.now()
                    ));

                    accountsReceivable = new DefaultRecord.AccountsReceivable(
                            UUID.randomUUID(),
                            faFrom,
                            faTo,
                            Constants.FINANCIAL_TO_TYPE.COMMISSION,
                            null,
                            Constants.RECEIVE_STATUS.NOT_RECEIVED,
                            LocalDateTime.now(),
                            bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveDate().atZone(ZoneId.systemDefault()).toLocalDate(),
                            money,
                            new ArrayList<>(List.of(new DefaultRecord.Log(
                                    LocalDateTime.now(),
                                    Constants.LOG_TYPE.INFO,
                                    "Create document"
                            ))),
                            new ArrayList<>(List.of(accountsItem)),
                            receivableInvoices,
                            null
                    );
                }
            }
        }

        return accountsReceivable;
    }

    private DefaultRecord.AccountsPayable createCommissionPayableByEvent(BookingeventpriceBep bookingeventpriceBep) {
        DefaultRecord.AccountsPayable accountsPayable = null;

        if ((bookingeventpriceBep.getCompanyComFrom() != null) &&
                (bookingeventpriceBep.getCompanyuserCouTo() != null) &&
                (bookingeventpriceBep.getBepCommValue() != null)) {
            if (bookingeventpriceBep.getBepCommValue() > 0.0) {
                DefaultRecord.FinancialAccountSimple faFrom = checkOrCreateFinancialAccount(bookingeventpriceBep.getCompanyComFrom());
                DefaultRecord.FinancialAccountSimple faTo = checkOrCreateFinancialAccount(bookingeventpriceBep.getCompanyuserCouTo());

                DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                        bookingeventpriceBep.getBookingeventBev().getId().getBevId(),
                        0,
                        Constants.PRODUCT_TYPE.EVENT,
                        bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveNameEn(),
                        new DefaultRecord.BookingReference(
                                bookingeventpriceBep.getBookingeventBev().getId().getBevBooking(),
                                bookingeventpriceBep.getBookingeventBev().getId().getBevId(),
                                bookingeventpriceBep.getBookingeventBev().getBevSequence()
                        ),
                        new DefaultRecord.Money(
                                bookingeventpriceBep.getBepCurrencysales(),
                                BigDecimal.valueOf(bookingeventpriceBep.getBepSales()).setScale(2, RoundingMode.HALF_UP)
                        )
                );

                if ((faFrom != null) && (faTo != null)) {
                    accountsPayable = new DefaultRecord.AccountsPayable(
                            UUID.randomUUID(),
                            faFrom,
                            faTo,
                            Constants.FINANCIAL_TO_TYPE.COMMISSION,
                            null,
                            Constants.PAYMENT_STATUS.UNPAID,
                            LocalDateTime.now(),
                            bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveDate().atZone(ZoneId.systemDefault()).toLocalDate(),
                            new DefaultRecord.Money(
                                    bookingeventpriceBep.getBepCurrencysales(),
                                    BigDecimal.valueOf(bookingeventpriceBep.getBepCommCalculated()).setScale(2, RoundingMode.HALF_UP)
                            ),
                            new ArrayList<>(List.of(new DefaultRecord.Log(
                                    LocalDateTime.now(),
                                    Constants.LOG_TYPE.INFO,
                                    "Create document"
                            ))),
                            new ArrayList<>(List.of(accountsItem)),
                            null,
                            null
                    );
                }
            }
        }

        return accountsPayable;
    }

    private DefaultRecord.AccountsReceivable createARByEvent(BookingeventpriceBep bookingeventpriceBep) {
        DefaultRecord.AccountsReceivable accountsReceivable = null;
        DefaultRecord.FinancialAccountSimple faFrom = null;
        DefaultRecord.FinancialAccountSimple faTo = null;
        DefaultRecord.Money money;
        Constants.RECEIVE_STATUS receiveStatus = Constants.RECEIVE_STATUS.NOT_RECEIVED;
        List<DefaultRecord.AccountsReceivableInvoice> receivableInvoices = new ArrayList<>();

        if ((bookingeventpriceBep.getBepIntegratorfrom() != null) && (bookingeventpriceBep.getCompanyComTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingeventpriceBep.getBepIntegratorfrom());
            faTo = checkOrCreateFinancialAccount(bookingeventpriceBep.getCompanyComTo());

            money = new DefaultRecord.Money(
                    bookingeventpriceBep.getBepCurrencynet(),
                    BigDecimal.valueOf(bookingeventpriceBep.getBepNet()).setScale(2, RoundingMode.HALF_UP)
            );

            receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                    new DefaultRecord.Invoice(
                            UUID.randomUUID(),
                            bookingeventpriceBep.getId().getBepBooking().toString(),
                            Constants.PAYMENT_STATUS.UNPAID,
                            LocalDateTime.now(),
                            bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveDate().atZone(ZoneId.systemDefault()).toLocalDate(),
                            LocalDateTime.now(),
                            money,
                            BigDecimal.ZERO,
                            BigDecimal.ZERO,
                            "Booking: " + bookingeventpriceBep.getId().getBepBooking(),
                            null
                    ),
                    LocalDate.now()
            ));
        } else if ((bookingeventpriceBep.getCompanyComFrom() != null) && (bookingeventpriceBep.getCompanyuserCouTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingeventpriceBep.getCompanyComFrom());
            faTo = checkOrCreateFinancialAccount(bookingeventpriceBep.getCompanyuserCouTo());

            money = new DefaultRecord.Money(
                    bookingeventpriceBep.getBepCurrencysales(),
                    BigDecimal.valueOf(bookingeventpriceBep.getBepSales()).setScale(2, RoundingMode.HALF_UP)
            );

            //We need to check if the booking it's already paid
            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingpaymentBkps())) {
                bookingBok.getBookingpaymentBkps()
                        .forEach(bookingpaymentBkp -> {
                            String description = "Booking: " + bookingpaymentBkp.getId().getBkpBooking();

                            if (StringUtils.hasText(bookingpaymentBkp.getBkpLastCreditCardNumber())) {
                                description += " - Credit Card: " + bookingpaymentBkp.getBkpLastCreditCardNumber() +
                                        " - Authorization : " + bookingpaymentBkp.getBkpAuthorization();
                            }

                            receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                                    new DefaultRecord.Invoice(
                                            UUID.randomUUID(),
                                            bookingeventpriceBep.getId().getBepBooking().toString(),
                                            Arrays.stream(Constants.PAYMENT_STATUS.values())
                                                    .filter(e -> e.code.equals(bookingpaymentBkp.getBkpStatus()))
                                                    .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                                            LocalDateTime.now(),
                                            bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveDate().atZone(ZoneId.systemDefault()).toLocalDate(),
                                            LocalDateTime.now(),
                                            money,
                                            BigDecimal.ZERO,
                                            BigDecimal.ZERO,
                                            description,
                                            new ArrayList<>(List.of(new DefaultRecord.InvoiceReceive(
                                                    0,
                                                    LocalDate.now(),
                                                    Arrays.stream(Constants.PAYMENT_TYPE.values())
                                                            .filter(e -> e.toSaveCode.equals(bookingpaymentBkp.getBkpPaidby()))
                                                            .findFirst().orElse(Constants.PAYMENT_TYPE.INVOICED),
                                                    money,
                                                    description,
                                                    null
                                            )))
                                    ),
                                    LocalDate.now()
                            ));
                        });

                double totalReceived = bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .mapToDouble(BookingpaymentBkp::getBkpAmount)
                        .sum();

                if (totalReceived > 0.0)
                    receiveStatus = (totalReceived >= money.value().doubleValue()) ? Constants.RECEIVE_STATUS.RECEIVED : Constants.RECEIVE_STATUS.PARTIAL_RECEIVED;
            } else {
                receivableInvoices.add(new DefaultRecord.AccountsReceivableInvoice(
                        new DefaultRecord.Invoice(
                                UUID.randomUUID(),
                                bookingeventpriceBep.getId().getBepBooking().toString(),
                                Constants.PAYMENT_STATUS.UNPAID,
                                LocalDateTime.now(),
                                bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveDate().atZone(ZoneId.systemDefault()).toLocalDate(),
                                LocalDateTime.now(),
                                money,
                                BigDecimal.ZERO,
                                BigDecimal.ZERO,
                                "Booking: " + bookingeventpriceBep.getId().getBepBooking(),
                                null
                        ),
                        LocalDate.now()
                ));
            }
        } else {
            money = null;
        }

        DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                bookingeventpriceBep.getBookingeventBev().getId().getBevId(),
                0,
                Constants.PRODUCT_TYPE.EVENT,
                bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveNameEn(),
                new DefaultRecord.BookingReference(
                        bookingeventpriceBep.getBookingeventBev().getId().getBevBooking(),
                        bookingeventpriceBep.getBookingeventBev().getId().getBevId(),
                        bookingeventpriceBep.getBookingeventBev().getBevSequence()
                ),
                money
        );

        if ((faFrom != null) && (faTo != null)) {
            accountsReceivable = new DefaultRecord.AccountsReceivable(
                    UUID.randomUUID(),
                    faFrom,
                    faTo,
                    Constants.FINANCIAL_TO_TYPE.SUPPLIER,
                    null,
                    receiveStatus,
                    LocalDateTime.now(),
                    bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveDate().atZone(ZoneId.systemDefault()).toLocalDate(),
                    money,
                    new ArrayList<>(List.of(new DefaultRecord.Log(
                            LocalDateTime.now(),
                            Constants.LOG_TYPE.INFO,
                            "Create document"
                    ))),
                    new ArrayList<>(List.of(accountsItem)),
                    !receivableInvoices.isEmpty() ? receivableInvoices : null,
                    null
            );
        }

        return accountsReceivable;
    }

    private DefaultRecord.AccountsPayable createAPByEvent(BookingeventpriceBep bookingeventpriceBep) {
        DefaultRecord.AccountsPayable accountsPayable = null;
        DefaultRecord.FinancialAccountSimple faFrom = null;
        DefaultRecord.FinancialAccountSimple faTo = null;
        DefaultRecord.Money money = null;
        Constants.PAYMENT_STATUS paymentStatus = Constants.PAYMENT_STATUS.UNPAID;
        List<DefaultRecord.Payment> payments = new ArrayList<>();

        if ((bookingeventpriceBep.getBepIntegratorfrom() != null) && (bookingeventpriceBep.getCompanyComTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingeventpriceBep.getCompanyComTo());
            faTo = checkOrCreateFinancialAccount(bookingeventpriceBep.getBepIntegratorfrom());

            money = new DefaultRecord.Money(
                    bookingeventpriceBep.getBepCurrencynet(),
                    BigDecimal.valueOf(bookingeventpriceBep.getBepNet()).setScale(2, RoundingMode.HALF_UP)
            );
        } else if ((bookingeventpriceBep.getCompanyComFrom() != null) && (bookingeventpriceBep.getCompanyuserCouTo() != null)) {
            faFrom = checkOrCreateFinancialAccount(bookingeventpriceBep.getCompanyuserCouTo());
            faTo = checkOrCreateFinancialAccount(bookingeventpriceBep.getCompanyComFrom());

            money = new DefaultRecord.Money(
                    bookingeventpriceBep.getBepCurrencysales(),
                    BigDecimal.valueOf(bookingeventpriceBep.getBepSales()).setScale(2, RoundingMode.HALF_UP)
            );

            //We need to check if the booking it's already paid
            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingpaymentBkps())) {
                bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .forEach(bookingpaymentBkp -> {
                            String description = "Booking: " + bookingpaymentBkp.getId().getBkpBooking();

                            if (StringUtils.hasText(bookingpaymentBkp.getBkpLastCreditCardNumber())) {
                                description += " - Credit Card: " + bookingpaymentBkp.getBkpLastCreditCardNumber() +
                                        " - Authorization : " + bookingpaymentBkp.getBkpAuthorization();
                            }

                            payments.add(new DefaultRecord.Payment(
                                    payments.size(),
                                    bookingpaymentBkp.getBkpDate(),
                                    bookingpaymentBkp.getBkpDate(),
                                    Arrays.stream(Constants.PAYMENT_STATUS.values())
                                            .filter(e -> e.code.equals(bookingpaymentBkp.getBkpStatus()))
                                            .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                                    Arrays.stream(Constants.PAYMENT_METHOD.values())
                                            .filter(e -> e.code.equals(bookingpaymentBkp.getBkpPaidby()))
                                            .findFirst().orElse(Constants.PAYMENT_METHOD.INVOICE),
                                    new DefaultRecord.Money(
                                            bookingpaymentBkp.getBkpCurrency(),
                                            BigDecimal.valueOf(bookingpaymentBkp.getBkpAmount()).setScale(2, RoundingMode.HALF_UP)
                                    ),
                                    null,
                                    description,
                                    null
                            ));
                        });

                double totalPaid = bookingBok.getBookingpaymentBkps().stream()
                        .filter(bookingpaymentBkp -> bookingpaymentBkp.getBkpStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .mapToDouble(BookingpaymentBkp::getBkpAmount)
                        .sum();

                if (totalPaid > 0.0)
                    paymentStatus = (totalPaid >= money.value().doubleValue()) ? Constants.PAYMENT_STATUS.PAID : Constants.PAYMENT_STATUS.PARTIAL_PAID;
            }
        }

        DefaultRecord.AccountsItem accountsItem = new DefaultRecord.AccountsItem(
                bookingeventpriceBep.getBookingeventBev().getId().getBevId(),
                0,
                Constants.PRODUCT_TYPE.EVENT,
                bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveNameEn(),
                new DefaultRecord.BookingReference(
                        bookingeventpriceBep.getBookingeventBev().getId().getBevBooking(),
                        bookingeventpriceBep.getBookingeventBev().getId().getBevId(),
                        bookingeventpriceBep.getBookingeventBev().getBevSequence()
                ),
                money
        );

        if ((faFrom != null) && (faTo != null)) {
            accountsPayable = new DefaultRecord.AccountsPayable(
                    UUID.randomUUID(),
                    faFrom,
                    faTo,
                    Constants.FINANCIAL_TO_TYPE.SUPPLIER,
                    null,
                    paymentStatus,
                    LocalDateTime.now(),
                    bookingeventpriceBep.getBookingeventBev().getBevEvent().getEveDate().atZone(ZoneId.systemDefault()).toLocalDate(),
                    money,
                    new ArrayList<>(List.of(new DefaultRecord.Log(
                            LocalDateTime.now(),
                            Constants.LOG_TYPE.INFO,
                            "Create document"
                    ))),
                    new ArrayList<>(List.of(accountsItem)),
                    !payments.isEmpty() ? payments : null,
                    null
            );
        }

        return accountsPayable;
    }

    private DefaultRecord.FinancialAccountSimple checkOrCreateFinancialAccount(Object accountItem) {
        DefaultRecord.FinancialAccountSimple financialAccountSimple = null;

        FinancialaccountFia financialaccountFia = null;
        DefaultRecord.AccountInfo accountInfo = null;
        if (accountItem instanceof CompanyCom companyCom) {
            financialaccountFia = financialaccountFiaRepository.findByCompany(companyCom.getId().getComId(),
                    companyCom.getId().getComSequence());

            if (financialaccountFia == null) {
                financialaccountFia = new FinancialaccountFia();
                financialaccountFia.setId(UUID.randomUUID());
                financialaccountFia.setCompanyCom(new CompanyCom(new CompanyComId(
                        companyCom.getId().getComId(),
                        companyCom.getId().getComSequence()
                )));
                financialaccountFia.setFiaType(Constants.ACCOUNT_TYPE.COMPANY.code);
                financialaccountFia.setFiaName(companyCom.getComName());
                financialaccountFia.setFiaEmail(companyCom.getComEmail());
                financialaccountFia.setFiaPhone(companyCom.getComPhone());
                financialaccountFia.setFiaCreate(LocalDate.now());
                financialaccountFia.setFiaEnabled(true);

                this.financialaccountFiaRepository.saveAndFlush(financialaccountFia);
            }

            accountInfo = new DefaultRecord.AccountInfo(
                    companyCom.getId().getComId(),
                    companyCom.getId().getComSequence(),
                    null,
                    null
            );
        } else if (accountItem instanceof CompanyintegratorCin companyintegratorCin) {
            financialaccountFia = financialaccountFiaRepository.findByIntegrator(companyintegratorCin.getId());

            if (financialaccountFia == null) {
                financialaccountFia = new FinancialaccountFia();
                financialaccountFia.setId(UUID.randomUUID());
                financialaccountFia.setFiaIntegrator(new CompanyintegratorCin(companyintegratorCin.getId()));
                financialaccountFia.setFiaType(Constants.ACCOUNT_TYPE.INTEGRATION.code);
                financialaccountFia.setFiaName(companyintegratorCin.getCinName());
                financialaccountFia.setFiaContactname("NOT INFORMED");
                financialaccountFia.setFiaEmail("NOT INFORMED");
                financialaccountFia.setFiaCreate(LocalDate.now());
                financialaccountFia.setFiaEnabled(true);

                this.financialaccountFiaRepository.saveAndFlush(financialaccountFia);
            }

            accountInfo = new DefaultRecord.AccountInfo(
                    null,
                    null,
                    companyintegratorCin.getId(),
                    null
            );
        } else if (accountItem instanceof CompanyuserCou companyuserCou) {
            financialaccountFia = financialaccountFiaRepository.findByCompanyUser(companyuserCou.getId().getCouCompany(),
                    companyuserCou.getId().getCouCompanySeq(), companyuserCou.getId().getCouId());

            if (financialaccountFia == null) {
                financialaccountFia = new FinancialaccountFia();
                financialaccountFia.setId(UUID.randomUUID());
                financialaccountFia.setCompanyuserCou(new CompanyuserCou(new CompanyuserCouId(
                        companyuserCou.getId().getCouCompany(),
                        companyuserCou.getId().getCouCompanySeq(),
                        companyuserCou.getId().getCouId()
                )));
                financialaccountFia.setFiaType(Constants.ACCOUNT_TYPE.USER.code);
                financialaccountFia.setFiaName(companyuserCou.getCouFirstname() + " " + companyuserCou.getCouLastname());
                financialaccountFia.setFiaEmail(companyuserCou.getCouEmail());
                financialaccountFia.setFiaPhone(companyuserCou.getCouPhone());
                financialaccountFia.setFiaCreate(LocalDate.now());
                financialaccountFia.setFiaEnabled(true);

                this.financialaccountFiaRepository.saveAndFlush(financialaccountFia);
            }

            accountInfo = new DefaultRecord.AccountInfo(
                    companyuserCou.getId().getCouCompany(),
                    companyuserCou.getId().getCouCompanySeq(),
                    null,
                    companyuserCou.getId().getCouId()
            );
        }

        if (financialaccountFia != null) {
            FinancialaccountFia finalFinancialaccountFia = financialaccountFia;
            financialAccountSimple = new DefaultRecord.FinancialAccountSimple(
                    financialaccountFia.getId(),
                    Arrays.stream(Constants.ACCOUNT_TYPE.values())
                            .filter(e -> e.code.equals(finalFinancialaccountFia.getFiaType()))
                            .findFirst().orElse(Constants.ACCOUNT_TYPE.OFFLINE),
                    accountInfo,
                    financialaccountFia.getFiaName()
            );
        }

        return financialAccountSimple;
    }

    private DefaultRecord.Financial createResponseWithError(Constants.ERROR_MESSAGES errorMessage) {
        return new DefaultRecord.Financial(
                null,
                null,
                new DefaultRecord.Message(
                        Constants.MESSAGE_TYPES.ERROR,
                        errorMessage.code,
                        errorMessage.name,
                        LocalDateTime.now()
                )
        );
    }

    public DefaultRecord.Financial create(DefaultRecord.FinancialRequest financialRequest) {
        DefaultRecord.Financial financial = createFinancialRecord(financialRequest);

        if (financial != null) {
            //Create all AP and AR Db objects
            List<AccountspayableAcp> accountspayableAcpList = createAccountspayableAcp(financial.accountsPayableList());
            List<AccountsreceivableAcr> accountsreceivableAcrList = createAccountsreceivableAcr(financial.accountsReceivableList());

            if (!CollectionUtils.isEmpty(accountspayableAcpList))
                this.accountspayableAcpRepository.saveAll(accountspayableAcpList);

            if (!CollectionUtils.isEmpty(accountsreceivableAcrList)) {
                accountsreceivableAcrList.forEach(accountsreceivableAcr -> accountsreceivableAcr
                        .getAccountsreceivableinvoiceitemAris().forEach(
                                accountsreceivableinvoiceitemAri -> this.accountsreceivableinvoiceAriRepository.save(accountsreceivableinvoiceitemAri.getAriInvoice()))
                );

                this.accountsreceivableAcrRepository.saveAll(accountsreceivableAcrList);
            }

        }

        return financial;
    }

    private List<AccountsreceivableAcr> createAccountsreceivableAcr(List<DefaultRecord.AccountsReceivable> accountsReceivables) {
        List<AccountsreceivableAcr> accountsreceivableAcrList = new ArrayList<>();

        accountsReceivables.forEach(accountsReceivable -> {
            AccountsreceivableAcr accountsreceivableAcr = new AccountsreceivableAcr();
            accountsreceivableAcr.setId(accountsReceivable.uuid());
            accountsreceivableAcr.setAcrFrom(new FinancialaccountFia(accountsReceivable.from().uuid()));
            accountsreceivableAcr.setAcrTo(new FinancialaccountFia(accountsReceivable.to().uuid()));
            accountsreceivableAcr.setAcrType(accountsReceivable.type().code);
            accountsreceivableAcr.setAcrStatus(accountsReceivable.status().code);
            accountsreceivableAcr.setAcrCreate(accountsReceivable.create());
            accountsreceivableAcr.setAcrDuedate(accountsReceivable.due());
            accountsreceivableAcr.setAcrCurrency(accountsReceivable.total().currency());
            accountsreceivableAcr.setAcrAmount(accountsReceivable.total().value().doubleValue());
            accountsreceivableAcr.setAcrCommissionType(accountsReceivable.commissionType() != null ? accountsReceivable.commissionType().label : null);
            accountsreceivableAcr.setAcrNotes(accountsReceivable.notes());

            if (!CollectionUtils.isEmpty(accountsReceivable.logs())) {
                accountsreceivableAcr.setAccountsreceivablelogsArls(new HashSet<>());

                accountsReceivable.logs().forEach(logItem -> accountsreceivableAcr.getAccountsreceivablelogsArls().add(AccountsreceivablelogsArl.builder()
                        .id(new AccountsreceivablelogsArlId(accountsreceivableAcr.getId(), logItem.date()))
                        .arlAccountsreceivable(new AccountsreceivableAcr(accountsreceivableAcr.getId()))
                        .arlType(logItem.type().code)
                        .arlDescription(logItem.description())
                        .build()));
            }

            if (!CollectionUtils.isEmpty(accountsReceivable.items())) {
                accountsreceivableAcr.setAccountsreceivableitemAris(new HashSet<>());

                accountsReceivable.items().forEach(accountsItem -> accountsreceivableAcr.getAccountsreceivableitemAris().add(AccountsreceivableitemAri.builder()
                        .id(new AccountsreceivableitemAriId(accountsreceivableAcr.getId(), accountsreceivableAcr.getAccountsreceivableitemAris().size()))
                        .ariAccountsreceivable(new AccountsreceivableAcr(accountsreceivableAcr.getId()))
                        .ariProdtype(accountsItem.type().toSaveCode)
                        .ariDescription(accountsItem.description())
                        .ariBooking(accountsItem.bookingReference().number())
                        .ariProductid(accountsItem.bookingReference().productId())
                        .ariProdsequence(accountsItem.bookingReference().sequence())
                        .ariCurrency(accountsItem.total().currency())
                        .ariAmount(accountsItem.total().value().doubleValue())
                        .build()));
            }

            //We need to create a new invoice to this product
            if (!CollectionUtils.isEmpty(accountsReceivable.invoices())) {
                accountsreceivableAcr.setAccountsreceivableinvoiceitemAris(new HashSet<>());

                //Create the invoice
                accountsReceivable.invoices().forEach(accountsReceivableInvoice -> {
                    AccountsreceivableinvoiceAri accountsreceivableinvoiceAri = new AccountsreceivableinvoiceAri();
                    accountsreceivableinvoiceAri.setId(accountsReceivableInvoice.invoice().uuid());
                    accountsreceivableinvoiceAri.setAriReference(accountsReceivableInvoice.invoice().reference());
                    accountsreceivableinvoiceAri.setAriStatus(accountsReceivableInvoice.invoice().status().code);
                    accountsreceivableinvoiceAri.setAriCreate(accountsReceivableInvoice.invoice().create());
                    accountsreceivableinvoiceAri.setAriDuedate(accountsReceivableInvoice.invoice().due());
                    accountsreceivableinvoiceAri.setAriSentdate(accountsReceivableInvoice.invoice().sentDate());
                    accountsreceivableinvoiceAri.setAriCurrency(accountsReceivableInvoice.invoice().total().currency());
                    accountsreceivableinvoiceAri.setAriTotal(accountsReceivableInvoice.invoice().total().value().doubleValue());
                    accountsreceivableinvoiceAri.setAriDiscount(accountsReceivableInvoice.invoice().discount().doubleValue());
                    accountsreceivableinvoiceAri.setAriVat(accountsReceivableInvoice.invoice().vat().doubleValue());
                    accountsreceivableinvoiceAri.setAriNotes(accountsReceivableInvoice.invoice().notes());

                    AccountsreceivableinvoiceitemAri accountsreceivableinvoiceitemAri = new AccountsreceivableinvoiceitemAri();
                    accountsreceivableinvoiceitemAri.setId(new AccountsreceivableinvoiceitemAriId(
                            accountsreceivableAcr.getId(),
                            accountsreceivableinvoiceAri.getId(),
                            LocalDate.now()
                    ));
                    accountsreceivableinvoiceitemAri.setAriAccountsreceivable(new AccountsreceivableAcr(accountsreceivableAcr.getId()));
                    accountsreceivableinvoiceitemAri.setAriInvoice(accountsreceivableinvoiceAri);

                    accountsreceivableAcr.getAccountsreceivableinvoiceitemAris().add(accountsreceivableinvoiceitemAri);
                });
            }

            accountsreceivableAcrList.add(accountsreceivableAcr);
        });

        return accountsreceivableAcrList;
    }

    private List<AccountspayableAcp> createAccountspayableAcp(List<DefaultRecord.AccountsPayable> accountsPayables) {
        List<AccountspayableAcp> accountspayableAcpList = new ArrayList<>();

        accountsPayables.forEach(accountsPayable -> {
            AccountspayableAcp accountspayableAcp = new AccountspayableAcp();
            accountspayableAcp.setId(accountsPayable.uuid());
            accountspayableAcp.setAcpFrom(new FinancialaccountFia(accountsPayable.from().uuid()));
            accountspayableAcp.setAcpTo(new FinancialaccountFia(accountsPayable.to().uuid()));
            accountspayableAcp.setAcpType(accountsPayable.type().code);
            accountspayableAcp.setAcpStatus(accountsPayable.status().code);
            accountspayableAcp.setAcpCreate(accountsPayable.create());
            accountspayableAcp.setAcpDuedate(accountsPayable.due());
            accountspayableAcp.setAcpCurrency(accountsPayable.total().currency());
            accountspayableAcp.setAcpAmount(accountsPayable.total().value().doubleValue());
            accountspayableAcp.setAcpCommissionType(accountsPayable.commissionType() != null ? accountsPayable.commissionType().label : null);
            accountspayableAcp.setAcpNotes(accountsPayable.notes());

            //Create logs
            if (!CollectionUtils.isEmpty(accountsPayable.logs())) {
                accountspayableAcp.setAccountspayablelogsApls(new HashSet<>());
                accountsPayable.logs().forEach(logItem -> accountspayableAcp.getAccountspayablelogsApls().add(AccountspayablelogsApl.builder()
                        .id(new AccountspayablelogsAplId(accountspayableAcp.getId(), logItem.date()))
                        .aplAccountspayable(new AccountspayableAcp(accountsPayable.uuid()))
                        .aplType(logItem.type().code)
                        .aplDescription(logItem.description())
                        .build()));
            }

            //Create items
            if (!CollectionUtils.isEmpty(accountsPayable.items())) {
                accountspayableAcp.setAccountspayableitemApis(new HashSet<>());

                accountsPayable.items().forEach(item -> accountspayableAcp.getAccountspayableitemApis().add(AccountspayableitemApi.builder()
                        .id(new AccountspayableitemApiId(accountspayableAcp.getId(), accountspayableAcp.getAccountspayableitemApis().size()))
                        .apiAccountspayable(new AccountspayableAcp(accountsPayable.uuid()))
                        .apiProdtype(item.type().toSaveCode)
                        .apiDescription(item.description())
                        .apiBooking(item.bookingReference().number())
                        .apiProductid(item.bookingReference().productId())
                        .apiProdsequence(item.bookingReference().sequence())
                        .apiCurrency(item.total().currency())
                        .apiAmount(item.total().value().doubleValue())
                        .build()));
            }

            accountspayableAcpList.add(accountspayableAcp);
        });

        return accountspayableAcpList;
    }

    public Page<DefaultRecord.AccountsPayableSimple> reportAccountsPayable(String bookingRef,
                                                                           Constants.FINANCIAL_TO_TYPE paymentType,
                                                                           Constants.PAYMENT_STATUS paymentStatus,
                                                                           LocalDate createStart, LocalDate createEnd,
                                                                           LocalDate dueStart, LocalDate dueEnd,
                                                                           PageRequest pageRequest) {
        Page<AccountspayableAcp> accountspayableAcpList = this.accountspayableAcpRepository.findAll(new Specification<AccountspayableAcp>() {
            @Override
            public Predicate toPredicate(Root<AccountspayableAcp> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicates = new ArrayList<>();

                if (!paymentStatus.equals(Constants.PAYMENT_STATUS.ALL)) {
                    Predicate statusPred = criteriaBuilder.equal(root.get("acpStatus"), paymentStatus.code);
                    predicates.add(statusPred);
                }

                if ((createStart != null) && (createEnd != null)) {
                    Predicate predicateStartDate = criteriaBuilder.greaterThanOrEqualTo(
                            criteriaBuilder.function("DATE_TRUNC", java.sql.Date.class, criteriaBuilder.literal("day"), root.get("acpCreate")),
                            criteriaBuilder.literal(java.sql.Date.valueOf(createStart))
                    );

                    Predicate predicateEndDate = criteriaBuilder.lessThanOrEqualTo(
                            criteriaBuilder.function("DATE_TRUNC", java.sql.Date.class, criteriaBuilder.literal("day"), root.get("acpCreate")),
                            criteriaBuilder.literal(java.sql.Date.valueOf(createEnd))
                    );

                    predicates.add(criteriaBuilder.and(predicateStartDate, predicateEndDate));
                }

                if ((dueStart != null) && (dueEnd != null)) {
                    Predicate predicateStartDate = criteriaBuilder.greaterThanOrEqualTo(
                            criteriaBuilder.function("DATE_TRUNC", java.sql.Date.class, criteriaBuilder.literal("day"), root.get("acpDuedate")),
                            criteriaBuilder.literal(java.sql.Date.valueOf(dueStart))
                    );

                    Predicate predicateEndDate = criteriaBuilder.lessThanOrEqualTo(
                            criteriaBuilder.function("DATE_TRUNC", java.sql.Date.class, criteriaBuilder.literal("day"), root.get("acpDuedate")),
                            criteriaBuilder.literal(java.sql.Date.valueOf(dueEnd))
                    );

                    predicates.add(criteriaBuilder.and(predicateStartDate, predicateEndDate));
                }

                return criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()]));
            }
        }, pageRequest);

        List<DefaultRecord.AccountsPayableSimple> accountsPayableSimpleList = new ArrayList<>(accountspayableAcpList.get().map(this::convertToAccountsPayableSimple).toList());

        return new PageImpl<>(accountsPayableSimpleList, accountspayableAcpList.getPageable(), accountspayableAcpList.getTotalElements());
    }

    private DefaultRecord.AccountsPayableSimple convertToAccountsPayableSimple(AccountspayableAcp accountspayableAcp) {
        DefaultRecord.BookingInformation bookingInformation = null;
        if (! CollectionUtils.isEmpty(accountspayableAcp.getAccountspayableitemApis())) {
            AccountspayableitemApi accountspayableitemApi = accountspayableAcp.getAccountspayableitemApis().stream().findFirst().orElse(null);
            if (accountspayableitemApi != null) {
                BookingBok bok = bookingBokRepository.findById(accountspayableitemApi.getApiBooking()).orElse(null);
                if (bok != null) {
                    bookingInformation = new DefaultRecord.BookingInformation(
                            accountspayableitemApi.getApiBooking(),
                            accountspayableitemApi.getApiProductid(),
                            accountspayableitemApi.getApiProdsequence(),
                            bok.getBokReference()
                    );
                }
            }
        }

        DefaultRecord.AccountsPayableSimple accountsPayableSimple = new DefaultRecord.AccountsPayableSimple(
                accountspayableAcp.getId(),
                returnFinancialAccountSimple(accountspayableAcp, "FROM"),
                returnFinancialAccountSimple(accountspayableAcp, "TO"),
                Arrays.stream(Constants.FINANCIAL_TO_TYPE.values())
                        .filter(e -> e.code.equals(accountspayableAcp.getAcpType()))
                        .findFirst().orElse(Constants.FINANCIAL_TO_TYPE.SUPPLIER),
                Arrays.stream(Constants.PAYMENT_STATUS.values())
                        .filter(e -> e.code.equals(accountspayableAcp.getAcpStatus()))
                        .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                bookingInformation,
                accountspayableAcp.getAcpCreate(),
                accountspayableAcp.getAcpDuedate(),
                new DefaultRecord.Money(
                        accountspayableAcp.getAcpCurrency(),
                        BigDecimal.valueOf(accountspayableAcp.getAcpAmount())
                )
        );

        return accountsPayableSimple;
    }

    private DefaultRecord.FinancialAccountSimple returnFinancialAccountSimple(Object object, String type) {
        if (object instanceof AccountspayableAcp accountspayableAcp) {
            if (type.equals("FROM")) {
                if (accountspayableAcp.getAcpFrom().getCompanyCom() != null) {
                    return returnFinancialAccountSimpleByCompany(accountspayableAcp, Constants.ACCOUNT_TYPE.COMPANY, type);
                } else if (accountspayableAcp.getAcpFrom().getFiaIntegrator() != null) {
                    return returnFinancialAccountSimpleByCompany(accountspayableAcp, Constants.ACCOUNT_TYPE.INTEGRATION, type);
                } else if (accountspayableAcp.getAcpFrom().getCompanyuserCou() != null) {
                    return returnFinancialAccountSimpleByCompany(accountspayableAcp, Constants.ACCOUNT_TYPE.USER, type);
                }
            } else if (type.equals("TO")) {
                if (accountspayableAcp.getAcpTo().getCompanyCom() != null) {
                    return returnFinancialAccountSimpleByCompany(accountspayableAcp, Constants.ACCOUNT_TYPE.COMPANY, type);
                } else if (accountspayableAcp.getAcpTo().getFiaIntegrator() != null) {
                    return returnFinancialAccountSimpleByCompany(accountspayableAcp, Constants.ACCOUNT_TYPE.INTEGRATION, type);
                } else if (accountspayableAcp.getAcpTo().getCompanyuserCou() != null) {
                    return returnFinancialAccountSimpleByCompany(accountspayableAcp, Constants.ACCOUNT_TYPE.USER, type);
                }
            }
        } else if (object instanceof AccountsreceivableAcr accountsreceivableAcr) {
            if (type.equals("FROM")) {
                if (accountsreceivableAcr.getAcrFrom().getCompanyCom() != null) {
                    return returnFinancialAccountSimpleByCompany(accountsreceivableAcr, Constants.ACCOUNT_TYPE.COMPANY, type);
                } else if (accountsreceivableAcr.getAcrFrom().getFiaIntegrator() != null) {
                    return returnFinancialAccountSimpleByCompany(accountsreceivableAcr, Constants.ACCOUNT_TYPE.INTEGRATION, type);
                } else if (accountsreceivableAcr.getAcrFrom().getCompanyuserCou() != null) {
                    return returnFinancialAccountSimpleByCompany(accountsreceivableAcr, Constants.ACCOUNT_TYPE.USER, type);
                }
            } else if (type.equals("TO")) {
                if (accountsreceivableAcr.getAcrTo().getCompanyCom() != null) {
                    return returnFinancialAccountSimpleByCompany(accountsreceivableAcr, Constants.ACCOUNT_TYPE.COMPANY, type);
                } else if (accountsreceivableAcr.getAcrTo().getFiaIntegrator() != null) {
                    return returnFinancialAccountSimpleByCompany(accountsreceivableAcr, Constants.ACCOUNT_TYPE.INTEGRATION, type);
                } else if (accountsreceivableAcr.getAcrTo().getCompanyuserCou() != null) {
                    return returnFinancialAccountSimpleByCompany(accountsreceivableAcr, Constants.ACCOUNT_TYPE.USER, type);
                }
            }
        }

        return null;
    }

    private DefaultRecord.FinancialAccountSimple returnFinancialAccountSimpleByCompany(AccountspayableAcp accountspayableAcp, Constants.ACCOUNT_TYPE accountType,  String type) {
        DefaultRecord.AccountInfo accountInfo = null;
        String name = null;
        if (accountType.equals(Constants.ACCOUNT_TYPE.COMPANY)) {
            accountInfo = new DefaultRecord.AccountInfo(
                    type.equals("FROM") ? accountspayableAcp.getAcpFrom().getCompanyCom().getId().getComId() : accountspayableAcp.getAcpTo().getCompanyCom().getId().getComId(),
                    type.equals("FROM") ? accountspayableAcp.getAcpFrom().getCompanyCom().getId().getComSequence() : accountspayableAcp.getAcpTo().getCompanyCom().getId().getComSequence(),
                    null,
                    null
            );

            name = type.equals("FROM") ? accountspayableAcp.getAcpFrom().getCompanyCom().getComName() : accountspayableAcp.getAcpTo().getCompanyCom().getComName();
        } else if (accountType.equals(Constants.ACCOUNT_TYPE.USER)) {
            accountInfo = new DefaultRecord.AccountInfo(
                    type.equals("FROM") ? accountspayableAcp.getAcpFrom().getCompanyuserCou().getId().getCouCompany() : accountspayableAcp.getAcpTo().getCompanyuserCou().getId().getCouCompany(),
                    type.equals("FROM") ? accountspayableAcp.getAcpFrom().getCompanyuserCou().getId().getCouCompanySeq() : accountspayableAcp.getAcpTo().getCompanyuserCou().getId().getCouCompanySeq(),
                    null,
                    type.equals("FROM") ? accountspayableAcp.getAcpFrom().getCompanyuserCou().getId().getCouId() : accountspayableAcp.getAcpTo().getCompanyuserCou().getId().getCouId()
            );

            name = type.equals("FROM") ? accountspayableAcp.getAcpFrom().getCompanyuserCou().getCompleteName() : accountspayableAcp.getAcpTo().getCompanyuserCou().getCompleteName();
        } else if (accountType.equals(Constants.ACCOUNT_TYPE.INTEGRATION)) {
            accountInfo = new DefaultRecord.AccountInfo(
                    null,
                    null,
                    type.equals("FROM") ? accountspayableAcp.getAcpFrom().getFiaIntegrator().getId() : accountspayableAcp.getAcpTo().getFiaIntegrator().getId(),
                    null
            );

            name = type.equals("FROM") ? accountspayableAcp.getAcpFrom().getFiaIntegrator().getCinName() : accountspayableAcp.getAcpTo().getFiaIntegrator().getCinName();
        }

        return new DefaultRecord.FinancialAccountSimple(
                type.equals("FROM") ? accountspayableAcp.getAcpFrom().getId() : accountspayableAcp.getAcpTo().getId(),
                accountType,
                accountInfo,
                name
        );
    }

    private DefaultRecord.FinancialAccountSimple returnFinancialAccountSimpleByCompany(AccountsreceivableAcr accountsreceivableAcr, Constants.ACCOUNT_TYPE accountType,  String type) {
        DefaultRecord.AccountInfo accountInfo = null;
        String name = null;
        if (accountType.equals(Constants.ACCOUNT_TYPE.COMPANY)) {
            accountInfo = new DefaultRecord.AccountInfo(
                    type.equals("FROM") ? accountsreceivableAcr.getAcrFrom().getCompanyCom().getId().getComId() : accountsreceivableAcr.getAcrTo().getCompanyCom().getId().getComId(),
                    type.equals("FROM") ? accountsreceivableAcr.getAcrFrom().getCompanyCom().getId().getComSequence() : accountsreceivableAcr.getAcrTo().getCompanyCom().getId().getComSequence(),
                    null,
                    null
            );

            name = type.equals("FROM") ? accountsreceivableAcr.getAcrFrom().getCompanyCom().getComName() : accountsreceivableAcr.getAcrTo().getCompanyCom().getComName();
        } else if (accountType.equals(Constants.ACCOUNT_TYPE.USER)) {
            accountInfo = new DefaultRecord.AccountInfo(
                    type.equals("FROM") ? accountsreceivableAcr.getAcrFrom().getCompanyuserCou().getId().getCouCompany() : accountsreceivableAcr.getAcrTo().getCompanyuserCou().getId().getCouCompany(),
                    type.equals("FROM") ? accountsreceivableAcr.getAcrFrom().getCompanyuserCou().getId().getCouCompanySeq() : accountsreceivableAcr.getAcrTo().getCompanyuserCou().getId().getCouCompanySeq(),
                    null,
                    type.equals("FROM") ? accountsreceivableAcr.getAcrFrom().getCompanyuserCou().getId().getCouId() : accountsreceivableAcr.getAcrTo().getCompanyuserCou().getId().getCouId()
            );

            name = type.equals("FROM") ? accountsreceivableAcr.getAcrFrom().getCompanyuserCou().getCompleteName() : accountsreceivableAcr.getAcrTo().getCompanyuserCou().getCompleteName();
        } else if (accountType.equals(Constants.ACCOUNT_TYPE.INTEGRATION)) {
            accountInfo = new DefaultRecord.AccountInfo(
                    null,
                    null,
                    type.equals("FROM") ? accountsreceivableAcr.getAcrFrom().getFiaIntegrator().getId() : accountsreceivableAcr.getAcrTo().getFiaIntegrator().getId(),
                    null
            );

            name = type.equals("FROM") ? accountsreceivableAcr.getAcrFrom().getFiaIntegrator().getCinName() : accountsreceivableAcr.getAcrTo().getFiaIntegrator().getCinName();
        }

        return new DefaultRecord.FinancialAccountSimple(
                type.equals("FROM") ? accountsreceivableAcr.getAcrFrom().getId() : accountsreceivableAcr.getAcrTo().getId(),
                accountType,
                accountInfo,
                name
        );
    }

    public Page<DefaultRecord.AccountsReceivableSimple> reportAccountsReceivable(String bookingRef,
                                                                                 Constants.FINANCIAL_TO_TYPE receiveType,
                                                                                 Constants.RECEIVE_STATUS receiveStatus,
                                                                                 LocalDate createStart, LocalDate createEnd,
                                                                                 LocalDate dueStart, LocalDate dueEnd, PageRequest pageRequest) {
        Page<AccountsreceivableAcr> accountsreceivableAcrList = this.accountsreceivableAcrRepository.findAll(new Specification<AccountsreceivableAcr>() {
            @Override
            public Predicate toPredicate(Root<AccountsreceivableAcr> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicates = new ArrayList<>();

                if (!receiveStatus.equals(Constants.RECEIVE_STATUS.ALL)) {
                    Predicate statusPred = criteriaBuilder.equal(root.get("acrStatus"), receiveStatus.code);
                    predicates.add(statusPred);
                }

                if ((createStart != null) && (createEnd != null)) {
                    Predicate predicateStartDate = criteriaBuilder.greaterThanOrEqualTo(
                            criteriaBuilder.function("DATE_TRUNC", java.sql.Date.class, criteriaBuilder.literal("day"), root.get("acrCreate")),
                            criteriaBuilder.literal(java.sql.Date.valueOf(createStart))
                    );

                    Predicate predicateEndDate = criteriaBuilder.lessThanOrEqualTo(
                            criteriaBuilder.function("DATE_TRUNC", java.sql.Date.class, criteriaBuilder.literal("day"), root.get("acrCreate")),
                            criteriaBuilder.literal(java.sql.Date.valueOf(createEnd))
                    );

                    predicates.add(criteriaBuilder.and(predicateStartDate, predicateEndDate));
                }

                if ((dueStart != null) && (dueEnd != null)) {
                    Predicate predicateStartDate = criteriaBuilder.greaterThanOrEqualTo(
                            criteriaBuilder.function("DATE_TRUNC", java.sql.Date.class, criteriaBuilder.literal("day"), root.get("acrDuedate")),
                            criteriaBuilder.literal(java.sql.Date.valueOf(dueStart))
                    );

                    Predicate predicateEndDate = criteriaBuilder.lessThanOrEqualTo(
                            criteriaBuilder.function("DATE_TRUNC", java.sql.Date.class, criteriaBuilder.literal("day"), root.get("acrDuedate")),
                            criteriaBuilder.literal(java.sql.Date.valueOf(dueEnd))
                    );

                    predicates.add(criteriaBuilder.and(predicateStartDate, predicateEndDate));
                }

                return criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()]));
            }
        }, pageRequest);

        List<DefaultRecord.AccountsReceivableSimple> accountsPayableSimpleList = new ArrayList<>(accountsreceivableAcrList.get().map(this::convertToAccountsReceivableSimple).toList());

        return new PageImpl<>(accountsPayableSimpleList, accountsreceivableAcrList.getPageable(), accountsreceivableAcrList.getTotalElements());
    }

    private DefaultRecord.AccountsReceivableSimple convertToAccountsReceivableSimple(AccountsreceivableAcr accountsreceivableAcr) {
        DefaultRecord.BookingInformation bookingInformation = null;
        if (! CollectionUtils.isEmpty(accountsreceivableAcr.getAccountsreceivableitemAris())) {
            AccountsreceivableitemAri accountsreceivableitemAri = accountsreceivableAcr.getAccountsreceivableitemAris().stream().findFirst().orElse(null);
            if (accountsreceivableitemAri != null) {
                BookingBok bok = bookingBokRepository.findById(accountsreceivableitemAri.getAriBooking()).orElse(null);
                if (bok != null) {
                    bookingInformation = new DefaultRecord.BookingInformation(
                            accountsreceivableitemAri.getAriBooking(),
                            accountsreceivableitemAri.getAriProductid(),
                            accountsreceivableitemAri.getAriProdsequence(),
                            bok.getBokReference()
                    );
                }
            }
        }

        DefaultRecord.AccountsReceivableSimple accountsPayableSimple = new DefaultRecord.AccountsReceivableSimple(
                accountsreceivableAcr.getId(),
                returnFinancialAccountSimple(accountsreceivableAcr, "FROM"),
                returnFinancialAccountSimple(accountsreceivableAcr, "TO"),
                Arrays.stream(Constants.FINANCIAL_TO_TYPE.values())
                        .filter(e -> e.code.equals(accountsreceivableAcr.getAcrType()))
                        .findFirst().orElse(Constants.FINANCIAL_TO_TYPE.SUPPLIER),
                Arrays.stream(Constants.RECEIVE_STATUS.values())
                        .filter(e -> e.code.equals(accountsreceivableAcr.getAcrStatus()))
                        .findFirst().orElse(Constants.RECEIVE_STATUS.NOT_RECEIVED),
                bookingInformation,
                accountsreceivableAcr.getAcrCreate(),
                accountsreceivableAcr.getAcrDuedate(),
                new DefaultRecord.Money(
                        accountsreceivableAcr.getAcrCurrency(),
                        BigDecimal.valueOf(accountsreceivableAcr.getAcrAmount())
                )
        );

        return accountsPayableSimple;
    }

    public UUID checkOrCreateTheFinancialAccount(DefaultRecord.FinancialAccountSimple financialAccountSimple) throws Exception {
        UUID uuid = null;
        FinancialaccountFia financialaccountFia = null;

        if (financialAccountSimple.type().equals(Constants.ACCOUNT_TYPE.COMPANY)) {
            financialaccountFia = this.financialaccountFiaRepository.findByCompany(financialAccountSimple.accountInfo().company(),
                    financialAccountSimple.accountInfo().companySequence());
        } else if (financialAccountSimple.type().equals(Constants.ACCOUNT_TYPE.INTEGRATION)) {
            financialaccountFia = this.financialaccountFiaRepository.findByIntegrator(financialAccountSimple.accountInfo().integrator());
        } else if (financialAccountSimple.type().equals(Constants.ACCOUNT_TYPE.USER)) {
            financialaccountFia = this.financialaccountFiaRepository.findByCompanyUser(financialAccountSimple.accountInfo().company(),
                    financialAccountSimple.accountInfo().companySequence(), financialAccountSimple.accountInfo().user());
        }

        if (financialaccountFia != null) {
            uuid = financialaccountFia.getId();
        } else {
            //Create a new one
            DefaultRecord.FinancialAccount financialAccount = create(
                    new DefaultRecord.FinancialAccount(
                            null,
                            financialAccountSimple.type(),
                            financialAccountSimple.accountInfo(),
                            financialAccountSimple.name(),
                            null,
                            null,
                            null,
                            null,
                            true,
                            null
                    )
            );

            if (financialAccount != null)
                uuid = financialAccount.uuid();
        }

        return uuid;
    }

    public DefaultRecord.FinancialAccount create(DefaultRecord.FinancialAccount financialAccount) throws Exception {
        FinancialaccountFia financialaccountFia = convertToFinancialaccountFia(financialAccount);
        financialaccountFia.setId(UUID.randomUUID());

        financialaccountFia = financialaccountFiaRepository.saveAndFlush(financialaccountFia);

        return convertToFinancialaccount(financialaccountFia);
    }

    private FinancialaccountFia convertToFinancialaccountFia(DefaultRecord.FinancialAccount financialAccount) {
        FinancialaccountFia financialaccountFia = new FinancialaccountFia();

        if (financialAccount.uuid() != null)
            financialaccountFia.setId(financialAccount.uuid());

        if (financialAccount.type().equals(Constants.ACCOUNT_TYPE.COMPANY)) {
            financialaccountFia.setCompanyCom(new CompanyCom(
                    new CompanyComId(
                            financialAccount.accountInfo().company(),
                            financialAccount.accountInfo().companySequence()
                    )
            ));
        } else if (financialAccount.type().equals(Constants.ACCOUNT_TYPE.INTEGRATION)) {
            financialaccountFia.setFiaIntegrator(new CompanyintegratorCin(
                    financialAccount.accountInfo().integrator()
            ));
        } else if (financialAccount.type().equals(Constants.ACCOUNT_TYPE.USER)) {
            financialaccountFia.setCompanyuserCou(new CompanyuserCou(
                    new CompanyuserCouId(
                            financialAccount.accountInfo().company(),
                            financialAccount.accountInfo().companySequence(),
                            financialAccount.accountInfo().user()
                    )
            ));
        }

        financialaccountFia.setFiaType(financialAccount.type().code);
        financialaccountFia.setFiaName(financialAccount.name());
        financialaccountFia.setFiaContactname(financialAccount.contactName());
        financialaccountFia.setFiaEmail(financialAccount.email() == null ? "--" : financialAccount.email());
        financialaccountFia.setFiaPhone(financialAccount.phone() == null ? "--" : financialAccount.phone());
        financialaccountFia.setFiaCreate(financialAccount.create() == null ? LocalDate.now() : financialAccount.create());
        financialaccountFia.setFiaEnabled(financialAccount.enable());
        financialaccountFia.setFiaNotes(financialAccount.notes());

        return financialaccountFia;
    }

    private DefaultRecord.FinancialAccount convertToFinancialaccount(FinancialaccountFia financialaccountFia) {
        return new DefaultRecord.FinancialAccount(
                financialaccountFia.getId(),
                Arrays.stream(Constants.ACCOUNT_TYPE.values())
                        .filter(e -> e.code.equals(financialaccountFia.getFiaType()))
                        .findFirst().orElse(Constants.ACCOUNT_TYPE.OFFLINE),
                null,
                financialaccountFia.getFiaName(),
                financialaccountFia.getFiaContactname(),
                financialaccountFia.getFiaEmail(),
                financialaccountFia.getFiaPhone(),
                financialaccountFia.getFiaCreate(),
                financialaccountFia.getFiaEnabled(),
                financialaccountFia.getFiaNotes()
        );
    }

    public DefaultRecord.FinancialAccountSimple convertToFinancialAccountSimple(FinancialaccountFia financialaccountFia) {
        DefaultRecord.AccountInfo accountInfo = null;
        if (financialaccountFia.getCompanyCom() != null) {
            accountInfo = new DefaultRecord.AccountInfo(
                    financialaccountFia.getCompanyCom().getId().getComId(),
                    financialaccountFia.getCompanyCom().getId().getComSequence(),
                    null,
                    null
            );
        } else if (financialaccountFia.getFiaIntegrator() != null) {
            accountInfo = new DefaultRecord.AccountInfo(
                    null,
                    null,
                    financialaccountFia.getFiaIntegrator().getId(),
                    null
            );
        } else if (financialaccountFia.getCompanyuserCou() != null) {
            accountInfo = new DefaultRecord.AccountInfo(
                    financialaccountFia.getCompanyuserCou().getId().getCouCompany(),
                    financialaccountFia.getCompanyuserCou().getId().getCouCompanySeq(),
                    null,
                    financialaccountFia.getCompanyuserCou().getId().getCouId()
            );
        }

        return new DefaultRecord.FinancialAccountSimple(
                financialaccountFia.getId(),
                Arrays.stream(Constants.ACCOUNT_TYPE.values())
                        .filter(e -> e.code.equals(financialaccountFia.getFiaType()))
                        .findFirst().orElse(Constants.ACCOUNT_TYPE.OFFLINE),
                accountInfo,
                financialaccountFia.getFiaName()
        );
    }
}
