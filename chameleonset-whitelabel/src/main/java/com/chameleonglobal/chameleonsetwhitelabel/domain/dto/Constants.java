package com.chameleonglobal.chameleonsetwhitelabel.domain.dto;

import java.io.Serializable;

public class Constants implements Serializable {

    public enum WLPARAMS {
        SEARCHBOX("SEARCHBOX"),
        THEME("THEME"),
        FAQS("FAQS"),
        HELPFUL("HELPFUL"),
        LINKS("LINKS");
        public final String code;

        WLPARAMS(String code) {
            this.code = code;
        }
    }

    public enum LANGUAGES_CODE {
        EN("en"),
        ES("es"),
        FR("fr"),
        IT("it"),
        PT("pt");

        public final String label;

        private LANGUAGES_CODE(String label) {
            this.label = label;
        }
    }

    public enum MEDIA_TYPE {
        THUMB("THU"),
        VIDEO("VID"),
        IMAGE("IMG");

        public final String label;

        private MEDIA_TYPE(String label) {
            this.label = label;
        }
    }
}
