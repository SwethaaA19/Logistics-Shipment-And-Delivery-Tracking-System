
package com.logistics.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.logistics.dto.DashboardSummaryDTO;
import com.logistics.dto.OverdueShipmentDTO;
import com.logistics.entity.Shipment;
import com.logistics.repository.ShipmentRepository;

@Service
public class DashboardService {

    private final ShipmentRepository shipmentRepository;

    public DashboardService(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    public DashboardSummaryDTO getDashboardSummary() {

        List<Shipment> allShipments =
                shipmentRepository.findAll();

        long totalShipments = allShipments.size();

        Map<String, Long> statusCounts =
                allShipments.stream()
                .collect(Collectors.groupingBy(
                        Shipment::getShipmentStatus,
                        Collectors.counting()
                ));

        List<OverdueShipmentDTO> overdueShipments =
                allShipments.stream()
                .filter(shipment ->
                        shipment.getExpectedDeliveryDate()
                        .isBefore(LocalDate.now())
                        &&
                        !"DELIVERED".equalsIgnoreCase(
                                shipment.getShipmentStatus())
                )
                .map(shipment -> new OverdueShipmentDTO(
                        shipment.getShipmentId(),
                        shipment.getTrackingNumber(),
                        shipment.getDestinationCity(),
                        shipment.getExpectedDeliveryDate(),
                        shipment.getShipmentStatus()
                ))
                .toList();

        long overdueCount = overdueShipments.size();

        return new DashboardSummaryDTO(
                totalShipments,
                statusCounts,
                overdueCount,
                overdueShipments
        );
    }
}
