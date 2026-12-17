package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {

    @Query("""
            SELECT pat FROM Patient pat
            WHERE
                pat.pharmacyId = :pharmacyId AND
                pat.status <> id.co.medical.prescription.api.util.Status.DELETED AND
                (
                    :keyword IS NULL OR
                    LOWER(pat.medical_record_no) LIKE %:keyword% OR
                    LOWER(pat.nik) LIKE %:keyword% OR
                    LOWER(pat.fullName) LIKE %:keyword%
                )
            """)
    Page<Patient> getListPageable(
            @Param("pharmacyId") UUID pharmacyId,
            @Param("keyword") String keyword,
            Pageable pageable);

    @Query("""
            SELECT pat FROM Patient pat
            WHERE
                pat.pharmacyId = :pharmacyId AND
                pat.status <> id.co.medical.prescription.api.util.Status.DELETED
            ORDER BY pat.fullName ASC
            """)
    List<Patient> getListActive(@Param("pharmacyId") UUID pharmacyId);

}
