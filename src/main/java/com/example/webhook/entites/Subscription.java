package com.example.webhook.entites;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"endpoint_id" ,"event_type_id"}))
public class Subscription extends BaseEntity{

    @ManyToOne(fetch = FetchType.LAZY , optional = false)
    @JoinColumn(name = "endpoint_id", nullable = false)
    private Endpoint endpoint;

    @ManyToOne(fetch = FetchType.LAZY , optional = false)
    @JoinColumn(name = "event_type_id", nullable = false)
    private EventType eventType;
}
