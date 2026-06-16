package com.gaming;

import com.gaming.entity.GamingGear;
import com.gaming.entity.GamingGear.GearType;
import com.gaming.repository.GamingRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class DataInitializer implements CommandLineRunner{

    private final GamingRepository gamingRepository;

    public DataInitializer(GamingRepository gamingRepository) {
        this.gamingRepository = gamingRepository;
    }

    @Override
    public void run(String... args){
        log.info("Seeding sample data...");

        List<GamingGear> sampleData = List.of(
                GamingGear.builder()
                        .productName("Logitech G Pro X")
                        .serialCode(1001L)
                        .price(2500000.0)
                        .type(GearType.KEYBOARD)
                        .build(),
                GamingGear.builder()
                        .productName("Razer DeathAdder V3")
                        .serialCode(1002L)
                        .price(1800000.0)
                        .type(GearType.MOUSE)
                        .build(),
                GamingGear.builder()
                        .productName("HyperX Cloud Alpha")
                        .serialCode(1003L)
                        .price(3200000.0)
                        .type(GearType.HEADSET)
                        .build()
        );

        gamingRepository.saveAll(sampleData);
        log.info("Seeded {} sample GamingGears", sampleData.size());
    }
}
