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

import com.logistics.entity.Hub;
import com.logistics.service.HubService;

@RestController
@RequestMapping("/api/hubs")
public class HubController {

    private final HubService hubService;

    public HubController(HubService hubService) {
        this.hubService = hubService;
    }

    @GetMapping
    public List<Hub> getAllHubs() {
        return hubService.getAllHubs();
    }

    @GetMapping("/{id}")
    public Hub getHubById(@PathVariable Long id) {
        return hubService.getHubById(id);
    }

    @PostMapping
    public ResponseEntity<Hub> createHub(@Valid @RequestBody Hub hub) {
        Hub savedHub = hubService.createHub(hub);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedHub);
    }

    @PutMapping("/{id}")
    public Hub updateHub(
            @PathVariable Long id,
            @Valid @RequestBody Hub hub) {

        return hubService.updateHub(id, hub);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHub(@PathVariable Long id) {
        hubService.deleteHub(id);
        return ResponseEntity.noContent().build();
    }
}
