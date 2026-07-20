package com.example.webhook.entites;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Account extends BaseEntity{
    @NotNull
    @Email
    private String email;

    @NotNull
    @Size(max = 50)
    private String name;

    @NotBlank
    private String passwordHash;

}
