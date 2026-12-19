package com.logistics.service;

import com.logistics.exception.ResourceNotFoundException;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.logistics.entity.Customer;
import com.logistics.entity.Driver;
import com.logistics.entity.Hub;
import com.logistics.entity.Shipment;
import com.logistics.repository.CustomerRepository;
import com.logistics.repository.DriverRepository;
import com.logistics.repository.HubRepository;
import com.logistics.repository.ShipmentRepository;
import com.logistics.repository.TrackingEventRepository;

@Service
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final CustomerRepository customerRepository;
    private final DriverRepository driverRepository;
    private final HubRepository hubRepository;
    private final TrackingEventRepository trackingEventRepository;

    public ShipmentService(
            ShipmentRepository shipmentRepository,
            CustomerRepository customerRepository,
            DriverRepository driverRepository,
            HubRepository hubRepository,
            TrackingEventRepository trackingEventRepository) {

        this.shipmentRepository = shipmentRepository;
        this.customerRepository = customerRepository;
        this.driverRepository = driverRepository;
        this.hubRepository = hubRepository;
        this.trackingEventRepository = trackingEventRepository;
    }

    // Get all shipments
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    // Get shipment by ID
    public Shipment getShipmentById(Long id) {
        return shipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shipment not found with ID: " + id));
    }

    // Get shipment by tracking number
    public Shipment getShipmentByTrackingNumber(String trackingNumber) {
        return shipmentRepository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Shipment not found with tracking number: " + trackingNumber));
    }

    // Validate shipment relationships and dates
    private void validateShipment(Shipment shipment) {

        if (shipment.getCustomer() == null
                || shipment.getCustomer().getCustomerId() == null
                || !customerRepository.existsById(shipment.getCustomer().getCustomerId())) {
            throw new IllegalArgumentException("A valid customer must be selected.");
        }

        if (shipment.getOriginHub() == null
                || shipment.getOriginHub().getHubId() == null
                || !hubRepository.existsById(shipment.getOriginHub().getHubId())) {
            throw new IllegalArgumentException("A valid origin hub must be selected.");
        }

        if (shipment.getDriver() != null) {

            if (shipment.getDriver().getDriverId() == null
                    || !driverRepository.existsById(shipment.getDriver().getDriverId())) {
                throw new IllegalArgumentException("The selected driver does not exist.");
            }
        }

        if (shipment.getCreatedDate() == null
                || shipment.getExpectedDeliveryDate() == null) {
            throw new IllegalArgumentException("Shipment dates are required.");
        }

        if (shipment.getExpectedDeliveryDate().isBefore(shipment.getCreatedDate())) {
            throw new IllegalArgumentException(
                    "Expected delivery date cannot be before the creation date.");
        }

        if (shipment.getWeight() == null || shipment.getWeight().signum() <= 0) {
            throw new IllegalArgumentException("Shipment weight must be greater than zero.");
        }
    }

    // Create shipment
    public Shipment createShipment(Shipment shipment) {

        if (shipmentRepository.existsByTrackingNumber(shipment.getTrackingNumber())) {
            throw new IllegalArgumentException("Tracking number already exists.");
        }

        validateShipment(shipment);

        shipment.setShipmentStatus("CREATED");
        return shipmentRepository.save(shipment);
    }

    // Update shipment
    public Shipment updateShipment(Long id, Shipment updatedShipment) {

        Shipment existingShipment = getShipmentById(id);

        if (shipmentRepository.existsByTrackingNumber(updatedShipment.getTrackingNumber())
                && !existingShipment.getTrackingNumber().equals(updatedShipment.getTrackingNumber())) {
            throw new IllegalArgumentException("Tracking number already exists.");
        }

        validateShipment(updatedShipment);

        existingShipment.setTrackingNumber(updatedShipment.getTrackingNumber());
        existingShipment.setCustomer(updatedShipment.getCustomer());
        existingShipment.setDriver(updatedShipment.getDriver());
        existingShipment.setOriginHub(updatedShipment.getOriginHub());
        existingShipment.setDestinationAddress(updatedShipment.getDestinationAddress());
        existingShipment.setDestinationCity(updatedShipment.getDestinationCity());
        existingShipment.setCreatedDate(updatedShipment.getCreatedDate());
        existingShipment.setExpectedDeliveryDate(updatedShipment.getExpectedDeliveryDate());
        existingShipment.setWeight(updatedShipment.getWeight());

        return shipmentRepository.save(existingShipment);
    }

    // Delete shipment
    public void deleteShipment(Long id) {

        Shipment shipment = getShipmentById(id);

        if (!trackingEventRepository
                .findAllByShipment_ShipmentIdOrderByEventDateTimeAsc(id).isEmpty()) {
            throw new IllegalStateException(
                    "Cannot delete a shipment that has tracking history.");
        }

        shipmentRepository.delete(shipment);
    }

    public Shipment assignDriver(Long shipmentId, Long driverId) {

    	Shipment shipment = getShipmentById(shipmentId);

    	Driver driver = driverRepository.findById(driverId)
    			.orElseThrow(() -> new ResourceNotFoundException(
    					"Driver not found with ID: " + driverId));

    	shipment.setDriver(driver);

    	return shipmentRepository.save(shipment);
    }

}
