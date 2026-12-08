package id.co.medical.prescription.api.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class MedicationUnitResponseDto extends ParentResponseDto {

    private UUID id;
    private UUID pharmacyId;
    private String code;
    private String description;

}
