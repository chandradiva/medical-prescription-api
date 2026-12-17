package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, UUID> {

    @Query("""
            SELECT al FROM ActivityLog al
            WHERE
                al.pharmacyId = :pharmacyId AND
                al.moduleId = :moduleId
            ORDER BY al.createdDate DESC
            """)
    List<ActivityLog> getListByModuleId(@Param("pharmacyId") UUID pharmacyId, @Param("moduleId") UUID moduleId);

}
