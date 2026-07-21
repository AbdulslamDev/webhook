package com.example.webhook.entites;

import com.example.webhook.enums.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.validator.constraints.URL;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Endpoint extends BaseEntity{

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @URL
    @NotBlank
    private String url;

    @NotBlank
    private String secret;

    @Enumerated(EnumType.STRING)
    @NotNull
    private Status status;
}
