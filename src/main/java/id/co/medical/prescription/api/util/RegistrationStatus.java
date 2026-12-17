package id.co.medical.prescription.api.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum RegistrationStatus {

    POSTED("Posted"),
    DRAFT("Draft"),
    CANCELLED("Cancelled");

    private String value;

    @JsonValue
    public String getValue() {
        return value;
    }

    RegistrationStatus(String value) {
        this.value = value;
    }

    @JsonCreator
    public static RegistrationStatus fromString(String value) {
        for (RegistrationStatus candidate : RegistrationStatus.values()) {
            if (candidate.getValue().equals(value)) return candidate;
        }

        return null;
    }

}
