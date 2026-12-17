package id.co.medical.prescription.api.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum PrescriptionStatus {

    NOT_YET_PROCESSED("Belum Diproses"),
    PARTIALLY_PROCESSED("Diproses Sebagian"),
    PROCESSING_COMPLETE("Selesai Diproses");

    private String value;

    @JsonValue
    public String getValue() {
        return value;
    }

    PrescriptionStatus(String value) {
        this.value = value;
    }

    @JsonCreator
    public static PrescriptionStatus fromString(String value) {
        for (PrescriptionStatus obj : PrescriptionStatus.values()) {
            if (obj.getValue().equals(value)) return obj;
        }

        return null;
    }
}
