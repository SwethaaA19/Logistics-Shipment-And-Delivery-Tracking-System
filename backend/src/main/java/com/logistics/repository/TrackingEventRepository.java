
package com.logistics.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.entity.TrackingEvent;

public interface TrackingEventRepository extends JpaRepository<TrackingEvent, Long> {
	
	boolean existsByHub_HubId(Long hubId);

    List<TrackingEvent> findAllByShipment_ShipmentIdOrderByEventDateTimeAsc(Long shipmentId);

}
