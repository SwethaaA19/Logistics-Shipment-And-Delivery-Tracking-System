package com.logistics.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.entity.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
	
	boolean existsByCustomer_CustomerId(Long customerId);

	boolean existsByDriver_DriverId(Long driverId);

	boolean existsByOriginHub_HubId(Long hubId);

    boolean existsByTrackingNumber(String trackingNumber);

    Optional<Shipment> findByTrackingNumber(String trackingNumber);

}
