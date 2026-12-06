package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.RoleData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RoleDataRepository extends JpaRepository<RoleData, UUID> {
}
