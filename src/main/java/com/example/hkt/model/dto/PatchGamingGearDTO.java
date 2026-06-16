package com.example.hkt.model.dto;

import jakarta.validation.constraints.Min;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatchGamingGearDTO {

    private String product_name;

    private String serial_code;

    @Min(value = 1, message = "Price must be at least 1")
    private Double price;

    private String type;

    private Boolean isDeleted;
}
