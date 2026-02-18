/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.*;
import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DailyTour")
public class DailyTour extends BasicService {
    private static final long serialVersionUID = 1L;

    @XmlAttribute(name = "DailyTourId")
    private Integer dailyTourId;
    @XmlElement(name = "PicturePath")
    private String picturePath;
    @XmlElement(name = "DepartureCity")
    private City departureCity;
    @XmlElement(name = "DestinationCity")
    private City destinationCity;
    @XmlElement(name = "ServiceDate")
    private XMLGregorianCalendar serviceDate;
    @XmlElement(name = "ServiceDateTo")
    private Date serviceDateTo;
    @XmlElement(name = "Category")
    private Category category;
    @XmlElement(name = "Duration")
    private String duration;
    @XmlElement(name = "Features")
    private ArrayList<Features> features;
    @XmlElement(name = "Segments")
    private ArrayList<Features> segments;
    @XmlElement(name = "ServiceLists")
    private ArrayList<ObjectSimpleCode> serviceLists;
    @XmlElement(name = "LanguageSetting")
    private Short languageSetting;
    @XmlElement(name = "Languages")
    private Languages languages;
    @XmlElement(name = "NeedFullPaxList")
    private String needFullPaxList;
    @XmlElement(name = "Description")
    private String description;
    @XmlElement(name = "Program")
    private String program;
    @XmlElement(name = "PriceIncludes")
    private String priceIncludes;
    @XmlElement(name = "PriceNonIncludes")
    private String priceNonIncludes;
    @XmlElement(name = "VoucherNote")
    private String voucherNote;
    @XmlElement(name = "NeedFullPaxInformation")
    private String needFullPaxInformation;
    @XmlElement(name = "Images")
    private Images images;
    @XmlElement(name = "MeetingPoints")
    private MeetingPoints meetingPoints;
    @XmlElement(name = "MeetingPointInformed")
    private String meetingPointInformed;
    @XmlElement(name = "Guests")
    private Guests guests;
    @XmlElement(name = "TotalADT")
    private Short totalADT;
    @XmlElement(name = "AgeCHD1")
    private Short ageCHD1;
    @XmlElement(name = "AgeCHD2")
    private Short ageCHD2;
    @XmlElement(name = "EnabledOn")
    private String enableOn;
    @XmlElement(name = "DisneyProduct")
    private boolean disneyProduct;
    @XmlElement(name = "PriceType")
    private Short priceType;
    @XmlElement(name = "RequiredNationality")
    private Boolean requiredNationality;
    @XmlElement(name = "RequiredBirthdate")
    private Boolean requiredBirthdate;
    @XmlElement(name = "RequiredPassport")
    private Boolean requiredPassport;
    @XmlElement(name = "Recommended")
    private String recommended;
    @XmlElement(name = "Combo")
    private Boolean combo;
    @XmlElement(name = "ComboDetail")
    private String comboDetail;
    @XmlElement(name = "DepositRules")
    private String depositRules;
    @XmlElement(name = "DepositValue")
    private BigDecimal depositValue;
    @XmlElement(name = "NonDefaultMeetingPoints")
    private String nonDefaultMeetingPoints;
    @XmlElement(name = "Extras")
    private Extras extras;
    @XmlElement(name = "Amenities")
    private Amenities amenities;
    @XmlElement(name = "AddressRequired")
    private String addressRequired;
    @XmlElement(name = "AddressText")
    private String addressText;
    @XmlElement(name = "MeetingPointsSearch")
    private boolean meetingPointsSearch;
    @XmlElement(name = "DurationType")
    private String durationType;
    @XmlElement(name = "RequiredCPF")
    private boolean requiredCPF;
    @XmlElement(name = "MaxBookingByCPF")
    private Short maxBookingByCPF;
    @XmlElement(name = "DayByDays")
    private DayByDays dayByDays;
    @XmlElement(name = "TermsAndConditions")
    private String termsAndConditions;
    @XmlElement(name = "FullDescription")
    private String fullDescription;
    @XmlElement(name = "Highlights")
    private String highlights;
    @XmlElement(name = "Keywords")
    private String keywords;
    @XmlElement(name = "MinPassenger")
    private Short minPassenger;
    @XmlElement(name = "MaxPassenger")
    private Short maxPassenger;
    @XmlElement(name = "DailyTourDepartures")
    private DailyTourDepartures dailyTourDepartures;
    @XmlElement(name = "DailyTourDestinations")
    private DailyTourDestinations dailyTourDestinations;
    @XmlElement(name = "PaymentByIP")
    private boolean paymentByIP;
    @XmlElement(name = "DailyTourVideos")
    private DailyTourVideos dailyTourVideos;
}
