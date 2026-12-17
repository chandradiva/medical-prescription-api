package id.co.medical.prescription.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(name = "doctor", schema = "public")
@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Doctor extends ParentModel {

    @Id
    @Column(name = "id", unique = true)
    private UUID id;

    @Column(name = "pharmacy_id")
    private UUID pharmacyId;

    @Column(name = "sip_no")
    private String sipNo;

    @Column(name = "code")
    private String code;

    @Column(name = "name")
    private String name;

    @Column(name = "address")
    private String address;

    @Column(name = "email")
    private String email;

    @Column(name = "phone_no")
    private String phoneNo;

    @Column(name = "whatsapp_no")
    private String whatsappNo;

    @Column(name = "remarks")
    private String remarks;

}
