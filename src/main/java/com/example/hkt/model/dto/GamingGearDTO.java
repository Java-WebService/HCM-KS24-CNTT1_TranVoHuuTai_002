package com.example.hkt.model.dto;

import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GamingGearDTO {

    @NotBlank(message = "Product name must not be blank")
    private String product_name;

    @NotBlank(message = "Serial code must not be blank")
    private String serial_code;

    @Min(value = 1, message = "Price must be at least 1")
    private Double price;

    @NotBlank(message = "Type must not be blank")
    private String type;

    private Boolean isDeleted;
}
