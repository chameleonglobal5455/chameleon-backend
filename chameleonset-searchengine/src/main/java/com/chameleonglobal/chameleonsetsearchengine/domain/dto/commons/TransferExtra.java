package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;
import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class TransferExtra implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement(name = "Extra")
    protected TransferExtraProduct transferExtraProduct;
    @XmlElement(name = "DefaultCurrency")
    protected String defaultCurrency;
    @XmlElement(name = "PricePerADT")
    protected BigDecimal pricePerADT;
    @XmlElement(name = "PricePerCHD")
    protected BigDecimal pricePerCHD;
    @XmlElement(name = "PricePerINF")
    protected BigDecimal pricePerINF;
    @XmlElement(name = "Enabled")
    @XmlSchemaType(name = "string")
    protected String enabled;
    @XmlAttribute(name = "TransferID")
    protected Integer transferID;
    @XmlAttribute(name = "DateFrom")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar dateFrom;
    @XmlAttribute(name = "DateTo")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar dateTo;
    @XmlAttribute(name = "Mandatory")
    protected Boolean mandatory;
    @XmlElement(name = "Price")
    protected Price price;
    @XmlElement(name = "MaxUnits")
    protected Integer maxUnits;
    @XmlElement(name = "MinUnits")
    protected Integer minUnits;
    @XmlElement(name = "SelectedQuantity")
    protected int selectedQuantity;
}
