package id.co.medical.prescription.api.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum RegistrationType {

    ONLINE("Online"),
    PRESENT("Hadir");

    private String value;

    @JsonValue
    public String getValue() {
        return value;
    }

    RegistrationType(String value) {
        this.value = value;
    }

    @JsonCreator
    public static RegistrationType fromString(String value) {
        for (RegistrationType obj : RegistrationType.values()) {
            if (obj.getValue().equals(value)) return obj;
        }

        return null;
    }

}
