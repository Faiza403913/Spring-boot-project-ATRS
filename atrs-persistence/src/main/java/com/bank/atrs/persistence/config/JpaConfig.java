package com.bank.atrs.persistence.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@Configuration
@EnableJpaRepositories(basePackages = "com.bank.atrs.persistence.repository")
@EntityScan(basePackages = "com.bank.atrs.persistence.entity")
public class JpaConfig {
}
