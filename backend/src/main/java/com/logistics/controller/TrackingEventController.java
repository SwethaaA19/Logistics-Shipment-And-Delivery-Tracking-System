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

import com.logistics.entity.TrackingEvent;
import com.logistics.service.TrackingEventService;

@RestController
@RequestMapping("/api/tracking-events")
public class TrackingEventController {

    private final TrackingEventService trackingEventService;

    public TrackingEventController(TrackingEventService trackingEventService) {
        this.trackingEventService = trackingEventService;
    }

    @GetMapping
    public List<TrackingEvent> getAllTrackingEvents() {
        return trackingEventService.getAllTrackingEvents();
    }

    @GetMapping("/{id}")
    public TrackingEvent getTrackingEventById(@PathVariable Long id) {
        return trackingEventService.getTrackingEventById(id);
    }

    @GetMapping("/shipment/{shipmentId}")
    public List<TrackingEvent> getTrackingEventsByShipmentId(
            @PathVariable Long shipmentId) {

        return trackingEventService.getTrackingEventsByShipmentId(shipmentId);
    }

    @PostMapping
    public ResponseEntity<TrackingEvent> createTrackingEvent(
    		@Valid @RequestBody TrackingEvent trackingEvent) {

        TrackingEvent savedEvent =
                trackingEventService.createTrackingEvent(trackingEvent);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedEvent);
    }

    @PutMapping("/{id}")
    public TrackingEvent updateTrackingEvent(
            @PathVariable Long id,
            @Valid @RequestBody TrackingEvent trackingEvent) {

        return trackingEventService.updateTrackingEvent(id, trackingEvent);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrackingEvent(@PathVariable Long id) {
        trackingEventService.deleteTrackingEvent(id);
        return ResponseEntity.noContent().build();
    }
}
