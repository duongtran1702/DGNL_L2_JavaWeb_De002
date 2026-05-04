package atmin.repository;

import atmin.model.Device;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Long> {
    
    @Query(value = "SELECT d FROM Device d LEFT JOIN FETCH d.brand b WHERE " +
            "(:name IS NULL OR :name = '' OR LOWER(d.deviceName) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:brandId IS NULL OR b.id = :brandId)",
            countQuery = "SELECT count(d) FROM Device d LEFT JOIN d.brand b WHERE " +
            "(:name IS NULL OR :name = '' OR LOWER(d.deviceName) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:brandId IS NULL OR b.id = :brandId)")
    Page<Device> filter(
            @Param("name") String name,
            @Param("brandId") Long brandId,
            Pageable pageable);

    @Modifying
    @Transactional
    @Query("UPDATE Device d SET d.brand = null WHERE d.brand.id = :brandId")
    void updateBrandToNullByBrandId(@Param("brandId") Long brandId);
}
