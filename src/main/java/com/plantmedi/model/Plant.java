package com.plantmedi.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Plant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String plantId;

    private String plantName;

    private String createdAt;
}