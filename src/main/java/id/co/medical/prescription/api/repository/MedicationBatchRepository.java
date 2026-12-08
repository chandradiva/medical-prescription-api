package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.MedicationBatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Repository
public interface MedicationBatchRepository extends JpaRepository<MedicationBatch, UUID> {

    List<MedicationBatch> findByMedicationId(UUID medicationId);

    @Transactional
    void deleteByMedicationId(UUID medicationId);

}
