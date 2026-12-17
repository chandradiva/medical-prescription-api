package id.co.medical.prescription.api.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Gender {
    MALE("Laki-Laki"),
    FEMALE("Perempuan");

    private String value;

    @JsonValue
    public String getValue() {
        return value;
    }

    Gender(String value) {
        this.value = value;
    }

    @JsonCreator
    public static Gender fromString(String value) {
        for (Gender obj : Gender.values()) {
            if (obj.getValue().equals(value)) return obj;
        }

        return null;
    }

}
