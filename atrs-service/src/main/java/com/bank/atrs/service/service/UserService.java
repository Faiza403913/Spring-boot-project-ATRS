package com.bank.atrs.service.service;

import com.bank.atrs.persistence.entity.UserEntity;

public interface UserService {
    UserEntity getUser(String username);
}

