package id.co.medical.prescription.api.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class BrandResponseDto extends ParentResponseDto {

    private UUID id;
    private UUID pharmacyId;
    private String code;
    private String name;

}
