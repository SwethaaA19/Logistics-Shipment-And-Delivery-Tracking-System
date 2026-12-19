
package com.logistics.dto;

import java.time.LocalDate;

public class OverdueShipmentDTO {

    private Long shipmentId;
    private String trackingNumber;
    private String destinationCity;
    private LocalDate expectedDeliveryDate;
    private String shipmentStatus;

    public OverdueShipmentDTO() {
    }

    public OverdueShipmentDTO(
            Long shipmentId,
            String trackingNumber,
            String destinationCity,
            LocalDate expectedDeliveryDate,
            String shipmentStatus) {

        this.shipmentId = shipmentId;
        this.trackingNumber = trackingNumber;
        this.destinationCity = destinationCity;
        this.expectedDeliveryDate = expectedDeliveryDate;
        this.shipmentStatus = shipmentStatus;
    }

    public Long getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(Long shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getDestinationCity() {
        return destinationCity;
    }

    public void setDestinationCity(String destinationCity) {
        this.destinationCity = destinationCity;
    }

    public LocalDate getExpectedDeliveryDate() {
        return expectedDeliveryDate;
    }

    public void setExpectedDeliveryDate(LocalDate expectedDeliveryDate) {
        this.expectedDeliveryDate = expectedDeliveryDate;
    }

    public String getShipmentStatus() {
        return shipmentStatus;
    }

    public void setShipmentStatus(String shipmentStatus) {
        this.shipmentStatus = shipmentStatus;
    }
}
