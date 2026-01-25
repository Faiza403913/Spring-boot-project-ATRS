package com.bank.atrs.persistence.repository;

import com.bank.atrs.persistence.entity.RiskRuleEntity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RiskRuleRepository extends JpaRepository<RiskRuleEntity, Long> {
List<RiskRuleEntity>
    findByActiveTrueOrderByPriorityAsc();
}
