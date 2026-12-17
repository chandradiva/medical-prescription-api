package id.co.medical.prescription.api.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class DoctorRequestDto {

    private UUID id;
    private UUID pharmacyId;
    private String sipNo;
    private String code;
    private String name;
    private String address;
    private String email;
    private String phoneNo;
    private String whatsappNo;
    private String remarks;

}
