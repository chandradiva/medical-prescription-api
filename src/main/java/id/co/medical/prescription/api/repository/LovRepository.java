package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.Lov;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LovRepository extends JpaRepository<Lov, UUID> {

    List<Lov> findByCategory(String category);
    Optional<Lov> findByCategoryAndKey(String category, String key);

}
