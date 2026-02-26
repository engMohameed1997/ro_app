package com.ro.water.repository;

import com.ro.water.model.Vendor;
import com.ro.water.model.VendorType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VendorRepository extends JpaRepository<Vendor, Long> {

    Optional<Vendor> findByUserId(Long userId);

    List<Vendor> findByTypeAndIsOnlineTrue(VendorType type);

    List<Vendor> findByIsOnlineTrue();

    @Query(value = """
            SELECT v.* FROM vendors v
            WHERE v.is_online = true
            AND v.type = :type
            AND (6371 * acos(cos(radians(:lat)) * cos(radians(v.current_latitude))
            * cos(radians(v.current_longitude) - radians(:lng))
            + sin(radians(:lat)) * sin(radians(v.current_latitude)))) <= :radius
            ORDER BY (6371 * acos(cos(radians(:lat)) * cos(radians(v.current_latitude))
            * cos(radians(v.current_longitude) - radians(:lng))
            + sin(radians(:lat)) * sin(radians(v.current_latitude))))
            """, nativeQuery = true)
    List<Vendor> findNearbyVendors(@Param("lat") double latitude,
                                    @Param("lng") double longitude,
                                    @Param("radius") double radiusKm,
                                    @Param("type") String type);
}
