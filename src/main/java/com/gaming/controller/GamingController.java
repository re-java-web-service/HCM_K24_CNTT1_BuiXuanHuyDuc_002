package com.gaming.controller;

import com.gaming.dto.GamingGearRequest;
import com.gaming.dto.GamingGearResponse;
import com.gaming.service.GamingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gaming-gears")
public class GamingController{

    private final GamingService gamingService;

    public GamingController(GamingService gamingService){
        this.gamingService = gamingService;
    }
    @GetMapping
    public ResponseEntity<List<GamingGearResponse>> getAllGamingGears(){
        return ResponseEntity.ok(gamingService.getAllGamingGears());
    }
    @GetMapping("/{id}")
    public ResponseEntity<GamingGearResponse> getGamingGearById(@PathVariable Long id){
        return ResponseEntity.ok(gamingService.getGamingGearById(id));
    }
    @PostMapping
    public ResponseEntity<GamingGearResponse> createGamingGear(
            @Valid @RequestBody GamingGearRequest request) {
        GamingGearResponse created = gamingService.createGamingGear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    @PutMapping("/{id}")
    public ResponseEntity<GamingGearResponse> updateGamingGear(
            @PathVariable Long id,
            @Valid @RequestBody GamingGearRequest request){
        return ResponseEntity.ok(gamingService.updateGamingGear(id, request));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGamingGear(@PathVariable Long id){
        gamingService.deleteGamingGear(id);
        return ResponseEntity.noContent().build();
    }
}
