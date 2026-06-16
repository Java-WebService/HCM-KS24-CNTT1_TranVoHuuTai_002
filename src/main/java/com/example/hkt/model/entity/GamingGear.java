package com.example.hkt.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "gaminggear")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GamingGear {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String product_name;
    private String serial_code;
    private Double price;
    private String type;
    private Boolean isDeleted;
}
