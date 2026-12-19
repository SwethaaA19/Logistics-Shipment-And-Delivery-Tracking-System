package com.logistics.controller;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.logistics.entity.Shipment;
import com.logistics.entity.TrackingEvent;
import com.logistics.service.ShipmentService;
import com.logistics.service.TrackingEventService;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    private final ShipmentService shipmentService;
    private final TrackingEventService trackingEventService;

    public ShipmentController(
            ShipmentService shipmentService,
            TrackingEventService trackingEventService) {

        this.shipmentService = shipmentService;
        this.trackingEventService = trackingEventService;
    }

    @GetMapping
    public List<Shipment> getAllShipments() {
        return shipmentService.getAllShipments();
    }

    @GetMapping("/{id}")
    public Shipment getShipmentById(@PathVariable Long id) {
        return shipmentService.getShipmentById(id);
    }

    @GetMapping("/tracking/{trackingNumber}")
    public Shipment getShipmentByTrackingNumber(
            @PathVariable String trackingNumber) {

        return shipmentService.getShipmentByTrackingNumber(trackingNumber);
    }

    @PostMapping
    public ResponseEntity<Shipment> createShipment(@Valid @RequestBody Shipment shipment) {
        Shipment savedShipment = shipmentService.createShipment(shipment);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedShipment);
    }

    @PutMapping("/{id}")
    public Shipment updateShipment(
            @PathVariable Long id,
            @Valid @RequestBody Shipment shipment) {

        return shipmentService.updateShipment(id, shipment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShipment(@PathVariable Long id) {
        shipmentService.deleteShipment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/tracking/{trackingNumber}/timeline")
    public List<TrackingEvent> getShipmentTimeline(
            @PathVariable String trackingNumber) {

        Shipment shipment =
                shipmentService.getShipmentByTrackingNumber(trackingNumber);

        return trackingEventService.getTrackingEventsByShipmentId(
                shipment.getShipmentId());
    }

    @PutMapping("/{shipmentId}/assign-driver/{driverId}")
    public Shipment assignDriver(
    		@PathVariable Long shipmentId,
    		@PathVariable Long driverId) {

    	return shipmentService.assignDriver(shipmentId, driverId);
    }

}

