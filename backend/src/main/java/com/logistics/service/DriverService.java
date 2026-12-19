package com.logistics.service;

import com.logistics.exception.ResourceNotFoundException;

import java.util.List;

import org.springframework.stereotype.Service;

import com.logistics.entity.Driver;
import com.logistics.repository.DriverRepository;
import com.logistics.repository.ShipmentRepository;

@Service
public class DriverService {

    private final DriverRepository driverRepository;
    private final ShipmentRepository shipmentRepository;

    public DriverService(
            DriverRepository driverRepository,
            ShipmentRepository shipmentRepository) {

        this.driverRepository = driverRepository;
        this.shipmentRepository = shipmentRepository;
    }

    // Get all drivers
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    // Get driver by ID
    public Driver getDriverById(Long id) {
        return driverRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found with ID: " + id));
    }

    // Create driver
    public Driver createDriver(Driver driver) {

        if (driverRepository.existsByDriverCode(driver.getDriverCode())) {
            throw new IllegalArgumentException("Driver code already exists.");
        }

        if (driverRepository.existsByLicenceNumber(driver.getLicenceNumber())) {
            throw new IllegalArgumentException("Licence number already exists.");
        }

        return driverRepository.save(driver);
    }

    // Update driver
    public Driver updateDriver(Long id, Driver updatedDriver) {

        Driver existingDriver = getDriverById(id);

        if (driverRepository.existsByDriverCode(updatedDriver.getDriverCode())
                && !existingDriver.getDriverCode().equals(updatedDriver.getDriverCode())) {
            throw new IllegalArgumentException("Driver code already exists.");
        }

        if (driverRepository.existsByLicenceNumber(updatedDriver.getLicenceNumber())
                && !existingDriver.getLicenceNumber().equals(updatedDriver.getLicenceNumber())) {
            throw new IllegalArgumentException("Licence number already exists.");
        }

        existingDriver.setDriverCode(updatedDriver.getDriverCode());
        existingDriver.setFullName(updatedDriver.getFullName());
        existingDriver.setPhone(updatedDriver.getPhone());
        existingDriver.setLicenceNumber(updatedDriver.getLicenceNumber());
        existingDriver.setAvailabilityStatus(updatedDriver.getAvailabilityStatus());

        return driverRepository.save(existingDriver);
    }

    // Delete driver
    public void deleteDriver(Long id) {

    	getDriverById(id);

    	if (shipmentRepository.existsByDriver_DriverId(id)) {
    		throw new IllegalStateException(
    				"Cannot delete driver because shipments are assigned to this driver.");
    	}

    	driverRepository.deleteById(id);
    }

}
