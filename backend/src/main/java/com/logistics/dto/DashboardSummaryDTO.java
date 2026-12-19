
package com.logistics.dto;

import java.util.List;
import java.util.Map;

public class DashboardSummaryDTO {

    private long totalShipments;
    private Map<String, Long> shipmentStatusCounts;
    private long overdueShipmentCount;
    private List<OverdueShipmentDTO> overdueShipments;

    public DashboardSummaryDTO() {
    }

    public DashboardSummaryDTO(
            long totalShipments,
            Map<String, Long> shipmentStatusCounts,
            long overdueShipmentCount,
            List<OverdueShipmentDTO> overdueShipments) {

        this.totalShipments = totalShipments;
        this.shipmentStatusCounts = shipmentStatusCounts;
        this.overdueShipmentCount = overdueShipmentCount;
        this.overdueShipments = overdueShipments;
    }

    public long getTotalShipments() {
        return totalShipments;
    }

    public void setTotalShipments(long totalShipments) {
        this.totalShipments = totalShipments;
    }

    public Map<String, Long> getShipmentStatusCounts() {
        return shipmentStatusCounts;
    }

    public void setShipmentStatusCounts(
            Map<String, Long> shipmentStatusCounts) {
        this.shipmentStatusCounts = shipmentStatusCounts;
    }

    public long getOverdueShipmentCount() {
        return overdueShipmentCount;
    }

    public void setOverdueShipmentCount(long overdueShipmentCount) {
        this.overdueShipmentCount = overdueShipmentCount;
    }

    public List<OverdueShipmentDTO> getOverdueShipments() {
        return overdueShipments;
    }

    public void setOverdueShipments(
            List<OverdueShipmentDTO> overdueShipments) {
        this.overdueShipments = overdueShipments;
    }
}
