package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class TextsGlobalConnect {
    @XmlElement(name = "Main_Title")
    private LanguageList main_Title;
    @XmlElement(name = "Main_1")
    private LanguageList main_1;
    @XmlElement(name = "Main_2")
    private LanguageList main_2;
    @XmlElement(name = "Detail_Header_1")
    private LanguageList detail_Header_1;
    @XmlElement(name = "Detail_Header_2")
    private LanguageList detail_Header_2;
    @XmlElement(name = "Detail_Box_1")
    private LanguageList detail_Box_1;
    @XmlElement(name = "Detail_Box_2")
    private LanguageList detail_Box_2;
    @XmlElement(name = "Detail_Footer")
    private LanguageList detail_Footer;
    @XmlElement(name = "Product_Title")
    private LanguageList product_Title;
    @XmlElement(name = "Product_Description")
    private LanguageList product_Description;
    @XmlElement(name = "Destination_title")
    private LanguageList destination_title;
    @XmlElement(name = "Destination_Description")
    private LanguageList destination_Description;
    @XmlElement(name = "Contact_Title")
    private LanguageList contact_Title;
    @XmlElement(name = "Contact_Description")
    private LanguageList contact_Description;
    @XmlElement(name = "About_1")
    private LanguageList about_1;
    @XmlElement(name = "About_2")
    private LanguageList about_2;
    @XmlElement(name = "About_3")
    private LanguageList about_3;
    @XmlElement(name = "About_4")
    private LanguageList about_4;
    @XmlElement(name = "ImgGlobalConnect")
    private ImgGlobalConnect imgGlobalConnect;
}
