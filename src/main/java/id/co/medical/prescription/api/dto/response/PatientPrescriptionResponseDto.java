package id.co.medical.prescription.api.dto.response;

import id.co.medical.prescription.api.util.DosageInstruction;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class PatientPrescriptionResponseDto {

    private UUID id;
    private UUID registrationId;
    private UUID medicationId;
    private Integer qty;
    private Integer total;
    private Integer signaPerDay;
    private Integer dosePerUnit;
    private DosageInstruction dosageInstruction;
    private String signa;

}
