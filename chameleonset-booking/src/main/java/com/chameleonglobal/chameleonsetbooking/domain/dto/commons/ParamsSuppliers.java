/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.NONE)
public class ParamsSuppliers implements Serializable {
    @XmlElement(name = "ParamsAPTC")
    private ParamsAPTC paramsAPTC;
    @XmlElement(name = "ParamsGTA")
    private ParamsGTA paramsGTA;
    @XmlElement(name = "ParamsHOTELBEDS")
    private ParamsHOTELBEDS paramsHOTELBEDS;
    @XmlElement(name = "ParamsHOTELBEDSAPI")
    private ParamsHOTELBEDSAPI paramsHOTELBEDSAPI;
    @XmlElement(name = "ParamsKALUAH")
    private ParamsJUNIPER paramsKALUAH;
    @XmlElement(name = "ParamsBOOKOHOTEL")
    private ParamsJUNIPER paramsBOOKOHOTEL;
    @XmlElement(name = "ParamsDESTINATIONITALIA")
    private ParamsJUNIPER paramsDESTINATIONITALIA;
    @XmlElement(name = "ParamsIXPIRA")
    private ParamsJUNIPER paramsIXPIRA;
    @XmlElement(name = "ParamsGOWAII")
    private ParamsJUNIPER paramsGOWAII;
    @XmlElement(name = "ParamsW2M")
    private ParamsJUNIPER paramsW2M;
    @XmlElement(name = "ParamsLOTSOFHOTEL")
    private ParamsJUNIPER paramsLOTSOFHOTEL;
    @XmlElement(name = "ParamsNORTHAMERICANDESTINATION")
    private ParamsJUNIPEROTA paramsNORTHAMERICANDESTINATION;
    @XmlElement(name = "ParamsAEXECUTIVE")
    private ParamsJUNIPEROTA paramsAEXECUTIVE;
    @XmlElement(name = "ParamsTOURICO")
    private ParamsTOURICO paramsTOURICO;
    @XmlElement(name = "ParamsOMNIBEES")
    private ParamsOMNIBEES paramsOMNIBEES;
    @XmlElement(name = "ParamsBOKUN")
    private ParamsBOKUN paramsBOKUN;
    @XmlElement(name = "ParamsMIKI")
    private ParamsMIKI paramsMIKI;
    @XmlElement(name = "ParamsDARINA")
    private ParamsDARINA paramsDARINA;
    @XmlElement(name = "ParamsGRAYLINE")
    private ParamsGRAYLINE paramsGRAYLINE;
    @XmlElement(name = "ParamsJACTRAVEL")
    private ParamsJACTRAVEL paramsJACTRAVEL;
    @XmlElement(name = "ParamsRESTEL")
    private ParamsRESTEL paramsRESTEL;
    @XmlElement(name = "ParamsPAYU")
    private ParamsPayU paramsPAYU;
    @XmlElement(name = "ParamsATSPACIFIC")
    private ParamsATSPACIFIC paramsATSPACIFIC;
    @XmlElement(name = "ParamsQUALITY")
    private ParamsQUALITY paramsQUALITY;
    @XmlElement(name = "ParamsTORTRAVEL")
    private ParamsTORTRAVEL paramsTORTRAVEL;
    @XmlElement(name = "ParamsHOTELDO")
    private ParamsHOTELDO paramsHOTELDO;
    @XmlElement(name = "ParamsHOTELSPRO")
    private ParamsHOTELSPRO paramsHOTELSPRO;
    @XmlElement(name = "ParamsHOPPA")
    private ParamsHOPPA paramsHOPPA;
    @XmlElement(name = "ParamsCARNECT")
    private ParamsCARNECT paramsCARNECT;
    @XmlElement(name = "ParamsTEKTRAVELER")
    private ParamsTEKTRAVELER paramsTEKTRAVELER;
    @XmlElement(name = "ParamsFAREHARBOR")
    private ParamsFAREHARBOR paramsFAREHARBOR;
    @XmlElement(name = "ParamsSTRIPE")
    private ParamsSTRIPE paramsSTRIPE;
    @XmlElement(name = "ParamsPAGTUR")
    private ParamsPAGTUR paramsPAGTUR;
    @XmlElement(name = "ParamsGP")
    private ParamsGP paramsGP;
    @XmlElement(name = "ParamsYALAGO")
    private ParamsYALAGO paramsYALAGO;
    @XmlElement(name = "ParamsBRAINTREE")
    private ParamsBRAINTREE paramsBRAINTREE;
    @XmlElement(name = "ParamsBRASPAG")
    private ParamsBRASPAG paramsBRASPAG;
    @XmlElement(name = "ParamsMISTERROOM")
    private ParamsMISTERROOM paramsMISTERROOM;
    @XmlElement(name = "ParamsALLIEDTPRO")
    private ParamsALLIEDTPRO paramsALLIEDTPRO;
    @XmlElement(name = "ParamsGETAROOM")
    private ParamsGETAROOM paramsGETAROOM;
    @XmlElement(name = "ParamsAMERICANTOURS")
    private ParamsAMERICANTOURS paramsAMERICANTOURS;
    @XmlElement(name = "ParamsGOGLOBAL")
    private ParamsGOGLOBAL paramsGOGLOBAL;
    @XmlElement(name = "ParamsRESPAX")
    private ParamsRESPAX paramsRESPAX;
    @XmlElement(name = "ParamsVIATOR")
    private ParamsVIATOR paramsVIATOR;
    @XmlElement(name = "ParamsGETYOURGUIDE")
    private ParamsGETYOURGUIDE paramsGETYOURGUIDE;
    @XmlElement(name = "ParamsOLYMPIA")
    private ParamsOLYMPIA paramsOLYMPIA;
    @XmlElement(name = "ParamsNETSTORMING")
    private ParamsNETSTORMING paramsNETSTORMING;
    @XmlElement(name = "ParamsTRAVELEXCHANGE")
    private ParamsTRAVELEXCHANGE paramsTRAVELEXCHANGE;
    @XmlElement(name = "ParamsPAGARME")
    private ParamsPAGARME paramsPAGARME;
    @XmlElement(name = "ParamsINEEDTOURS")
    private ParamsINEEDTOURS paramsINEEDTOURS;
    @XmlElement(name = "ParamsDATAGEST")
    private ParamsDATAGEST paramsDATAGEST;
    @XmlElement(name = "ParamsNEXI")
    private ParamsNEXI paramsNEXI;
    @XmlElement(name = "ParamsMUNDIPAGG")
    private ParamsMUNDIPAGG paramsMUNDIPAGG;
    @XmlElement(name = "ParamsPAYPAL")
    private ParamsPAYPAL paramsPAYPAL;
    @XmlElement(name = "ParamsACTIONTRAVEL")
    private ParamsJUNIPER paramsACTIONTRAVEL;
    @XmlElement(name = "ParamsLCI")
    private ParamsJUNIPER paramsLCI;
    @XmlElement(name = "ParamsACTIONTRAVELTOURS")
    private ParamsJUNIPER paramsACTIONTRAVELTOURS;
    @XmlElement(name = "ParamsZOOP")
    private ParamsZOOP paramsZOOP;
    @XmlElement(name = "ParamsBLING")
    private ParamsBLING paramsBLING;
    @XmlElement(name = "ParamsCENTURYINCOMING")
    private ParamsCENTURYINCOMING ParamsCENTURYINCOMING;
    @XmlElement(name = "ParamsMUSEMENT")
    private ParamsMUSEMENT ParamsMUSEMENT;
    @XmlElement(name = "ParamsDWT")
    private ParamsDWT paramsDWT;
    @XmlElement(name = "ParamsTRAVELCURIOUS")
    private ParamsTRAVELCURIOUS paramsTRAVELCURIOUS;
    @XmlElement(name = "ParamsONECLICK")
    private ParamsONECLICK paramsONECLICK;
    @XmlElement(name = "ParamsCIVITATIS")
    private ParamsCIVITATIS paramsCIVITATIS;
    @XmlElement(name = "ParamsINNSTANT")
    private ParamsINNSTANT paramsINNSTANT;
    @XmlElement(name = "ParamsREZDY")
    private ParamsREZDY paramsREZDY;
    @XmlElement(name = "ParamsMYTRANSFER")
    private ParamsMYTRANSFER paramsMYTRANSFER;
}
