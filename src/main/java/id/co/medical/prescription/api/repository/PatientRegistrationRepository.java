package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.PatientRegistration;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRegistrationRepository extends JpaRepository<PatientRegistration, UUID> {

    @Query("""
            SELECT pr FROM PatientRegistration pr
            WHERE
                pr.pharmacyId = :pharmacyId AND
                pr.status <> id.co.medical.prescription.api.util.Status.DELETED AND
                (
                    :keyword IS NULL OR
                    LOWER(pr.registrationNo) LIKE %:keyword% OR
                    LOWER(pr.remarks) LIKE %:keyword%
                ) AND
                (:doctorId IS NULL OR pr.doctorId = :doctorId) AND
                (:patientId IS NULL OR pr.patientId = :patientId)
            """)
    Page<PatientRegistration> getListPageable(
            @Param("pharmacyId") UUID pharmacyId,
            @Param("keyword") String keyword,
            @Param("doctorId") UUID doctorId,
            @Param("patientId") UUID patientId,
            Pageable pageable);

}
