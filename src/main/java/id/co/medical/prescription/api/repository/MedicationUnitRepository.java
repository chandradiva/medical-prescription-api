package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.MedicationUnit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MedicationUnitRepository extends JpaRepository<MedicationUnit, UUID> {

    @Query("""
            SELECT mu FROM MedicationUnit mu
            WHERE
                mu.pharmacyId = :pharmacyId AND
                mu.status <> id.co.medical.prescription.api.util.Status.DELETED AND
                (
                    :keyword IS NULL OR
                    LOWER(mu.code) LIKE %:keyword% OR
                    LOWER(mu.description) LIKE %:keyword%
                )
            """)
    Page<MedicationUnit> getListPageable(
            @Param("pharmacyId") UUID pharmacyId,
            @Param("keyword") String keyword,
            Pageable pageable);
    @Query("""
            SELECT mu FROM MedicationUnit mu
            WHERE
                mu.pharmacyId = :pharmacyId AND
                mu.status <> id.co.medical.prescription.api.util.Status.DELETED
            """)
    List<MedicationUnit> getListActive(@Param("pharmacyId") UUID pharmacyId);

}
