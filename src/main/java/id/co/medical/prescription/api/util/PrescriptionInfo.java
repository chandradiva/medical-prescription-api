package id.co.medical.prescription.api.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum PrescriptionInfo {

    FIRST_PRESCRIPTION("Resep Pertama"),
    FOLLOW_UP_PRESCRIPTION("Resep Lanjutan");

    private String value;

    @JsonValue
    private String getValue() {
        return value;
    }

    PrescriptionInfo(String value) {
        this.value = value;
    }

    @JsonCreator
    public static PrescriptionInfo fromString(String value) {
        for (PrescriptionInfo obj : PrescriptionInfo.values()) {
            if (obj.getValue().equals(value)) return obj;
        }

        return null;
    }
}
