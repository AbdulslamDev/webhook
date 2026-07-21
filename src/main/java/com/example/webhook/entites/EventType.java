package com.example.webhook.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class EventType extends BaseEntity{

    @NotBlank
    @Column (unique = true)
    private String name;

    @NotBlank
    private String description;

}
