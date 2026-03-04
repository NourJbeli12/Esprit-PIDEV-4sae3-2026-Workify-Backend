package com.workify.projectservice.service;

import com.workify.projectservice.domains.*;
import com.workify.projectservice.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OfferServiceImpl implements OfferService {

    private final OfferRepository       offerRepository;
    private final ProjectRepository     projectRepository;
    private final FreelancerRepository  freelancerRepository;
    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public List<Offer> getAll() {
        return offerRepository.findAll();
    }

    @Override
    public List<Offer> getByProject(Long projectId) {
        return offerRepository.findByProjectId(projectId);
    }

    @Override
    public Offer accept(Long id) {
        Offer offer = offerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Offer not found"));
        offer.setStatus(OfferStatus.ACCEPTED);
        Offer updated = offerRepository.save(offer);
        messagingTemplate.convertAndSend("/topic/offers", updated);
        return updated;
    }

    @Override
    public Offer reject(Long id) {
        Offer offer = offerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Offer not found"));
        offer.setStatus(OfferStatus.REJECTED);
        Offer updated = offerRepository.save(offer);
        messagingTemplate.convertAndSend("/topic/offers", updated);
        return updated;
    }

    @Override
    public Offer addOfferByProjectId(Long projectId, Long freelancerId, Offer offer) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        Freelancer freelancer = freelancerRepository.findById(freelancerId)
                .orElseThrow(() -> new RuntimeException("Freelancer not found"));

        offer.setProject(project);
        offer.setFreelancer(freelancer);
        offer.setCreatedAt(LocalDateTime.now());
        offer.setStatus(OfferStatus.PENDING);

        Offer saved = offerRepository.save(offer);

        // ════════════════════════════════════════════════════
        // 🔔 NOTIFICATION → /topic/client-1-notifications
        // Topic dédié au client ID=1, sans besoin d'authentification
        // ════════════════════════════════════════════════════
        String freelancerName = Optional.ofNullable(freelancer.getNom())
                .filter(n -> !n.isBlank()).orElse("Un freelancer");

        String projectTitle = Optional.ofNullable(project.getTitle())
                .filter(t -> !t.isBlank()).orElse("un projet");

        NotificationMessage notification = NotificationMessage.newOffer(
                saved.getId(),
                projectTitle,
                freelancerName,
                saved.getPrice()
        );

        messagingTemplate.convertAndSend("/topic/client-1-notifications", notification);

        return saved;
    }
}