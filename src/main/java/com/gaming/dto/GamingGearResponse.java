package com.gaming.dto;

import com.gaming.entity.GamingGear.GearType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GamingGearResponse {

    private Long id;
    private String productName;
    private Long serialCode;
    private double price;
    private GearType type;
    private boolean isDeleted;
}
