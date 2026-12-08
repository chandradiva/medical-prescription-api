package id.co.medical.prescription.api.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class LovResponseDto {

    private UUID id;
    private UUID pharmacyId;
    private String category;
    private String key;
    private String value;
    private String description;
    private int ordinal;

}
