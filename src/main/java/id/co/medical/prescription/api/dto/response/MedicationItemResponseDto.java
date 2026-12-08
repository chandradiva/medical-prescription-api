package id.co.medical.prescription.api.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class MedicationItemResponseDto extends ParentResponseDto {

    private UUID id;
    private UUID pharmacyId;
    private UUID brandId;
    private UUID unitId;
    private String itemCode;
    private String name;
    private UUID itemType;
    private UUID variant;
    private UUID category;
    private String warehouse;
    private Double purchasePrice;
    private Double sellPrice;
    private int minimumStock = 0;
    private String image;
    private List<MedicationBatchResponseDto> batches;

}
