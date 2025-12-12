package org.example.service;

import org.example.dto.LoginDto;
import org.example.dto.RegistrationDto;
import org.example.entity.UserEntity;
import org.example.repository.UserRepository;
import org.example.util.Util;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class AuthService {
    public static AuthService authService;

    private AuthService() {
    }

    ;

    public static AuthService getInstance() {
        if (authService == null) {
            authService = new AuthService();
        }
        return authService;
    }

    private final static UserRepository userRepo = UserRepository.getInstance();

    public boolean login(LoginDto loginDto) {
        Optional<UserEntity> user = userRepo.getPhoneNumberByNumber(loginDto.phoneNumber());
        if(user.isEmpty()) {
            return false;
        }
        UserEntity user1 = user.get();
        if(!user1.getPassword().equals(loginDto.password())) return false;
        Util.currentUserid = user1.getUserId();
        return true;
    }

    public boolean registration(RegistrationDto registrationDto) {
        Optional<UserEntity> user = userRepo.getUserByUserFullName(registrationDto.fullName());
       Optional< UserEntity> userEntity = userRepo.getPhoneNumberByNumber(registrationDto.phoneNumber());
        if (user.isEmpty()&&userEntity.isEmpty()) {
            userRepo.addUser(new UserEntity(UUID.randomUUID().toString(),
                    registrationDto.fullName(), registrationDto.phoneNumber(),
                    registrationDto.password(), registrationDto.email()));
            return true;
        }
        return false;

        }

    }

