package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.MedicationItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MedicationItemRepository extends JpaRepository<MedicationItem, UUID> {

    @Query("""
            SELECT mi FROM MedicationItem mi
            WHERE
                mi.pharmacyId = :pharmacyId AND
                mi.status <> id.co.medical.prescription.api.util.Status.DELETED AND
                (
                    :keyword IS NULL OR
                    LOWER(mi.itemCode) LIKE %:keyword% OR
                    LOWER(mi.name) LIKE %:keyword%
                )
            """)
    Page<MedicationItem> getListPageable(
            @Param("pharmacyId") UUID pharmacyId,
            @Param("keyword") String keyword,
            Pageable pageable);

}
