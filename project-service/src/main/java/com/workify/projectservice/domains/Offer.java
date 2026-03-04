package com.workify.projectservice.domains;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Offer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double  price;
    private Integer duration;
    private String  message;

    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private OfferStatus status;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    private Project project;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "freelancer_id")
    private Freelancer freelancer;

    // ══════════════════════════════════════════════════
    // ⭐ REVIEW — rempli après offre ACCEPTED
    // ══════════════════════════════════════════════════

    /** Note donnée par le client (1 à 5) */
    private Integer rating;

    /** Commentaire du client */
    private String reviewComment;

    /** Date de l'évaluation */
    private LocalDateTime reviewedAt;

    /** Réponse du freelancer à l'évaluation */
    private String freelancerReply;

    /** Date de la réponse du freelancer */
    private LocalDateTime freelancerRepliedAt;
}