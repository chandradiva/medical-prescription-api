package id.co.medical.prescription.api.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import id.co.medical.prescription.api.util.PrescriptionInfo;
import id.co.medical.prescription.api.util.PrescriptionStatus;
import id.co.medical.prescription.api.util.RegistrationStatus;
import id.co.medical.prescription.api.util.RegistrationType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class PatientRegistrationResponseDto extends ParentResponseDto {

    private UUID id;
    private UUID pharmacyId;
    private UUID doctorId;
    private UUID patientId;
    private String registrationNo;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime registrationDate;

    private RegistrationType registrationType;
    private PrescriptionInfo prescriptionInfo;
    private Integer medicationTotalQty;
    private String remarks;
    private Double registrationFee;
    private UUID paymentType;
    private Double paymentAmount;
    private RegistrationStatus registrationStatus;
    private PrescriptionStatus prescriptionStatus;
    private String patientInfo;
    private List<PatientPrescriptionResponseDto> prescriptions;

}
