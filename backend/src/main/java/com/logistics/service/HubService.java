package com.logistics.service;

import com.logistics.exception.ResourceNotFoundException;

import java.util.List;

import org.springframework.stereotype.Service;

import com.logistics.entity.Hub;
import com.logistics.repository.HubRepository;
import com.logistics.repository.ShipmentRepository;
import com.logistics.repository.TrackingEventRepository;

@Service
public class HubService {

    private final HubRepository hubRepository;
    private final ShipmentRepository shipmentRepository;
    private final TrackingEventRepository trackingEventRepository;

    public HubService(
            HubRepository hubRepository,
            ShipmentRepository shipmentRepository,
            TrackingEventRepository trackingEventRepository) {

        this.hubRepository = hubRepository;
        this.shipmentRepository = shipmentRepository;
        this.trackingEventRepository = trackingEventRepository;
    }

    // Get all hubs
    public List<Hub> getAllHubs() {
        return hubRepository.findAll();
    }

    // Get hub by ID
    public Hub getHubById(Long id) {
        return hubRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hub not found with ID: " + id));
    }

    // Create hub
    public Hub createHub(Hub hub) {

        if (hubRepository.existsByHubCode(hub.getHubCode())) {
            throw new IllegalArgumentException("Hub code already exists.");
        }

        return hubRepository.save(hub);
    }

    // Update hub
    public Hub updateHub(Long id, Hub updatedHub) {

        Hub existingHub = getHubById(id);

        if (hubRepository.existsByHubCode(updatedHub.getHubCode())
                && !existingHub.getHubCode().equals(updatedHub.getHubCode())) {
            throw new IllegalArgumentException("Hub code already exists.");
        }

        existingHub.setHubCode(updatedHub.getHubCode());
        existingHub.setHubName(updatedHub.getHubName());
        existingHub.setCity(updatedHub.getCity());
        existingHub.setAddress(updatedHub.getAddress());
        existingHub.setContactNumber(updatedHub.getContactNumber());

        return hubRepository.save(existingHub);
    }

    // Delete hub
    public void deleteHub(Long id) {

    	getHubById(id);

    	if (shipmentRepository.existsByOriginHub_HubId(id)) {
    		throw new IllegalStateException(
    				"Cannot delete hub because it is used as an origin hub for shipments.");
    	}

    	if (trackingEventRepository.existsByHub_HubId(id)) {
    		throw new IllegalStateException(
    				"Cannot delete hub because tracking events are associated with it.");
    	}

    	hubRepository.deleteById(id);
    }

}
