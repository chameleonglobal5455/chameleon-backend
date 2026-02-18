package com.chameleonglobal.chameleonsetfinancial.service;

import com.chameleonglobal.chameleonsetfinancial.domain.dto.Constants;
import com.chameleonglobal.chameleonsetfinancial.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetfinancial.domain.dto.LibraryCommons;
import com.chameleonglobal.chameleonsetfinancial.domain.model.*;
import com.chameleonglobal.chameleonsetfinancial.exception.ChameleonException;
import com.chameleonglobal.chameleonsetfinancial.repository.AccountspayableAcpRepository;
import com.chameleonglobal.chameleonsetfinancial.repository.AccountspayableattachApaRepository;
import com.chameleonglobal.chameleonsetfinancial.repository.AccountspayablelogsAplRepository;
import com.chameleonglobal.chameleonsetfinancial.repository.AccountspayablepaymentAppRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class AccountsPayableService {
    private final AccountspayableAcpRepository accountspayableAcpRepository;
    private final AccountspayablelogsAplRepository accountspayablelogsAplRepository;
    private final AccountspayablepaymentAppRepository accountspayablepaymentAppRepository;
    private final FinancialService financialService;
    private final AccountspayableattachApaRepository accountspayableattachApaRepository;
    private final LibraryCommons libraryCommons;

    public AccountsPayableService(AccountspayableAcpRepository accountspayableAcpRepository, AccountspayablelogsAplRepository accountspayablelogsAplRepository, AccountspayablepaymentAppRepository accountspayablepaymentAppRepository, FinancialService financialService, AccountspayableattachApaRepository accountspayableattachApaRepository, LibraryCommons libraryCommons) {
        this.accountspayableAcpRepository = accountspayableAcpRepository;
        this.accountspayablelogsAplRepository = accountspayablelogsAplRepository;
        this.accountspayablepaymentAppRepository = accountspayablepaymentAppRepository;
        this.financialService = financialService;
        this.accountspayableattachApaRepository = accountspayableattachApaRepository;
        this.libraryCommons = libraryCommons;
    }

    public DefaultRecord.AccountsPayable search(UUID uuid) {
        DefaultRecord.AccountsPayable accountsPayable = null;

        Optional<AccountspayableAcp> accountspayableAcp = this.accountspayableAcpRepository.findById(uuid);
        if (accountspayableAcp.isPresent())
            accountsPayable = convertToAccountsPayable(accountspayableAcp.get());

        return accountsPayable;
    }

    private DefaultRecord.AccountsPayable convertToAccountsPayable(AccountspayableAcp accountspayableAcp) {
        DefaultRecord.AccountsPayable accountsPayable;
        List<DefaultRecord.Log> logs = null;
        List<DefaultRecord.AccountsItem> items = null;
        List<DefaultRecord.Payment> payments = null;

        if (!CollectionUtils.isEmpty(accountspayableAcp.getAccountspayablelogsApls()))
            logs = new ArrayList<>(accountspayableAcp.getAccountspayablelogsApls()
                    .stream().map(this::convertToLog).toList());

        if (!CollectionUtils.isEmpty(accountspayableAcp.getAccountspayableitemApis()))
            items = new ArrayList<>(accountspayableAcp.getAccountspayableitemApis()
                    .stream().map(this::convertToPayableItem).toList());

        if (!CollectionUtils.isEmpty(accountspayableAcp.getAccountspayablepaymentApps()))
            payments = new ArrayList<>(accountspayableAcp.getAccountspayablepaymentApps()
                    .stream().map(this::convertToPayment).toList());

        accountsPayable = new DefaultRecord.AccountsPayable(
                accountspayableAcp.getId(),
                financialService.convertToFinancialAccountSimple(accountspayableAcp.getAcpFrom()),
                financialService.convertToFinancialAccountSimple(accountspayableAcp.getAcpTo()),
                Arrays.stream(Constants.FINANCIAL_TO_TYPE.values())
                        .filter(e -> e.code.equals(accountspayableAcp.getAcpType()))
                        .findFirst().orElse(Constants.FINANCIAL_TO_TYPE.SUPPLIER),
                null,
                Arrays.stream(Constants.PAYMENT_STATUS.values())
                        .filter(e -> e.code.equals(accountspayableAcp.getAcpStatus()))
                        .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                accountspayableAcp.getAcpCreate(),
                accountspayableAcp.getAcpDuedate(),
                new DefaultRecord.Money(
                        accountspayableAcp.getAcpCurrency(),
                        BigDecimal.valueOf(accountspayableAcp.getAcpAmount())
                ),
                logs,
                items,
                payments,
                accountspayableAcp.getAcpNotes()
        );

        return accountsPayable;
    }

    private DefaultRecord.Log convertToLog(AccountspayablelogsApl accountspayablelogsApl) {
        return new DefaultRecord.Log(
                accountspayablelogsApl.getId().getApiDate(),
                Arrays.stream(Constants.LOG_TYPE.values())
                        .filter(e -> e.code.equals(accountspayablelogsApl.getAplType()))
                        .findFirst().orElse(Constants.LOG_TYPE.INFO),
                accountspayablelogsApl.getAplDescription()
        );
    }

    private DefaultRecord.AccountsItem convertToPayableItem(AccountspayableitemApi accountspayableitemApi) {
        return new DefaultRecord.AccountsItem(
                accountspayableitemApi.getId().getApiAccountspayable(),
                accountspayableitemApi.getId().getApiSequence(),
                Arrays.stream(Constants.PRODUCT_TYPE.values())
                        .filter(e -> e.code.equals(accountspayableitemApi.getApiProdtype()))
                        .findFirst().orElse(Constants.PRODUCT_TYPE.EVENT),
                accountspayableitemApi.getApiDescription(),
                new DefaultRecord.BookingReference(
                        accountspayableitemApi.getApiBooking(),
                        accountspayableitemApi.getApiProductid(),
                        accountspayableitemApi.getApiProdsequence()
                ),
                new DefaultRecord.Money(
                        accountspayableitemApi.getApiCurrency(),
                        BigDecimal.valueOf(accountspayableitemApi.getApiAmount())
                )
        );
    }

    private DefaultRecord.Payment convertToPayment(AccountspayablepaymentApp accountspayablepaymentApp) {
        List<DefaultRecord.Attach> attaches = null;
        if (!CollectionUtils.isEmpty(accountspayablepaymentApp.getAccountspayableattachApas()))
            attaches = new ArrayList<>(accountspayablepaymentApp.getAccountspayableattachApas()
                    .stream().map(this::convertToAttach).toList());

        return new DefaultRecord.Payment(
                accountspayablepaymentApp.getId().getAppSequence(),
                accountspayablepaymentApp.getAppCreate(),
                accountspayablepaymentApp.getAppDuedate(),
                Arrays.stream(Constants.PAYMENT_STATUS.values())
                        .filter(e -> e.code.equals(accountspayablepaymentApp.getAppStatus()))
                        .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                Arrays.stream(Constants.PAYMENT_METHOD.values())
                        .filter(e -> e.code.equals(accountspayablepaymentApp.getAppType()))
                        .findFirst().orElse(Constants.PAYMENT_METHOD.CREDIT_CARD),
                new DefaultRecord.Money(
                        accountspayablepaymentApp.getAppCurrency(),
                        BigDecimal.valueOf(accountspayablepaymentApp.getAppAmount())
                ),
                accountspayablepaymentApp.getAppInvoice(),
                accountspayablepaymentApp.getAppDescription(),
                attaches
        );
    }

    private DefaultRecord.Attach convertToAttach(AccountspayableattachApa accountspayableattachApa) {
        return new DefaultRecord.Attach(
                accountspayableattachApa.getId().getApaSequence(),
                accountspayableattachApa.getApaDate(),
                accountspayableattachApa.getApaAttachpath()
        );
    }

    public DefaultRecord.AccountsPayable update(UUID uuid, DefaultRecord.AccountsPayable accountsPayable) {
        Optional<AccountspayableAcp> accountspayableAcpSearch = this.accountspayableAcpRepository.findById(uuid);
        if (accountspayableAcpSearch.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts payable not found");

        AccountspayableAcp accountspayableAcp = convertToAccountspayableAcp(accountsPayable);

        if (!CollectionUtils.isEmpty(accountsPayable.items())) {
            AccountspayableAcp finalAccountspayableAcp = accountspayableAcp;

            accountspayableAcp.getAccountspayableitemApis()
                    .forEach(accountspayableitemApi ->
                            accountspayableitemApi.getId().setApiAccountspayable(finalAccountspayableAcp.getId()));
        }

        if (accountspayableAcp.getAcpAmount() > 0.0)
            accountspayableAcp = accountspayableAcpRepository.save(accountspayableAcp);

        //Create a start log to the new log option UPDATE
        createAccountspayablelogsApl(accountspayableAcp.getId(), Constants.LOG_TYPE.INFO, "Update accounts payable");

        return convertToAccountsPayable(accountspayableAcp);
    }

    private AccountspayablelogsApl createAccountspayablelogsApl(UUID uuid, Constants.LOG_TYPE type, String description) {
        AccountspayablelogsApl accountspayablelogsApl = new AccountspayablelogsApl();
        accountspayablelogsApl.setId(new AccountspayablelogsAplId(
                uuid,
                LocalDateTime.now()
        ));
        accountspayablelogsApl.setAplType(type.code);
        accountspayablelogsApl.setAplDescription(description);

        return this.accountspayablelogsAplRepository.save(accountspayablelogsApl);
    }

    private AccountspayableAcp convertToAccountspayableAcp(DefaultRecord.AccountsPayable accountsPayable) {
        AccountspayableAcp accountspayableAcp = new AccountspayableAcp();

        accountspayableAcp.setId(accountsPayable.uuid() != null ? accountsPayable.uuid() : UUID.randomUUID());
        if (accountsPayable.from() != null && accountsPayable.from().uuid() == null ||
                accountsPayable.to() != null && accountsPayable.to().uuid() == null) {
            try {
                checkIfAccountFinancialAlreadyExists(accountsPayable, accountspayableAcp);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            accountspayableAcp.setAcpFrom(new FinancialaccountFia(accountsPayable.from().uuid()));
            accountspayableAcp.setAcpTo(new FinancialaccountFia(accountsPayable.to().uuid()));
        }
        accountspayableAcp.setAcpType(accountsPayable.type() != null ? accountsPayable.type().code : null);
        accountspayableAcp.setAcpCommissionType(accountsPayable.commissionType() != null ? accountsPayable.commissionType().label : null);
        accountspayableAcp.setAcpStatus(accountsPayable.status() != null ? accountsPayable.status().code : null);
        accountspayableAcp.setAcpCreate(accountsPayable.create() != null ? accountsPayable.create() : LocalDateTime.now());
        accountspayableAcp.setAcpDuedate(accountsPayable.due() != null ? accountsPayable.due() : LocalDate.now());
        accountspayableAcp.setAcpCurrency(accountsPayable.total().currency());
        accountspayableAcp.setAcpAmount(accountsPayable.total().value().doubleValue());
        accountspayableAcp.setAcpNotes(accountsPayable.notes() != null ? accountsPayable.notes() : null);

        if (!CollectionUtils.isEmpty(accountsPayable.items())) {
            accountspayableAcp.setAccountspayableitemApis(new HashSet<>(
                    accountsPayable.items().stream().map(this::convertToAccountspayableitemApi).toList()
            ));

            accountspayableAcp.getAccountspayableitemApis()
                    .forEach(accountspayableitemApi ->
                            accountspayableitemApi.getId().setApiAccountspayable(accountsPayable.uuid()));
        }

        if (!CollectionUtils.isEmpty(accountsPayable.payments())) {
            accountspayableAcp.setAccountspayablepaymentApps(new HashSet<>());

            int nextSequence = this.accountspayablepaymentAppRepository.getNextSequence(accountspayableAcp.getId()).intValue();

            for (DefaultRecord.Payment payment : accountsPayable.payments()) {
                nextSequence++;
                accountspayableAcp.getAccountspayablepaymentApps()
                        .add(createAccountspayablepaymentApp(accountspayableAcp.getId(), payment, nextSequence));
            }
        }

        return accountspayableAcp;
    }

    private AccountspayablepaymentApp createAccountspayablepaymentApp(UUID uuid, DefaultRecord.Payment payment, int nextSequence) {
        AccountspayablepaymentApp accountspayablepaymentApp = new AccountspayablepaymentApp(
                new AccountspayablepaymentAppId(
                        uuid,
                        nextSequence
                )
        );
        accountspayablepaymentApp.setAppCreate(payment.date() == null ? LocalDate.now() : payment.date());
        accountspayablepaymentApp.setAppDuedate(payment.dueDate() == null ? LocalDate.now() : payment.dueDate());
        accountspayablepaymentApp.setAppStatus(payment.status().code);
        accountspayablepaymentApp.setAppType(payment.type().code);
        accountspayablepaymentApp.setAppCurrency(payment.total().currency());
        accountspayablepaymentApp.setAppAmount(payment.total().value().doubleValue());
        accountspayablepaymentApp.setAppInvoice(payment.invoice());
        accountspayablepaymentApp.setAppDescription(payment.description());

        return accountspayablepaymentApp;
    }

    private AccountspayableitemApi convertToAccountspayableitemApi(DefaultRecord.AccountsItem accountsItem) {
        AccountspayableitemApi accountspayableitemApi = new AccountspayableitemApi();
        accountspayableitemApi.setId(new AccountspayableitemApiId(
                accountsItem.uuid() != null ? accountsItem.uuid() : UUID.randomUUID(),
                accountsItem.sequence()
        ));
        accountspayableitemApi.setApiProdtype(accountsItem.type() != null ? accountsItem.type().code : null);
        accountspayableitemApi.setApiDescription(accountsItem.description());
        accountspayableitemApi.setApiBooking(accountsItem.bookingReference().number());
        accountspayableitemApi.setApiProductid(accountsItem.bookingReference().productId());
        accountspayableitemApi.setApiProdsequence(accountsItem.bookingReference().sequence());
        accountspayableitemApi.setApiCurrency(accountsItem.total().currency());
        accountspayableitemApi.setApiAmount(accountsItem.total().value().doubleValue());

        return accountspayableitemApi;
    }

    private AccountspayableAcp checkIfAccountFinancialAlreadyExists(DefaultRecord.AccountsPayable accountsPayable,
                                                                    AccountspayableAcp accountspayableAcp) throws Exception {
        //Let's check the account
        if (accountsPayable.from().uuid() != null)
            accountspayableAcp.setAcpFrom(
                    new FinancialaccountFia(
                            financialService.checkOrCreateTheFinancialAccount(accountsPayable.from())
                    )
            );

        //Let's check the account
        if (accountsPayable.to().uuid() != null)
            accountspayableAcp.setAcpTo(
                    new FinancialaccountFia(
                            financialService.checkOrCreateTheFinancialAccount(accountsPayable.to())
                    )
            );

        return accountspayableAcp;
    }

    public DefaultRecord.AccountsPayable updateDueDate(UUID uuid, LocalDate dueDate) {
        Optional<AccountspayableAcp> accountspayableAcpOptional = accountspayableAcpRepository.findById(uuid);
        if (accountspayableAcpOptional.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts payable not found");

        AccountspayableAcp accountspayableAcp = accountspayableAcpOptional.get();

        if (dueDate != null) {
            accountspayableAcpRepository.updateAccountsPayableAcpToDueDate(uuid, dueDate);
            accountspayableAcp.setAcpDuedate(dueDate);
        }

        //Create a start log to the new log option UPDATE
        createAccountspayablelogsApl(accountspayableAcp.getId(), Constants.LOG_TYPE.INFO, "Update due date to " + dueDate);

        return convertToAccountsPayable(accountspayableAcp);
    }

    public DefaultRecord.Payment registerPayment(UUID uuid, DefaultRecord.Payment payment) {
        Optional<AccountspayableAcp> accountspayableAcpOptional = accountspayableAcpRepository.findById(uuid);
        if (accountspayableAcpOptional.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts payable not found");

        AccountspayableAcp accountspayableAcp = accountspayableAcpOptional.get();

        int nextSequence = accountspayablepaymentAppRepository.getNextSequence(uuid).intValue();
        nextSequence++;
        AccountspayablepaymentApp accountspayablepaymentApp = createAccountspayablepaymentApp(uuid, payment, nextSequence);

        accountspayablepaymentApp = accountspayablepaymentAppRepository.save(accountspayablepaymentApp);

        //Create a start log to the new log option UPDATE
        createAccountspayablelogsApl(uuid, Constants.LOG_TYPE.INFO, "Payment registered");

        //We need to check if the payment total its equals or more them total of products, if yes we will update the accountspayableAcp tp PAID
        checkOrUpdateAccountsPayableStatus(accountspayableAcp, accountspayablepaymentApp, "NEW");

        return convertToPayment(accountspayablepaymentApp);
    }

    private void checkOrUpdateAccountsPayableStatus(AccountspayableAcp accountspayableAcp,
                                                    AccountspayablepaymentApp accountspayablepaymentApp,
                                                    String Action) {
        //Sum all paid
        BigDecimal totalPaidAmount = BigDecimal.ZERO;

        switch (Action) {
            case "NEW" -> {
                //total to all AccountspayablepaymentApp paid
                if (!CollectionUtils.isEmpty(accountspayableAcp.getAccountspayablepaymentApps()))
                    totalPaidAmount = accountspayableAcp.getAccountspayablepaymentApps().stream()
                            .filter(payment -> payment.getAppStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                            .map(payment -> BigDecimal.valueOf(payment.getAppAmount()))
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                //Add the paid now
                totalPaidAmount = totalPaidAmount.add(BigDecimal.valueOf(accountspayablepaymentApp.getAppAmount()));
            }
            case "UPDATE" -> {
                //total to all AccountspayablepaymentApp paid without the app to update
                totalPaidAmount = accountspayableAcp.getAccountspayablepaymentApps().stream()
                        .filter(payment -> !payment.getId().getAppSequence().equals(accountspayablepaymentApp.getId().getAppSequence()))
                        .filter(payment -> payment.getAppStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                        .map(payment -> BigDecimal.valueOf(payment.getAppAmount()))
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

                //check if we need add the paid
                if (accountspayablepaymentApp.getAppStatus().equals(Constants.PAYMENT_STATUS.PAID.code)) {
                    totalPaidAmount = totalPaidAmount.add(BigDecimal.valueOf(accountspayablepaymentApp.getAppAmount()));
                }
            }
            case "DELETE" -> {
                if (!CollectionUtils.isEmpty(accountspayableAcp.getAccountspayablepaymentApps()))
                    //total to all AccountspayablepaymentApp paid without th app to delete
                    totalPaidAmount = accountspayableAcp.getAccountspayablepaymentApps().stream()
                            .filter(payment -> !payment.getId().getAppSequence().equals(accountspayablepaymentApp.getId().getAppSequence()))
                            .filter(payment -> payment.getAppStatus().equals(Constants.PAYMENT_STATUS.PAID.code))
                            .map(payment -> BigDecimal.valueOf(payment.getAppAmount()))
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
            }
        }

        //If the payment it's equal's or more then the total
        if (totalPaidAmount.doubleValue() >= accountspayableAcp.getAcpAmount().doubleValue()) {
            accountspayableAcpRepository.updateAccountsPayableAcpToStatus(Constants.PAYMENT_STATUS.PAID.code, accountspayableAcp.getId());
        } else if (totalPaidAmount.doubleValue() > 0.0 && (totalPaidAmount.doubleValue() < accountspayableAcp.getAcpAmount())) {
            accountspayableAcpRepository.updateAccountsPayableAcpToStatus(Constants.PAYMENT_STATUS.PARTIAL_PAID.code, accountspayableAcp.getId());
        } else {
            accountspayableAcpRepository.updateAccountsPayableAcpToStatus(Constants.PAYMENT_STATUS.UNPAID.code, accountspayableAcp.getId());
        }
    }

    public DefaultRecord.Payment updatePayment(UUID uuid, DefaultRecord.Payment payment) {
        Optional<AccountspayableAcp> accountspayableAcpOptional = accountspayableAcpRepository.findById(uuid);
        if (accountspayableAcpOptional.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts payable not found");

        AccountspayableAcp accountspayableAcp = accountspayableAcpOptional.get();

        AccountspayablepaymentApp accountspayablepaymentApp = accountspayablepaymentAppRepository.searchApp(uuid, payment.sequence());
        if (accountspayablepaymentApp == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts payable payment not found");

        this.accountspayablepaymentAppRepository.updateAccountspayablepaymentApp(
                uuid,
                payment.sequence(),
                payment.date(),
                payment.dueDate(),
                payment.status().code,
                payment.type().code,
                payment.total().currency(),
                payment.total().value().doubleValue(),
                payment.invoice(),
                payment.description()
        );

        accountspayablepaymentApp.setAppAmount(payment.total().value().doubleValue());
        accountspayablepaymentApp.setAppStatus(payment.status().code);

        //Create a start log to the new log option UPDATE
        createAccountspayablelogsApl(uuid, Constants.LOG_TYPE.INFO, "Payment updated");

        //We need to check if the payment total its equals or more them total of products, if yes we will update the accountspayableAcp tp PAID
        checkOrUpdateAccountsPayableStatus(accountspayableAcp, accountspayablepaymentApp, "UPDATE");

        return convertToPayment(accountspayablepaymentApp);
    }

    public void deletePayment(UUID uuid, Integer sequence) {
        Optional<AccountspayableAcp> accountspayableAcpOptional = accountspayableAcpRepository.findById(uuid);
        if (accountspayableAcpOptional.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts payable not found");

        AccountspayableAcp accountspayableAcp = accountspayableAcpOptional.get();

        AccountspayablepaymentApp accountspayablepaymentApp = accountspayablepaymentAppRepository.searchApp(uuid, sequence);
        if (accountspayablepaymentApp == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts payable payment not found");

        //delete all accounts payable attach
        this.accountspayableattachApaRepository.deleteAllAccountspayableattachApa(uuid, sequence);

        //delete accounts payable payment
        this.accountspayablepaymentAppRepository.delete(accountspayablepaymentApp);

        //Create a start log to the new log option UPDATE
        createAccountspayablelogsApl(uuid, Constants.LOG_TYPE.INFO, "Payment updated");

        //We need to check if the payment total its equals or more them total of products, if yes we will update the accountspayableAcp tp PAID
        checkOrUpdateAccountsPayableStatus(accountspayableAcp, accountspayablepaymentApp, "DELETE");
    }

    public DefaultRecord.Attach registerAttach(UUID uuid, Integer paymentSequence, MultipartFile multipartFile) {
        Optional<AccountspayableAcp> accountspayableAcpOptional = accountspayableAcpRepository.findById(uuid);
        if (accountspayableAcpOptional.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts payable not found");

        AccountspayableAcp accountspayableAcp = accountspayableAcpOptional.get();

        //Save the object inside the S2 - AWS first after that save the information
        String pathToUpload = "accounts-payable/attach/" + uuid + "/";

        String fileCompletePath = libraryCommons.uploadFileToS3Bucket(pathToUpload, multipartFile);

        AccountspayableattachApa accountspayableattachApa = createAccountspayableattachApa(uuid, paymentSequence, fileCompletePath);
        accountspayableattachApaRepository.save(accountspayableattachApa);

        return convertToAttach(accountspayableattachApa);
    }

    private AccountspayableattachApa createAccountspayableattachApa(UUID uuid, Integer paymentSequence, String fileCompletePath) {
        int nextSequence = accountspayableattachApaRepository.getNextSequence(uuid, paymentSequence).intValue();

        AccountspayableattachApa accountspayableattachApa = new AccountspayableattachApa();
        accountspayableattachApa.setId(new AccountspayableattachApaId(
                uuid,
                paymentSequence,
                ++nextSequence
        ));
        accountspayableattachApa.setApaAttachpath(fileCompletePath);

        return accountspayableattachApa;
    }

    public void deleteAttach(UUID uuid, Integer paymentSequence, Integer attachSequence) throws Exception {
        Optional<AccountspayableAcp> accountspayableAcpOptional = accountspayableAcpRepository.findById(uuid);
        if (accountspayableAcpOptional.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts payable not found");

        AccountspayableattachApa accountspayableattachApa = accountspayableattachApaRepository.searchApa(uuid, paymentSequence, attachSequence);
        if (accountspayableattachApa == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts Payable Attach not found");

        //Remove file to AWS
        libraryCommons.deleteFileToS3Bucket(accountspayableattachApa.getApaAttachpath());

        //remove apa
        accountspayableattachApaRepository.delete(accountspayableattachApa);
    }
}