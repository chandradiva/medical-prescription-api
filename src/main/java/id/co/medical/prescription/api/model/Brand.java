package id.co.medical.prescription.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(name = "brand", schema = "public")
@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Brand extends ParentModel {

    @Id
    @Column(name = "id", unique = true)
    private UUID id;

    @Column(name = "pharmacy_id")
    private UUID pharmacyId;

    @Column(name = "code")
    private String code;

    @Column(name = "name")
    private String name;

}
