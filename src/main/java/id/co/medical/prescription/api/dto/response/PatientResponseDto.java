package id.co.medical.prescription.api.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import id.co.medical.prescription.api.util.Gender;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class PatientResponseDto extends ParentResponseDto {

    private UUID id;
    private UUID pharmacyId;
    private String medicalRecordNo;
    private String nik;
    private String fullName;
    private Gender gender;
    private String pob;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    private LocalDate dob;

    private String phoneNo;
    private String address;
    private String remarks;

}
