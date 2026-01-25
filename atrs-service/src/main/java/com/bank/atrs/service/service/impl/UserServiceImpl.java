package com.bank.atrs.service.service.impl;

import com.bank.atrs.persistence.entity.UserEntity;
import com.bank.atrs.persistence.repository.UserRepository;
import com.bank.atrs.service.exception.BusinessException;
import com.bank.atrs.service.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserEntity getUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new BusinessException("User not found"));
    }
}

