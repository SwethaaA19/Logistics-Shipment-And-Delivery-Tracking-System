package com.logistics.service;

import com.logistics.exception.ResourceNotFoundException;

import java.util.Set;

import java.util.List;

import org.springframework.stereotype.Service;

import com.logistics.entity.Hub;
import com.logistics.entity.Shipment;
import com.logistics.entity.TrackingEvent;
import com.logistics.repository.HubRepository;
import com.logistics.repository.ShipmentRepository;
import com.logistics.repository.TrackingEventRepository;

@Service
public class TrackingEventService {

    private final TrackingEventRepository trackingEventRepository;
    private final ShipmentRepository shipmentRepository;
    private final HubRepository hubRepository;

    public TrackingEventService(
            TrackingEventRepository trackingEventRepository,
            ShipmentRepository shipmentRepository,
            HubRepository hubRepository) {

        this.trackingEventRepository = trackingEventRepository;
        this.shipmentRepository = shipmentRepository;
        this.hubRepository = hubRepository;
    }

    // Get all tracking events
    public List<TrackingEvent> getAllTrackingEvents() {
        return trackingEventRepository.findAll();
    }

    // Get tracking event by ID
    public TrackingEvent getTrackingEventById(Long id) {
        return trackingEventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Tracking event not found with ID: " + id));
    }

    // Get all events for a particular shipment in chronological order
    public List<TrackingEvent> getTrackingEventsByShipmentId(Long shipmentId) {

        if (!shipmentRepository.existsById(shipmentId)) {
            throw new ResourceNotFoundException("Shipment not found with ID: " + shipmentId);
        }

        return trackingEventRepository
                .findAllByShipment_ShipmentIdOrderByEventDateTimeAsc(shipmentId);
    }

    // Validate tracking event relationships
    private void validateTrackingEvent(TrackingEvent event) {

        if (event.getShipment() == null
                || event.getShipment().getShipmentId() == null
                || !shipmentRepository.existsById(event.getShipment().getShipmentId())) {
            throw new IllegalArgumentException("A valid shipment must be selected.");
        }

        if (event.getHub() != null) {

            if (event.getHub().getHubId() == null
                    || !hubRepository.existsById(event.getHub().getHubId())) {
                throw new IllegalArgumentException("The selected hub does not exist.");
            }
        }

        if (event.getEventDateTime() == null) {
            throw new IllegalArgumentException("Event date and time are required.");
        }

        Set<String> allowedStatuses = Set.of(
        		"PICKED_UP",
        		"IN_TRANSIT",
        		"OUT_FOR_DELIVERY",
        		"DELIVERED"
        		);

        if (event.getEventStatus() == null ||
        		!allowedStatuses.contains(
        				event.getEventStatus().toUpperCase())) {

        	throw new IllegalArgumentException(
        			"Invalid event status. Allowed statuses are: PICKED_UP, IN_TRANSIT, OUT_FOR_DELIVERY, DELIVERED.");
        }

        event.setEventStatus(
        		event.getEventStatus().toUpperCase());
    }

    // Create tracking event
    public TrackingEvent createTrackingEvent(TrackingEvent trackingEvent) {

    	validateTrackingEvent(trackingEvent);

    	TrackingEvent savedEvent =
    			trackingEventRepository.save(trackingEvent);

    	synchronizeShipmentStatus(
    			savedEvent.getShipment().getShipmentId());

    	return savedEvent;
    }

    // Update tracking event
    // A correction must include remarks explaining the change.

    public TrackingEvent updateTrackingEvent(
    		Long id,
    		TrackingEvent updatedEvent) {

    	TrackingEvent existingEvent = getTrackingEventById(id);

    	if (updatedEvent.getRemarks() == null ||
    			updatedEvent.getRemarks().isBlank()) {

    		throw new IllegalArgumentException(
    				"Remarks are required when correcting a tracking event.");
    	}

    	validateTrackingEvent(updatedEvent);

    	Long oldShipmentId =
    			existingEvent.getShipment().getShipmentId();

    	existingEvent.setShipment(updatedEvent.getShipment());
    	existingEvent.setEventDateTime(updatedEvent.getEventDateTime());
    	existingEvent.setEventStatus(updatedEvent.getEventStatus());
    	existingEvent.setHub(updatedEvent.getHub());
    	existingEvent.setRemarks(updatedEvent.getRemarks());
    	existingEvent.setUpdatedBy(updatedEvent.getUpdatedBy());

    	TrackingEvent savedEvent =
    			trackingEventRepository.save(existingEvent);

    	synchronizeShipmentStatus(oldShipmentId);

    	Long newShipmentId =
    			savedEvent.getShipment().getShipmentId();

    	if (!oldShipmentId.equals(newShipmentId)) {
    		synchronizeShipmentStatus(newShipmentId);
    	}

    	return savedEvent;
    }

    // Delete tracking event
    public void deleteTrackingEvent(Long id) {

    	TrackingEvent event = getTrackingEventById(id);

    	Long shipmentId =
    			event.getShipment().getShipmentId();

    	trackingEventRepository.delete(event);

    	synchronizeShipmentStatus(shipmentId);
    }

    private void synchronizeShipmentStatus(Long shipmentId) {
    	List<TrackingEvent> events =
    			trackingEventRepository
    			.findAllByShipment_ShipmentIdOrderByEventDateTimeAsc(shipmentId);
    	Shipment shipment = shipmentRepository.findById(shipmentId)
    			.orElseThrow(() -> new ResourceNotFoundException(
    					"Shipment not found with ID: " + shipmentId));

    	if (events.isEmpty()) {
    		shipment.setShipmentStatus("CREATED");
    	} 
    	else {
    		TrackingEvent latestEvent = events.get(events.size() - 1);
    		shipment.setShipmentStatus(latestEvent.getEventStatus());
    	}
    	shipmentRepository.save(shipment);
}

}
