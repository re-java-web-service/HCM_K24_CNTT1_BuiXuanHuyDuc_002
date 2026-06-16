package com.gaming.service;

import com.gaming.dto.GamingGearRequest;
import com.gaming.dto.GamingGearResponse;
import com.gaming.entity.GamingGear;
import com.gaming.exception.GamingNotFoundException;
import com.gaming.repository.GamingRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class GamingService{

    private final GamingRepository gamingRepository;

    public GamingService(GamingRepository gamingRepository){
        this.gamingRepository = gamingRepository;
    }

    public List<GamingGearResponse> getAllGamingGears(){
        log.debug("Getting all GamingGears");
        List<GamingGear> gamingGears = gamingRepository.findAll();
        log.info("Retrieved {} GamingGears successfully", gamingGears.size());
        return gamingGears.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public GamingGearResponse getGamingGearById(Long id){
        log.debug("Getting GamingGear by id: {}", id);
        GamingGear gamingGear = gamingRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("GamingGear with id {} not found", id);
                    return new GamingNotFoundException(id);
                });
        log.info("Retrieved GamingGear with id {} successfully", id);
        return toResponse(gamingGear);
    }

    public GamingGearResponse createGamingGear(GamingGearRequest request){
        log.debug("Creating GamingGear: {}", request);
        GamingGear gamingGear = GamingGear.builder()
                .productName(request.getProductName())
                .serialCode(request.getSerialCode())
                .price(request.getPrice())
                .type(request.getType())
                .build();
        GamingGear saved = gamingRepository.save(gamingGear);
        log.info("GamingGear created successfully with id: {}", saved.getId());
        return toResponse(saved);
    }

    public GamingGearResponse updateGamingGear(Long id, GamingGearRequest request){
        log.debug("Updating GamingGear with id: {}", id);
        GamingGear existing = gamingRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("GamingGear with id {} not found for update", id);
                    return new GamingNotFoundException(id);
                });

        existing.setProductName(request.getProductName());
        existing.setSerialCode(request.getSerialCode());
        existing.setPrice(request.getPrice());
        existing.setType(request.getType());

        GamingGear updated = gamingRepository.save(existing);
        log.info("GamingGear with id {} updated successfully", id);
        return toResponse(updated);
    }

    public void deleteGamingGear(Long id){
        log.debug("Soft-deleting GamingGear with id: {}", id);
        GamingGear existing = gamingRepository.findById(id)
                .orElseThrow(() ->{
                    log.error("GamingGear with id {} not found for delete", id);
                    return new GamingNotFoundException(id);
                });
        existing.setDeleted(true);
        gamingRepository.save(existing);
        log.info("GamingGear with id {} soft-deleted successfully", id);
    }

    private GamingGearResponse toResponse(GamingGear gear){
        return GamingGearResponse.builder()
                .id(gear.getId())
                .productName(gear.getProductName())
                .serialCode(gear.getSerialCode())
                .price(gear.getPrice())
                .type(gear.getType())
                .isDeleted(gear.isDeleted())
                .build();
    }
}
