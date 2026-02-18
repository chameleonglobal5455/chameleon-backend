package com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;

import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

public class XMLGregorianCalendarAdapter extends XmlAdapter<String, XMLGregorianCalendar> {
    @Override
    public XMLGregorianCalendar unmarshal(String v) throws Exception {
        try {
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(v);
        } catch (Exception e) {
            System.err.println("Invalid date format: " + v);
            return null;
        }
    }

    @Override
    public String marshal(XMLGregorianCalendar v) throws Exception {
        return v != null ? v.toXMLFormat() : null;
    }
}
