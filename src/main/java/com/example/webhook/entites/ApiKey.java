package com.example.webhook.entites;

import com.example.webhook.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class ApiKey extends BaseEntity{

    @ManyToOne(fetch = FetchType.LAZY , optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @NotBlank
    @Column(unique = true)
    private String keyHash;

    @NotBlank
    @Size(max = 50)
    private String name;

    @Enumerated(EnumType.STRING)
    @NotNull
    private Role role;

    private LocalDateTime revokedAt;

    private boolean checkRevokedAt(){
        return revokedAt == null;
    }
}
