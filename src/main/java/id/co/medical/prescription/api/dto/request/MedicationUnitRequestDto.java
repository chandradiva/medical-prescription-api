package id.co.medical.prescription.api.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class MedicationUnitRequestDto {

    private UUID id;
    private UUID pharmacyId;
    private String code;
    private String description;

}
