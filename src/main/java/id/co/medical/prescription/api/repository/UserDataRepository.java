package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserDataRepository extends JpaRepository<UserData, UUID> {

    @Query("""
            SELECT u FROM UserData u
            WHERE (LOWER(u.username) = LOWER(:login) OR LOWER(u.email) = LOWER(:login))
              AND u.status <> id.co.medical.prescription.api.util.Status.DELETED
            """)
    Optional<UserData> findByUsernameOrEmail(@Param("login") String login);

}
