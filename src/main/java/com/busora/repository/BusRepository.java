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

    @Query("SELECT b FROM Bus b LEFT JOIN FETCH b.route r WHERE b.active = true AND " +
           "(LOWER(TRIM(r.sourceCity)) = LOWER(TRIM(:source)) OR LOWER(r.sourceCity) LIKE LOWER(CONCAT('%', :source, '%'))) AND " +
           "(LOWER(TRIM(r.destinationCity)) = LOWER(TRIM(:destination)) OR LOWER(r.destinationCity) LIKE LOWER(CONCAT('%', :destination, '%')))")
    List<Bus> searchBusesByCities(@Param("source") String source, @Param("destination") String destination);

    @Query("SELECT b FROM Bus b LEFT JOIN FETCH b.route r WHERE b.active = true AND " +
           "(LOWER(TRIM(r.sourceCity)) = LOWER(TRIM(:city)) OR LOWER(TRIM(r.destinationCity)) = LOWER(TRIM(:city)) OR " +
           "LOWER(r.sourceCity) LIKE LOWER(CONCAT('%', :city, '%')) OR LOWER(r.destinationCity) LIKE LOWER(CONCAT('%', :city, '%')))")
    List<Bus> searchBusesBySingleCity(@Param("city") String city);

    @Query("SELECT b FROM Bus b LEFT JOIN FETCH b.route r WHERE b.active = true")
    List<Bus> findByActiveTrue();

    boolean existsByBusNumber(String busNumber);
}
