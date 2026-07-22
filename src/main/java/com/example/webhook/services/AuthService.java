package com.example.webhook.services;

import com.example.webhook.dto.LoginRequest;
import com.example.webhook.dto.LoginResponse;
import com.example.webhook.dto.RegisterRequest;
import com.example.webhook.dto.RegisterResponse;
import com.example.webhook.entites.Account;
import com.example.webhook.exceptions.DuplicateEmailException;
import com.example.webhook.exceptions.InvalidCredintialsException;
import com.example.webhook.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AccountRepository accountRepository;
    private final PasswordEncoder encoder;

    public RegisterResponse register(RegisterRequest request){
        if(accountRepository.findByEmail(request.email()).isPresent()){
            throw new DuplicateEmailException("Email is already present.");
        }

        Account account = Account.builder()
                .email(request.email())
                .passwordHash(encoder.encode(request.password()))
                .name(request.name())
                .build();

        Account saved = accountRepository.save(account);

        return new RegisterResponse(saved.getId(), saved.getEmail());
    }

    public LoginResponse login(LoginRequest request){

        Account account = accountRepository
                .findByEmail(request.email()).orElseThrow(() -> new InvalidCredintialsException("Invalid email or password"));
        if (!encoder.matches(request.password(), account.getPasswordHash())){
            throw new InvalidCredintialsException("Invalid email or password");
        }


        return new LoginResponse("","",1L);
    }
}
