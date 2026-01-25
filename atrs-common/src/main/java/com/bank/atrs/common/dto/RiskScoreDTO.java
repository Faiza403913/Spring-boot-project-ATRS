package com.bank.atrs.common.dto;

public class RiskScoreDTO {

    private Integer score;
    private String level;

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}
