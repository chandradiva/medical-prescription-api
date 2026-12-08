package id.co.medical.prescription.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(name = "medication_item", schema = "public")
@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicationItem extends ParentModel {

    @Id
    @Column(name = "id", unique = true)
    private UUID id;

    @Column(name = "pharmacy_id")
    private UUID pharmacyId;

    @Column(name = "brand_id")
    private UUID brandId;

    @ManyToOne
    @JoinColumn(name = "brand_id", insertable = false, updatable = false)
    private Brand brand;

    @Column(name = "unit_id")
    private UUID unitId;

    @ManyToOne
    @JoinColumn(name = "unit_id", insertable = false, updatable = false)
    private MedicationUnit unit;

    @Column(name = "item_code")
    private String itemCode;

    @Column(name = "name")
    private String name;

    @Column(name = "item_type")
    private UUID itemType;

    @Column(name = "variant")
    private UUID variant;

    @Column(name = "category")
    private UUID category;

    @Column(name = "warehouse")
    private String warehouse;

    @Column(name = "purchase_price")
    private Double purchasePrice;

    @Column(name = "sell_price")
    private Double sellPrice;

    @Column(name = "minimum_stock")
    private int minimumStock;

    @Column(name = "image")
    private String image;

}
