package id.co.medical.prescription.api.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import id.co.medical.prescription.api.util.ActionName;
import id.co.medical.prescription.api.util.ModuleName;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class ActivityLogResponseDto {

    private UUID id;
    private UUID pharmacyId;
    private ActionName actionName;
    private ModuleName moduleName;
    private UUID moduleId;
    private String moduleNo;
    private String activity;
    private UUID activityById;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime createdDate;

}
