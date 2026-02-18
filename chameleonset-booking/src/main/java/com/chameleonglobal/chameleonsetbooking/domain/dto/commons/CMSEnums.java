package com.chameleonglobal.chameleonsetbooking.domain.dto.commons;

public class CMSEnums {
    public enum InvoiceStatus {
        UNPAID("U"),
        PAID("P"),
        CANCELLED("C"),
        REFUND("R");

        private final String name;

        InvoiceStatus(String name) {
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

    public enum QuestionType {
        PASSENGERQUESTION("PASSENGERQUESTION"),
        DAILYTOURQUESTION("DAILYTOURQUESTION");
        private final String name;

        QuestionType(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return "QuestionType{" +
                    "name='" + name + '\'' +
                    '}';
        }
    }

    public enum DispProductType {
        GUIDE("G"),
        VEHICLE("V"),
        THIRDPARTY("T"),
        COMBO("C"),
        EXTRA("E");

        private final String value;

        DispProductType(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return value;
        }
    }

}
