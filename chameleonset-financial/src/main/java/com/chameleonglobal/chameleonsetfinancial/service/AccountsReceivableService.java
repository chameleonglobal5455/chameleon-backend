package com.chameleonglobal.chameleonsetfinancial.service;

import com.chameleonglobal.chameleonsetfinancial.domain.dto.Constants;
import com.chameleonglobal.chameleonsetfinancial.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetfinancial.domain.dto.LibraryCommons;
import com.chameleonglobal.chameleonsetfinancial.domain.model.*;
import com.chameleonglobal.chameleonsetfinancial.exception.ChameleonException;
import com.chameleonglobal.chameleonsetfinancial.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class AccountsReceivableService {
    private final AccountsreceivableAcrRepository accountsreceivableAcrRepository;
    private final FinancialService financialService;
    private final AccountsreceivablelogsArlRepository accountsreceivablelogsArlRepository;
    private final AccountsreceivableinvoiceAriRepository accountsreceivableinvoiceAriRepository;
    private final AccountsreceivableinvoicereceiveattachAraRepository accountsreceivableinvoicereceiveattachAraRepository;
    private final LibraryCommons libraryCommons;
    private final AccountsreceivableinvoicereceiveArrRepository accountsreceivableinvoicereceiveArrRepository;
    private final AccountsreceivableinvoiceitemAriRepository accountsreceivableinvoiceitemAriRepository;
    private final AccountsreceivableitemAriRepository accountsreceivableitemAriRepository;

    public AccountsReceivableService(AccountsreceivableAcrRepository accountsreceivableAcrRepository, FinancialService financialService, AccountsreceivablelogsArlRepository accountsreceivablelogsArlRepository, AccountsreceivableinvoiceAriRepository accountsreceivableinvoiceAriRepository, AccountsreceivableinvoicereceiveattachAraRepository accountsreceivableinvoicereceiveattachAraRepository, LibraryCommons libraryCommons, AccountsreceivableinvoicereceiveArrRepository accountsreceivableinvoicereceiveArrRepository, AccountsreceivableinvoiceitemAriRepository accountsreceivableinvoiceitemAriRepository, AccountsreceivableitemAriRepository accountsreceivableitemAriRepository) {
        this.accountsreceivableAcrRepository = accountsreceivableAcrRepository;
        this.financialService = financialService;
        this.accountsreceivablelogsArlRepository = accountsreceivablelogsArlRepository;
        this.accountsreceivableinvoiceAriRepository = accountsreceivableinvoiceAriRepository;
        this.accountsreceivableinvoicereceiveattachAraRepository = accountsreceivableinvoicereceiveattachAraRepository;
        this.libraryCommons = libraryCommons;
        this.accountsreceivableinvoicereceiveArrRepository = accountsreceivableinvoicereceiveArrRepository;
        this.accountsreceivableinvoiceitemAriRepository = accountsreceivableinvoiceitemAriRepository;
        this.accountsreceivableitemAriRepository = accountsreceivableitemAriRepository;
    }

    public DefaultRecord.AccountsReceivable search(UUID uuid) {
        DefaultRecord.AccountsReceivable accountsReceivable = null;

        Optional<AccountsreceivableAcr> accountsreceivableAcr = accountsreceivableAcrRepository.findById(uuid);
        if (accountsreceivableAcr.isPresent())
            accountsReceivable = convertToAccountsReceivable(accountsreceivableAcr.get());

        return accountsReceivable;
    }

    private DefaultRecord.AccountsReceivable convertToAccountsReceivable(AccountsreceivableAcr accountsreceivableAcr) {
        List<DefaultRecord.Log> logs = null;
        List<DefaultRecord.AccountsItem> items = null;
        List<DefaultRecord.AccountsReceivableInvoice> invoices = null;

        if (!CollectionUtils.isEmpty(accountsreceivableAcr.getAccountsreceivablelogsArls()))
            logs = new ArrayList<>(accountsreceivableAcr.getAccountsreceivablelogsArls()
                    .stream().map(this::convertToLog).toList());

        if (!CollectionUtils.isEmpty(accountsreceivableAcr.getAccountsreceivableitemAris()))
            items = new ArrayList<>(accountsreceivableAcr.getAccountsreceivableitemAris()
                    .stream().map(this::convertToReceiveItem).toList());

        if (!CollectionUtils.isEmpty(accountsreceivableAcr.getAccountsreceivableinvoiceitemAris()))
            invoices = new ArrayList<>(accountsreceivableAcr.getAccountsreceivableinvoiceitemAris()
                    .stream().map(this::convertToReceiveInvoice).toList());

        DefaultRecord.Money money = new DefaultRecord.Money(
                accountsreceivableAcr.getAcrCurrency(),
                BigDecimal.valueOf(accountsreceivableAcr.getAcrAmount())
        );

        return new DefaultRecord.AccountsReceivable(
                accountsreceivableAcr.getId(),
                financialService.convertToFinancialAccountSimple(accountsreceivableAcr.getAcrFrom()),
                financialService.convertToFinancialAccountSimple(accountsreceivableAcr.getAcrTo()),
                Arrays.stream(Constants.FINANCIAL_TO_TYPE.values())
                        .filter(e -> e.code.equals(accountsreceivableAcr.getAcrType()))
                        .findFirst().orElse(Constants.FINANCIAL_TO_TYPE.SUPPLIER),
                null,
                Arrays.stream(Constants.RECEIVE_STATUS.values())
                        .filter(e -> e.code.equals(accountsreceivableAcr.getAcrStatus()))
                        .findFirst().orElse(Constants.RECEIVE_STATUS.NOT_RECEIVED),
                accountsreceivableAcr.getAcrCreate(),
                accountsreceivableAcr.getAcrDuedate(),
                money,
                logs,
                items,
                invoices,
                null
        );
    }

    private DefaultRecord.AccountsReceivableInvoice convertToReceiveInvoice(AccountsreceivableinvoiceitemAri accountsreceivableinvoiceitemAri) {
        return new DefaultRecord.AccountsReceivableInvoice(
                convertToInvoice(accountsreceivableinvoiceitemAri.getAriInvoice()),
                accountsreceivableinvoiceitemAri.getId().getAriDate()
        );
    }

    private DefaultRecord.Invoice convertToInvoice(AccountsreceivableinvoiceAri accountsreceivableinvoiceAri) {
        List<DefaultRecord.InvoiceReceive> invoiceReceives = null;

        if (!CollectionUtils.isEmpty(accountsreceivableinvoiceAri.getAccountsreceivableinvoicereceiveArrs()))
            invoiceReceives = new ArrayList<>(accountsreceivableinvoiceAri.getAccountsreceivableinvoicereceiveArrs()
                    .stream().map(this::convertToInvoiceReceive).toList());

        return new DefaultRecord.Invoice(
                accountsreceivableinvoiceAri.getId(),
                accountsreceivableinvoiceAri.getAriReference(),
                Arrays.stream(Constants.PAYMENT_STATUS.values())
                        .filter(e -> e.code.equals(accountsreceivableinvoiceAri.getAriStatus()))
                        .findFirst().orElse(Constants.PAYMENT_STATUS.UNPAID),
                accountsreceivableinvoiceAri.getAriCreate(),
                accountsreceivableinvoiceAri.getAriDuedate(),
                accountsreceivableinvoiceAri.getAriSentdate(),
                new DefaultRecord.Money(
                        accountsreceivableinvoiceAri.getAriCurrency(),
                        BigDecimal.valueOf(accountsreceivableinvoiceAri.getAriTotal())
                ),
                BigDecimal.valueOf(accountsreceivableinvoiceAri.getAriDiscount()),
                BigDecimal.valueOf(accountsreceivableinvoiceAri.getAriVat()),
                accountsreceivableinvoiceAri.getAriNotes(),
                invoiceReceives
        );
    }

    private DefaultRecord.InvoiceReceive convertToInvoiceReceive(AccountsreceivableinvoicereceiveArr accountsreceivableinvoicereceiveArr) {
        List<DefaultRecord.Attach> attaches = null;
        if (!CollectionUtils.isEmpty(accountsreceivableinvoicereceiveArr.getAccountsreceivableinvoicereceiveattachAras()))
            attaches = new ArrayList<>(accountsreceivableinvoicereceiveArr.getAccountsreceivableinvoicereceiveattachAras()
                    .stream().map(this::convertToAttach).toList());

        return new DefaultRecord.InvoiceReceive(
                accountsreceivableinvoicereceiveArr.getId().getArrSequence(),
                accountsreceivableinvoicereceiveArr.getArrDate(),
                Arrays.stream(Constants.PAYMENT_TYPE.values())
                        .filter(e -> e.code.equals(accountsreceivableinvoicereceiveArr.getArrType()))
                        .findFirst().orElse(Constants.PAYMENT_TYPE.INVOICED),
                new DefaultRecord.Money(
                        accountsreceivableinvoicereceiveArr.getArrCurrency(),
                        BigDecimal.valueOf(accountsreceivableinvoicereceiveArr.getArrAmount())
                ),
                accountsreceivableinvoicereceiveArr.getArrNotes(),
                attaches
        );
    }

    private DefaultRecord.Attach convertToAttach(AccountsreceivableinvoicereceiveattachAra accountsreceivableinvoicereceiveattachAra) {
        return new DefaultRecord.Attach(
                accountsreceivableinvoicereceiveattachAra.getId().getAraSequence(),
                accountsreceivableinvoicereceiveattachAra.getAraDate(),
                accountsreceivableinvoicereceiveattachAra.getAraAttachpath()
        );
    }

    private DefaultRecord.AccountsItem convertToReceiveItem(AccountsreceivableitemAri accountsreceivableitemAri) {
        return new DefaultRecord.AccountsItem(null,
                accountsreceivableitemAri.getId().getAriSequence(),
                Arrays.stream(Constants.PRODUCT_TYPE.values())
                        .filter(e -> e.code.equals(accountsreceivableitemAri.getAriProdtype()))
                        .findFirst().orElse(Constants.PRODUCT_TYPE.EVENT),
                accountsreceivableitemAri.getAriDescription(),
                new DefaultRecord.BookingReference(
                        accountsreceivableitemAri.getAriBooking(),
                        accountsreceivableitemAri.getAriProductid(),
                        accountsreceivableitemAri.getAriProdsequence()
                ),
                new DefaultRecord.Money(
                        accountsreceivableitemAri.getAriCurrency(),
                        BigDecimal.valueOf(accountsreceivableitemAri.getAriAmount())
                )
        );
    }

    private DefaultRecord.Log convertToLog(AccountsreceivablelogsArl accountsreceivablelogsArl) {
        return new DefaultRecord.Log(
                accountsreceivablelogsArl.getId().getArlDate(),
                Arrays.stream(Constants.LOG_TYPE.values())
                        .filter(e -> e.code.equals(accountsreceivablelogsArl.getArlType()))
                        .findFirst().orElse(Constants.LOG_TYPE.INFO),
                accountsreceivablelogsArl.getArlDescription()
        );
    }

    public DefaultRecord.AccountsReceivable update(UUID uuid, DefaultRecord.AccountsReceivable accountsReceivable) {
        Optional<AccountsreceivableAcr> optionalAcr = accountsreceivableAcrRepository.findById(uuid);
        if (optionalAcr.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts receivable not found");

        AccountsreceivableAcr accountsreceivableAcr = convertToAccountsreceivableAcr(accountsReceivable);

        if (!CollectionUtils.isEmpty(accountsReceivable.items())) {
            AccountsreceivableAcr finalAccountsreceivableAcr = accountsreceivableAcr;

            accountsreceivableAcr.getAccountsreceivableitemAris()
                    .forEach(accountsreceivableitemAri -> accountsreceivableitemAri.getId().setAriAccountsreceivable(finalAccountsreceivableAcr.getId()));
        }

        accountsreceivableAcr = accountsreceivableAcrRepository.save(accountsreceivableAcr);

        //Create a start log to the new log option CREATE
        createAccountsreceivablelogsArl(accountsreceivableAcr.getId(), Constants.LOG_TYPE.INFO, "Update accounts receivable");

        return convertToAccountsReceivable(accountsreceivableAcr);
    }

    private AccountsreceivablelogsArl createAccountsreceivablelogsArl(UUID uuid, Constants.LOG_TYPE type, String description) {
        AccountsreceivablelogsArl accountsreceivablelogsArl = new AccountsreceivablelogsArl();
        accountsreceivablelogsArl.setId(new AccountsreceivablelogsArlId(uuid, LocalDateTime.now()));
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        accountsreceivablelogsArl.setArlType(type.code);
        accountsreceivablelogsArl.setArlDescription(description);

        return accountsreceivablelogsArlRepository.save(accountsreceivablelogsArl);
    }

    private AccountsreceivableAcr convertToAccountsreceivableAcr(DefaultRecord.AccountsReceivable accountsReceivable) {
        AccountsreceivableAcr accountsreceivableAcr = new AccountsreceivableAcr();
        accountsreceivableAcr.setId(accountsReceivable.uuid());
        accountsreceivableAcr.setAcrFrom(new FinancialaccountFia(accountsReceivable.from().uuid()));
        accountsreceivableAcr.setAcrTo(new FinancialaccountFia(accountsReceivable.to().uuid()));
        accountsreceivableAcr.setAcrType(accountsReceivable.type().code);
        accountsreceivableAcr.setAcrCommissionType(accountsReceivable.commissionType() != null ? accountsReceivable.commissionType().label : null);
        accountsreceivableAcr.setAcrStatus(accountsReceivable.status().code);
        accountsreceivableAcr.setAcrCreate(accountsReceivable.create());
        accountsreceivableAcr.setAcrDuedate(accountsReceivable.due() == null ? LocalDate.now() : accountsReceivable.due());
        accountsreceivableAcr.setAcrCurrency(accountsReceivable.total().currency());
        accountsreceivableAcr.setAcrAmount(accountsReceivable.total().value().doubleValue());
        accountsreceivableAcr.setAcrNotes(accountsReceivable.notes());

        if (!CollectionUtils.isEmpty(accountsReceivable.items())) {
            accountsreceivableAcr.setAccountsreceivableitemAris(new HashSet<>(
                    accountsReceivable.items().stream().map(this::convertToAccountsreceivableitemAri).toList()
            ));

            accountsreceivableAcr.getAccountsreceivableitemAris()
                    .forEach(accountsreceivableitemAri -> accountsreceivableitemAri.getId().setAriAccountsreceivable(accountsReceivable.uuid()));
        }

        return accountsreceivableAcr;
    }

    private AccountsreceivableitemAri convertToAccountsreceivableitemAri(DefaultRecord.AccountsItem accountsItem) {
        AccountsreceivableitemAri accountsreceivableitemAri = new AccountsreceivableitemAri();
        accountsreceivableitemAri.getId().setAriSequence(accountsItem.sequence());
        accountsreceivableitemAri.setAriProdtype(accountsItem.type() != null ? accountsItem.type().code : null);
        accountsreceivableitemAri.setAriDescription(accountsItem.description());
        accountsreceivableitemAri.setAriBooking(accountsItem.bookingReference().number());
        accountsreceivableitemAri.setAriProductid(accountsItem.bookingReference().productId());
        accountsreceivableitemAri.setAriProdsequence(accountsItem.bookingReference().sequence());
        accountsreceivableitemAri.setAriCurrency(accountsItem.total().currency());
        accountsreceivableitemAri.setAriAmount(accountsItem.total().value().doubleValue());

        return accountsreceivableitemAri;
    }

    public DefaultRecord.Invoice createInvoice(UUID uuid, DefaultRecord.Invoice invoice) {
        Optional<AccountsreceivableAcr> optionalAcr = accountsreceivableAcrRepository.findById(uuid);
        if (optionalAcr.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts receivable not found");

        AccountsreceivableinvoiceAri accountsreceivableinvoiceAri = createAccountsreceivableinvoiceAri(invoice);
        accountsreceivableinvoiceAri.setId(UUID.randomUUID());
        accountsreceivableinvoiceAri.setAriCreate(LocalDateTime.now());

        //Add the invoice relationship
        accountsreceivableinvoiceAri.setAccountsreceivableinvoiceitemAris(new HashSet<>());
        accountsreceivableinvoiceAri.getAccountsreceivableinvoiceitemAris().add(
                new AccountsreceivableinvoiceitemAri(new AccountsreceivableinvoiceitemAriId(
                        accountsreceivableinvoiceAri.getId(), uuid, LocalDate.now()
                )));

        accountsreceivableinvoiceAri = accountsreceivableinvoiceAriRepository.save(accountsreceivableinvoiceAri);

        //Create a start log to the new log option CREATE
        createAccountsreceivablelogsArl(uuid, Constants.LOG_TYPE.INFO, "Create the invoice : " + accountsreceivableinvoiceAri.getId());

        return convertToInvoice(accountsreceivableinvoiceAri);
    }

    private AccountsreceivableinvoiceAri createAccountsreceivableinvoiceAri(DefaultRecord.Invoice invoice) {
        AccountsreceivableinvoiceAri accountsreceivableinvoiceAri = new AccountsreceivableinvoiceAri();
        accountsreceivableinvoiceAri.setId(invoice.uuid());
        accountsreceivableinvoiceAri.setAriReference(invoice.reference());
        accountsreceivableinvoiceAri.setAriStatus(invoice.status().code);
        accountsreceivableinvoiceAri.setAriCreate(invoice.create() != null ? invoice.create() : null);
        accountsreceivableinvoiceAri.setAriDuedate(invoice.due() == null ? LocalDate.now() : invoice.due());
        accountsreceivableinvoiceAri.setAriSentdate(invoice.sentDate() == null ? LocalDateTime.now() : invoice.sentDate());
        accountsreceivableinvoiceAri.setAriCurrency(invoice.total().currency());
        accountsreceivableinvoiceAri.setAriTotal(invoice.total().value().doubleValue());
        accountsreceivableinvoiceAri.setAriDiscount(invoice.discount() != null ? invoice.discount().doubleValue() : 0.0);
        accountsreceivableinvoiceAri.setAriVat(invoice.vat() != null ? invoice.vat().doubleValue() : 0.0);
        accountsreceivableinvoiceAri.setAriNotes(invoice.notes());

        return accountsreceivableinvoiceAri;
    }

    public DefaultRecord.Invoice updateInvoice(UUID uuid, UUID invoice_uuid, DefaultRecord.Invoice invoice) throws Exception {
        Optional<AccountsreceivableAcr> optionalAcr = accountsreceivableAcrRepository.findById(uuid);
        if (optionalAcr.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts receivable not found");

        Optional<AccountsreceivableinvoiceAri> accountsreceivableinvoiceAriSearch = accountsreceivableinvoiceAriRepository.findById(invoice_uuid);
        if (accountsreceivableinvoiceAriSearch.isEmpty())
            throw new Exception("Invoice not found");

        AccountsreceivableinvoiceAri accountsreceivableinvoiceAri = accountsreceivableinvoiceAriRepository.save(createAccountsreceivableinvoiceAri(invoice));

        //Create a start log to the new log option CREATE
        createAccountsreceivablelogsArl(uuid, Constants.LOG_TYPE.INFO, "Update the invoice : " + accountsreceivableinvoiceAri.getId());

        return convertToInvoice(accountsreceivableinvoiceAri);
    }

    public void deleteInvoice(UUID uuid, UUID invoice_uuid) throws Exception {
        Optional<AccountsreceivableAcr> optionalAcr = accountsreceivableAcrRepository.findById(uuid);
        if (optionalAcr.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts receivable not found");

        Optional<AccountsreceivableinvoiceAri> accountsreceivableinvoiceAriSearch = accountsreceivableinvoiceAriRepository.findById(invoice_uuid);
        if (accountsreceivableinvoiceAriSearch.isEmpty())
            throw new Exception("Invoice not found");

        //search all accountsreceivableattachAra
        List<AccountsreceivableinvoicereceiveattachAra> accountsreceivableattachAraList = accountsreceivableinvoicereceiveattachAraRepository.findAllAttachByInvoiceId(invoice_uuid);
        if (!CollectionUtils.isEmpty(accountsreceivableattachAraList)) {
            accountsreceivableattachAraList.forEach(accountsreceivableattachAra -> {
                try {
                    //delete file on aws
                    libraryCommons.deleteFileToS3Bucket(accountsreceivableattachAra.getAraAttachpath());
                } catch (Exception e) {
                    Logger.getLogger(this.getClass().getName()).log(Level.WARNING, "Error on delete file to AWS: " + e.getMessage());
                }
            });
        }

        //detele all accountsreceivableattachAra
        accountsreceivableinvoicereceiveattachAraRepository.deleteAllAttachsByInvoiceId(invoice_uuid);

        //delete all AccountsreceivableinvrecvArr
        accountsreceivableinvoicereceiveArrRepository.deleteAllArrByInvoiceId(invoice_uuid);

        //delete all accountsreceivableinvitemAri
        accountsreceivableinvoiceitemAriRepository.deleteAllAriByInvoiceId(invoice_uuid);

        //Create a start log to the new log option DELETE
        createAccountsreceivablelogsArl(uuid, Constants.LOG_TYPE.INFO, "Delete the invoice : " + accountsreceivableinvoiceAriSearch.get().getId());
    }

    public void deleteAccountsReceivable(Integer bookingid, Integer productid, Constants.PRODUCT_TYPE productType) {
        List<AccountsreceivableitemAri> accountsreceivableitemAris;

        if (productid == null || productType == null) {
            accountsreceivableitemAris = accountsreceivableitemAriRepository.searchByBookingId(bookingid);
            iterateAndDeleteAccountsReceivable(accountsreceivableitemAris);
        } else {
            accountsreceivableitemAris = accountsreceivableitemAriRepository.searchByBookingIdSequenceType(bookingid, productid, productType.code);
            iterateAndDeleteAccountsReceivable(accountsreceivableitemAris);
        }
    }

    private void iterateAndDeleteAccountsReceivable(List<AccountsreceivableitemAri> accountsreceivableitemAris) {
        if (accountsreceivableitemAris != null && !accountsreceivableitemAris.isEmpty()) {
            accountsreceivableitemAris.forEach(accountsreceivableitemAri -> {
                try {
                    deleteIfAccountsReceivableIfIsUnpaid(accountsreceivableitemAri.getAriAccountsreceivable().getId());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }

    public void deleteIfAccountsReceivableIfIsUnpaid(UUID uuid) {
        Optional<AccountsreceivableAcr> accountsreceivableAcr = accountsreceivableAcrRepository.findById(uuid);
        if (accountsreceivableAcr.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts Receivable not found");

        if (accountsreceivableAcr.get().getAcrStatus().equals(Constants.RECEIVE_STATUS.NOT_RECEIVED.code)) {
            accountsreceivableAcrRepository.delete(accountsreceivableAcr.get());
        }
    }

    public DefaultRecord.InvoiceReceive registerInvoiceReceive(UUID uuid,
                                                               UUID invoice_uuid,
                                                               DefaultRecord.InvoiceReceive invoiceReceive) {
        Optional<AccountsreceivableAcr> accountsreceivableAcr = accountsreceivableAcrRepository.findById(uuid);
        if (accountsreceivableAcr.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts Receivable not found");

        Optional<AccountsreceivableinvoiceAri> accountsreceivableinvAri = accountsreceivableinvoiceAriRepository.findById(invoice_uuid);
        if (accountsreceivableinvAri.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Invoice not found");

        AccountsreceivableinvoicereceiveArr accountsreceivableinvoicereceiveArr = accountsreceivableinvoicereceiveArrRepository.save(
                converToAccountsreceivableinvoicereceiveArr(invoice_uuid, invoiceReceive)
        );

        return convertToInvoiceReceive(accountsreceivableinvoicereceiveArr);
    }

    private AccountsreceivableinvoicereceiveArr converToAccountsreceivableinvoicereceiveArr(UUID invoice_uuid, DefaultRecord.InvoiceReceive invoiceReceive) {
        int nextSequence = accountsreceivableinvoicereceiveArrRepository.getNextSequence(invoice_uuid).intValue();

        AccountsreceivableinvoicereceiveArr accountsreceivableinvoicereceiveArr = new AccountsreceivableinvoicereceiveArr(
                new AccountsreceivableinvoicereceiveArrId(invoice_uuid, nextSequence)
        );
        accountsreceivableinvoicereceiveArr.setArrDate(invoiceReceive.date());
        accountsreceivableinvoicereceiveArr.setArrType(invoiceReceive.type().code);
        accountsreceivableinvoicereceiveArr.setArrCurrency(invoiceReceive.total().currency());
        accountsreceivableinvoicereceiveArr.setArrAmount(invoiceReceive.total().value().doubleValue());
        accountsreceivableinvoicereceiveArr.setArrNotes(invoiceReceive.description());

        return accountsreceivableinvoicereceiveArr;
    }

    public DefaultRecord.InvoiceReceive updateInvoiceReceive(UUID uuid,
                                                             UUID invoice_uuid,
                                                             DefaultRecord.InvoiceReceive invoiceReceive) {
        Optional<AccountsreceivableAcr> accountsreceivableAcr = accountsreceivableAcrRepository.findById(uuid);
        if (accountsreceivableAcr.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts Receivable not found");

        Optional<AccountsreceivableinvoiceAri> accountsreceivableinvAri = accountsreceivableinvoiceAriRepository.findById(invoice_uuid);
        if (accountsreceivableinvAri.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Invoice not found");

        AccountsreceivableinvoicereceiveArr accountsreceivableinvoicereceiveArr = new AccountsreceivableinvoicereceiveArr(
                new AccountsreceivableinvoicereceiveArrId(invoice_uuid, invoiceReceive.sequence())
        );
        accountsreceivableinvoicereceiveArr.setArrDate(invoiceReceive.date());
        accountsreceivableinvoicereceiveArr.setArrType(invoiceReceive.type().code);
        accountsreceivableinvoicereceiveArr.setArrCurrency(invoiceReceive.total().currency());
        accountsreceivableinvoicereceiveArr.setArrAmount(invoiceReceive.total().value().doubleValue());
        accountsreceivableinvoicereceiveArr.setArrNotes(invoiceReceive.description());

        accountsreceivableinvoicereceiveArrRepository.save(accountsreceivableinvoicereceiveArr);

        //We need to check if the payment total its equals or more them total of products, if yes we will update the accountsreceivableAcr to RECEIVED
        checkOrUpdateAccountsReceivableStatus(accountsreceivableAcr.get(), accountsreceivableinvAri.get(), accountsreceivableinvoicereceiveArr, "UPDATE");

        return convertToInvoiceReceive(accountsreceivableinvoicereceiveArr);
    }

    private void checkOrUpdateAccountsReceivableStatus(AccountsreceivableAcr accountsreceivableAcr,
                                                       AccountsreceivableinvoiceAri accountsreceivableinvoiceAri,
                                                       AccountsreceivableinvoicereceiveArr accountsreceivableinvoicereceiveArr,
                                                       String Action) {
        //Sum all receive
        BigDecimal totalReceived = BigDecimal.ZERO;

        switch (Action) {
            case "NEW" -> {
                //total to all AccountsreceivableinvrecvArr paid
                if (!CollectionUtils.isEmpty(accountsreceivableinvoiceAri.getAccountsreceivableinvoicereceiveArrs()))
                    totalReceived = accountsreceivableinvoiceAri.getAccountsreceivableinvoicereceiveArrs().stream()
                            .map(receive -> BigDecimal.valueOf(receive.getArrAmount()))
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
            }
            case "UPDATE" ->
                //total to all AccountsreceivableinvrecvArr
                    totalReceived = accountsreceivableinvoiceAri.getAccountsreceivableinvoicereceiveArrs().stream()
                            .map(receive -> BigDecimal.valueOf(receive.getArrAmount()))
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
            case "DELETE" ->
                //total to all AccountsreceivableinvrecvArr without the arr to delete
                    totalReceived = accountsreceivableinvoiceAri.getAccountsreceivableinvoicereceiveArrs().stream()
                            .filter(receive -> !receive.getId().getArrSequence().equals(accountsreceivableinvoicereceiveArr.getId().getArrSequence()))
                            .map(receive -> BigDecimal.valueOf(receive.getArrAmount()))
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
        }

        //If the payment it's equal's or more then the total
        //Update Status for ACCOUNTSRECEIVABLEINVARI
        if (totalReceived.doubleValue() > accountsreceivableinvoiceAri.getAriTotal()) {
            //OVERDUE
            accountsreceivableinvoiceAriRepository.updateAccountsreceivableinvAriStatus(Constants.PAYMENT_STATUS.OVERDUE.code,
                    accountsreceivableinvoiceAri.getId());
        } else if (totalReceived.doubleValue() > 0.0 && totalReceived.doubleValue() < accountsreceivableinvoiceAri.getAriTotal()) {
            //PARTIAL_PAID
            accountsreceivableinvoiceAriRepository.updateAccountsreceivableinvAriStatus(Constants.PAYMENT_STATUS.PARTIAL_PAID.code,
                    accountsreceivableinvoiceAri.getId());
        } else if (totalReceived.doubleValue() == accountsreceivableinvoiceAri.getAriTotal()) {
            //PAID
            accountsreceivableinvoiceAriRepository.updateAccountsreceivableinvAriStatus(Constants.PAYMENT_STATUS.PAID.code,
                    accountsreceivableinvoiceAri.getId());
        } else {
            //UNPAID
            accountsreceivableinvoiceAriRepository.updateAccountsreceivableinvAriStatus(Constants.PAYMENT_STATUS.UNPAID.code,
                    accountsreceivableinvoiceAri.getId());
        }
        BigDecimal totalInvoice = BigDecimal.ZERO;

        if (accountsreceivableAcr.getAccountsreceivableinvoiceitemAris() != null) {
            totalInvoice = accountsreceivableAcr.getAccountsreceivableinvoiceitemAris().stream()
                    .map(AccountsreceivableinvoiceitemAri::getAriInvoice)
                    .filter(Objects::nonNull)
                    .flatMap(ari -> ari.getAccountsreceivableinvoicereceiveArrs().stream())
                    .map(receive -> BigDecimal.valueOf(receive.getArrAmount()))
                    .filter(amount -> amount.doubleValue() > 0.0)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }


        if (totalInvoice.doubleValue() > accountsreceivableAcr.getAcrAmount()) {
            //OVERDUE -- RECEIVED
            accountsreceivableAcrRepository.updateAccountsPayableAcpToStatus(Constants.RECEIVE_STATUS.RECEIVED.code,
                    accountsreceivableAcr.getId());
        } else if (totalInvoice.doubleValue() > 0.0 && totalInvoice.doubleValue() < accountsreceivableAcr.getAcrAmount()) {
            //PARTIAL_RECEIVED
            accountsreceivableAcrRepository.updateAccountsPayableAcpToStatus(Constants.RECEIVE_STATUS.PARTIAL_RECEIVED.code,
                    accountsreceivableAcr.getId());
        } else if (totalInvoice.doubleValue() == accountsreceivableAcr.getAcrAmount()) {
            //RECEIVED
            accountsreceivableAcrRepository.updateAccountsPayableAcpToStatus(Constants.RECEIVE_STATUS.RECEIVED.code,
                    accountsreceivableAcr.getId());
        } else {
            //NOT_RECEIVED
            accountsreceivableAcrRepository.updateAccountsPayableAcpToStatus(Constants.RECEIVE_STATUS.NOT_RECEIVED.code,
                    accountsreceivableAcr.getId());
        }
    }

    public void deleteInvoiceReceive(UUID uuid, UUID invoice_uuid, Integer sequence) {
        Optional<AccountsreceivableAcr> accountsreceivableAcr = accountsreceivableAcrRepository.findById(uuid);
        if (accountsreceivableAcr.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts Receivable not found");

        Optional<AccountsreceivableinvoiceAri> accountsreceivableinvoiceAri = accountsreceivableinvoiceAriRepository.findById(invoice_uuid);
        if (accountsreceivableinvoiceAri.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Invoice not found");

        AccountsreceivableinvoicereceiveArr accountsreceivableinvoicereceiveArr = accountsreceivableinvoicereceiveArrRepository.findByArrInvoiceAndArrSequence(invoice_uuid, sequence);
        if (accountsreceivableinvoicereceiveArr == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND,"Invoice receive not found");

        //search all accountsreceivableattachAra
        List<AccountsreceivableinvoicereceiveattachAra> accountsreceivableinvoicereceiveattachAras = accountsreceivableinvoicereceiveattachAraRepository.findAllAttachByInvoiceReceiveId(invoice_uuid, sequence);
        if (!CollectionUtils.isEmpty(accountsreceivableinvoicereceiveattachAras)) {
            accountsreceivableinvoicereceiveattachAras.forEach(accountsreceivableattachAra -> {
                try {
                    //delete file on aws
                    libraryCommons.deleteFileToS3Bucket(accountsreceivableattachAra.getAraAttachpath());
                } catch (Exception e) {
                    Logger.getLogger(this.getClass().getName()).log(Level.WARNING, "Erro on delete file to AWS: " + e.getMessage());
                }
            });
        }

        //detele all accountsreceivableattachAra
        accountsreceivableinvoicereceiveattachAraRepository.deleteAllAttachsByInvoiceReceiveId(invoice_uuid, sequence);

        //delete all AccountsreceivableinvrecvArr
        accountsreceivableinvoicereceiveArrRepository.delete(accountsreceivableinvoicereceiveArr);

        //We need to check if the payment total its equals or more them total of products, if yes we will update the accountsreceivableAcr to RECEIVED
        checkOrUpdateAccountsReceivableStatus(accountsreceivableAcr.get(), accountsreceivableinvoiceAri.get(), accountsreceivableinvoicereceiveArr, "DELETE");
    }

    public DefaultRecord.Attach registerInvoiceReceiveAttach(UUID uuid,
                                                             UUID invoice_uuid,
                                                             Integer sequence, MultipartFile multipartFile) {
        Optional<AccountsreceivableAcr> accountsreceivableAcr = accountsreceivableAcrRepository.findById(uuid);
        if (accountsreceivableAcr.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts Receivable not found");

        Optional<AccountsreceivableinvoiceAri> accountsreceivableinvoiceAri = accountsreceivableinvoiceAriRepository.findById(invoice_uuid);
        if (accountsreceivableinvoiceAri.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Invoice not found");

        AccountsreceivableinvoicereceiveArr accountsreceivableinvoicereceiveArr = accountsreceivableinvoicereceiveArrRepository.findByArrInvoiceAndArrSequence(invoice_uuid, sequence);
        if (accountsreceivableinvoicereceiveArr == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND,"Invoice receive not found");

        //Save the object inside the S2 - AWS first after that save the information
        String pathToUpload = "accounts-receivable/attach/" + invoice_uuid + "/" + sequence + "/";

        String fileCompletePath = libraryCommons.uploadFileToS3Bucket(pathToUpload, multipartFile);

        AccountsreceivableinvoicereceiveattachAra accountsreceivableattachAra = createAccountsreceivableinvoicereceiveattachAra(invoice_uuid
                , sequence, fileCompletePath);

        accountsreceivableinvoicereceiveattachAraRepository.save(accountsreceivableattachAra);

        return convertToAttach(accountsreceivableattachAra);
    }

    private AccountsreceivableinvoicereceiveattachAra createAccountsreceivableinvoicereceiveattachAra(UUID uuid, Integer receiveSequence, String fileCompletePath) {
        int nextSequence = accountsreceivableinvoicereceiveattachAraRepository.getNextSequence(receiveSequence, uuid).intValue();
        nextSequence++;

        AccountsreceivableinvoicereceiveattachAra accountsreceivableattachAra = new AccountsreceivableinvoicereceiveattachAra(
                new AccountsreceivableinvoicereceiveattachAraId(uuid, receiveSequence, nextSequence)
        );

        accountsreceivableattachAra.setAraDate(LocalDate.now());
        accountsreceivableattachAra.setAraAttachpath(fileCompletePath);

        return accountsreceivableattachAra;
    }

    public void deleteInvoiceReceiveAttach(UUID uuid,
                                           UUID invoice_uuid,
                                           Integer sequence,
                                           Integer attachSequence) throws Exception {

        Optional<AccountsreceivableAcr> accountsreceivableAcr = accountsreceivableAcrRepository.findById(uuid);
        if (accountsreceivableAcr.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Accounts Receivable not found");

        Optional<AccountsreceivableinvoiceAri> accountsreceivableinvoiceAri = accountsreceivableinvoiceAriRepository.findById(invoice_uuid);
        if (accountsreceivableinvoiceAri.isEmpty())
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Invoice not found");

        AccountsreceivableinvoicereceiveArr accountsreceivableinvoicereceiveArr = accountsreceivableinvoicereceiveArrRepository.findByArrInvoiceAndArrSequence(invoice_uuid, sequence);
        if (accountsreceivableinvoicereceiveArr == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND,"Invoice receive not found");

        AccountsreceivableinvoicereceiveattachAra accountsreceivableattachAra = accountsreceivableinvoicereceiveattachAraRepository.searchAra(invoice_uuid, sequence, attachSequence);
        if (accountsreceivableattachAra == null)
            throw new Exception("Invoice receive attach not found");

        //Remove file to AWS
        libraryCommons.deleteFileToS3Bucket(accountsreceivableattachAra.getAraAttachpath());

        //remove apa
        accountsreceivableinvoicereceiveattachAraRepository.delete(accountsreceivableattachAra);
    }
}
