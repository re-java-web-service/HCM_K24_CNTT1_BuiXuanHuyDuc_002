package com.gaming.dto;

import com.gaming.entity.GamingGear.GearType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GamingGearRequest {

    @NotBlank(message = "Product name must not be blank")
    private String productName;
    @NotNull(message = "Serial code must not be null")
    private Long serialCode;
    @Min(value = 0, message = "Price must be greater than or equal to 0")
    private double price;
    @NotNull(message = "Type must not be null")
    private GearType type;
}
