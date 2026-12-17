package id.co.medical.prescription.api.model;

import id.co.medical.prescription.api.util.ActionName;
import id.co.medical.prescription.api.util.ModuleName;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "activity_log", schema = "public")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ActivityLog {

    @Id
    @Column(name = "id", unique = true)
    private UUID id;

    @Column(name = "pharmacy_id")
    private UUID pharmacyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_name")
    private ActionName actionName;

    @Enumerated(EnumType.STRING)
    @Column(name = "module_name")
    private ModuleName moduleName;

    @Column(name = "module_id")
    private UUID moduleId;

    @Column(name = "module_no")
    private String moduleNo;

    @Column(name = "activity")
    private String activity;

    @Column(name = "activity_body")
    private String activityBody;

    @Column(name = "activity_by_id")
    private UUID activityById;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

}
