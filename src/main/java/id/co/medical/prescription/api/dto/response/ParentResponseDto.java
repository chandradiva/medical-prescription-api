package id.co.medical.prescription.api.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import id.co.medical.prescription.api.util.Status;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class ParentResponseDto {

    private Status status;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime createdDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime updatedDate;

    private UUID createdById;
    private UUID updatedById;

}
