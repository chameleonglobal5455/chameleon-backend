package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class DispatchReport implements Serializable {
    private String productType;
    private String bookingID;
    private String productID;
    private String supplierReferenceID;
    private String productCode;
    private String productName;
    private Date createDate;
    private Date checkin;
    private Date checkout;
    private String productStatus;
    private String productComment;
    private String productVoucherNote;
    private SupplierHub provider;
    private Guest guest;
    private SupplierAgent clientBooking;
    private Short dispatch_SupplierCode;
    private Short dispatch_AgentId;
    private Short dispatch_AccountId;
    private boolean dispatch_Confirmation;
    private Date dispatch_ConfirmationDate;
    private String dispatch_InternalNotes;
    private Date dispatch_Lastupdate;
    private String dispatch_Contact;
    private String dispatch_Email;
    private SupplierAgent supplierAgent;
    private String filterByHours;
}
