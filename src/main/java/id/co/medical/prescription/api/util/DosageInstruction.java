package id.co.medical.prescription.api.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DosageInstruction {
    BEFORE_MEALS("Sebelum Makan"),
    AFTER_MEALS("Sesudah Makan");

    private String value;

    @JsonValue
    private String getValue() {
        return value;
    }

    DosageInstruction(String value) {
        this.value = value;
    }

    @JsonCreator
    public static DosageInstruction fromString(String value) {
        for (DosageInstruction obj : DosageInstruction.values()) {
            if (obj.getValue().equals(value)) return obj;
        }

        return null;
    }
}
