package com.logistics.entity;

import jakarta.validation.constraints.NotBlank;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "drivers")
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long driverId;

    @NotBlank(message = "Driver code is required")
    @Column(nullable = false, unique = true, length = 20)
    private String driverCode;

    @NotBlank(message = "Driver name is required")
    @Column(nullable = false, length = 100)
    private String fullName;

    @NotBlank(message = "Driver phone is required")
    @Column(nullable = false, length = 15)
    private String phone;

    @NotBlank(message = "Licence number is required")
    @Column(nullable = false, unique = true, length = 30)
    private String licenceNumber;

    @NotBlank(message = "Availability status is required")
    @Column(nullable = false, length = 30)
    private String availabilityStatus;


    public Driver() {
    }


    // Getters and Setters

    public Long getDriverId() {
        return driverId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }

    public String getDriverCode() {
        return driverCode;
    }

    public void setDriverCode(String driverCode) {
        this.driverCode = driverCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLicenceNumber() {
        return licenceNumber;
    }

    public void setLicenceNumber(String licenceNumber) {
        this.licenceNumber = licenceNumber;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}
