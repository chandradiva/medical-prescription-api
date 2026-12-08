package id.co.medical.prescription.api.repository;

import id.co.medical.prescription.api.model.Brand;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BrandRepository extends JpaRepository<Brand, UUID> {

    @Query("""
            SELECT br FROM Brand br
            WHERE
                br.pharmacyId = :pharmacyId AND
                br.status <> id.co.medical.prescription.api.util.Status.DELETED AND
                (
                    :keyword IS NULL OR 
                    LOWER(br.code) LIKE %:keyword% OR
                    LOWER(br.name) LIKE %:keyword%
                )
            """)
    Page<Brand> getListPageable(
            @Param("pharmacyId") UUID pharmacyId,
            @Param("keyword") String keyword,
            Pageable pageable);


    @Query("""
            SELECT br FROM Brand br
            WHERE
                br.pharmacyId = :pharmacyId AND
                br.status <> id.co.medical.prescription.api.util.Status.DELETED
            ORDER BY br.name ASC
            """)
    List<Brand> getListActiveBrand(@Param("pharmacyId") UUID pharmacyId);

}
