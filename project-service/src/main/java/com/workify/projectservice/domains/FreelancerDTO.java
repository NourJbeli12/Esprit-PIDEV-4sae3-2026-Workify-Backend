package com.workify.projectservice.domains;

import lombok.Data;

@Data
public class FreelancerDTO {
    private Long id;
    private String nom;

    public FreelancerDTO(Freelancer freelancer) {
        this.id = freelancer.getId();
        this.nom = freelancer.getNom();
    }
}
