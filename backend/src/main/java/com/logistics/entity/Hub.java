package com.logistics.entity;

import jakarta.validation.constraints.NotBlank;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "hubs")
public class Hub {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hubId;

    @NotBlank(message = "Hub code is required")
    @Column(nullable = false, unique = true, length = 20)
    private String hubCode;

    @NotBlank(message = "Hub name is required")
    @Column(nullable = false, length = 100)
    private String hubName;

    @NotBlank(message = "Hub city is required")
    @Column(nullable = false, length = 50)
    private String city;

    @NotBlank(message = "Hub address is required")
    @Column(nullable = false, length = 255)
    private String address;

    @NotBlank(message = "Hub contact number is required")
    @Column(nullable = false, length = 15)
    private String contactNumber;


    public Hub() {
    }


    // Getters and Setters

    public Long getHubId() {
        return hubId;
    }

    public void setHubId(Long hubId) {
        this.hubId = hubId;
    }

    public String getHubCode() {
        return hubCode;
    }

    public void setHubCode(String hubCode) {
        this.hubCode = hubCode;
    }

    public String getHubName() {
        return hubName;
    }

    public void setHubName(String hubName) {
        this.hubName = hubName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
}
