package com.gaming.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "gaming_gears")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class GamingGear{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "product_name", nullable = false)
    private String productName;
    @Column(name = "serial_code", nullable = false, unique = true)
    private Long serialCode;
    @Column(nullable = false)
    private double price;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GearType type;
    @Column(name = "is_deleted")
    @Builder.Default
    private boolean isDeleted = false;
    public enum GearType {
        KEYBOARD, MOUSE, HEADSET
    }
}
