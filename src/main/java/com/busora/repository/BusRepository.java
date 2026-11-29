package com.busora.repository;

import com.busora.model.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BusRepository extends JpaRepository<Bus, Long> {

    List<Bus> findByRouteIdAndActiveTrue(Long routeId);

    @Query("SELECT b FROM Bus b WHERE b.active = true AND " +
           "(LOWER(TRIM(b.route.sourceCity)) = LOWER(TRIM(:source)) OR LOWER(b.route.sourceCity) LIKE LOWER(CONCAT('%', :source, '%'))) AND " +
           "(LOWER(TRIM(b.route.destinationCity)) = LOWER(TRIM(:destination)) OR LOWER(b.route.destinationCity) LIKE LOWER(CONCAT('%', :destination, '%')))")
    List<Bus> searchBusesByCities(@Param("source") String source, @Param("destination") String destination);

    @Query("SELECT b FROM Bus b WHERE b.active = true AND " +
           "(LOWER(TRIM(b.route.sourceCity)) = LOWER(TRIM(:city)) OR LOWER(TRIM(b.route.destinationCity)) = LOWER(TRIM(:city)))")
    List<Bus> searchBusesBySingleCity(@Param("city") String city);

    List<Bus> findByActiveTrue();

    boolean existsByBusNumber(String busNumber);
}
