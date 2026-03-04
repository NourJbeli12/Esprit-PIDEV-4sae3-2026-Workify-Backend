package com.workify.projectservice.service;

import com.workify.projectservice.domains.Freelancer;
import com.workify.projectservice.domains.FreelancerDTO;
import lombok.Data;

@Data
public class MatchingResult {
    private FreelancerDTO freelancer;
    private double score;
    private String explication;

    public MatchingResult(Freelancer freelancer, double score, String explication) {
        this.freelancer = new FreelancerDTO(freelancer);
        this.score = score;
        this.explication = explication;
    }
}
