package id.co.medical.prescription.api.model;

import id.co.medical.prescription.api.util.DosageInstruction;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(name = "patient_prescription", schema = "public")
@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientPrescription {

    @Id
    @Column(name = "id", unique = true)
    private UUID id;

    @Column(name = "registration_id")
    private UUID registrationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registration_id", insertable = false, updatable = false)
    private PatientRegistration registration;

    @Column(name = "medication_id")
    private UUID medicationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medication_id", insertable = false, updatable = false)
    private MedicationItem medication;

    @Column(name = "qty")
    private Integer qty;

    @Column(name = "total")
    private Integer total;

    @Column(name = "signa_per_day")
    private Integer signaPerDay;

    @Column(name = "dose_per_unit")
    private Integer dosePerUnit;

    @Enumerated(EnumType.STRING)
    @Column(name = "dosage_instruction")
    private DosageInstruction dosageInstruction;

    @Column(name = "signa")
    private String signa;

}
