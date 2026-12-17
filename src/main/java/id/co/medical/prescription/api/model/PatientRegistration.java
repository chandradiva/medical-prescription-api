package id.co.medical.prescription.api.model;

import id.co.medical.prescription.api.util.PrescriptionInfo;
import id.co.medical.prescription.api.util.PrescriptionStatus;
import id.co.medical.prescription.api.util.RegistrationStatus;
import id.co.medical.prescription.api.util.RegistrationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "patient_registration", schema = "public")
@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientRegistration extends ParentModel {

    @Id
    @Column(name = "id", unique = true)
    private UUID id;

    @Column(name = "pharmacy_id")
    private UUID pharmacyId;

    @Column(name = "doctor_id")
    private UUID doctorId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", insertable = false, updatable = false)
    private Doctor doctor;

    @Column(name = "patient_id")
    private UUID patientId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", insertable = false, updatable = false)
    private Patient patient;

    @Column(name = "registration_no")
    private String registrationNo;

    @Column(name = "registration_date")
    private LocalDateTime registrationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "registration_type")
    private RegistrationType registrationType;

    @Enumerated(EnumType.STRING)
    @Column(name = "prescription_info")
    private PrescriptionInfo prescriptionInfo;

    @Column(name = "medication_total_qty")
    private Integer medicationTotalQty;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "registration_fee")
    private Double registrationFee;

    @Column(name = "payment_type")
    private UUID paymentType;

    @Column(name = "payment_amount")
    private Double paymentAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "registration_status")
    private RegistrationStatus registrationStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "prescription_status")
    private PrescriptionStatus prescriptionStatus;

    @Column(name = "patient_info")
    private String patientInfo;

}
