package com.example.webhook.repositories;

import com.example.webhook.entites.Account;
import com.example.webhook.entites.Endpoint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EndpointRepository extends JpaRepository<Endpoint, Long> {
    Optional<Endpoint> findByUrl(String url);
    Optional<Endpoint> findByAccount(Account account);

}
