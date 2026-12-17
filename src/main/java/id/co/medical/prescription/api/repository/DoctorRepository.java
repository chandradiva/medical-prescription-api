package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, UUID> {

    @Query("""
            SELECT doc FROM Doctor doc
            WHERE
                doc.pharmacyId = :pharmacyId AND
                doc.status <> id.co.medical.prescription.api.util.Status.DELETED AND
                (
                    :keyword IS NULL OR
                    LOWER(doc.code) LIKE %:keyword% OR
                    LOWER(doc.name) LIKE %:keyword% OR
                    LOWER(doc.sipNo) LIKE %:keyword%
                )
            """)
    Page<Doctor> getListPageable(
            @Param("pharmacyId") UUID pharmacyId,
            @Param("keyword") String keyword,
            Pageable pageable);

    @Query("""
            SELECT doc FROM Doctor doc
            WHERE
                doc.pharmacyId = :pharmacyId AND
                doc.status <> id.co.medical.prescription.api.util.Status.DELETED
            ORDER BY doc.name ASC
            """)
    List<Doctor> getListActive(@Param("pharmacyId") UUID pharmacyId);

}
