/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * @author Alexandre
 */
public class ConstantTypes {

    public enum BookingLogType {
        INITIAL("INITIAL"),
        INFO("INFO"),
        ERROR("ERROR"),
        WARNING("WARNING"),
        CONFIRM("CONFIRM"),
        REQUEST("REQUEST"),
        RESPONSE("RESPONSE");

        private final String name;

        BookingLogType(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return name;
        }
    }
}

