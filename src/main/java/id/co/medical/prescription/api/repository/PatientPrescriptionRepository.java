package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.PatientPrescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Repository
public interface PatientPrescriptionRepository extends JpaRepository<PatientPrescription, UUID> {

    List<PatientPrescription> findByRegistrationId(UUID registrationId);

    @Transactional
    void deleteByRegistrationId(UUID registrationId);

}
