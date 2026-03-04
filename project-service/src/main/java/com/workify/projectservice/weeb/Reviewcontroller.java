package com.workify.projectservice.weeb;

import com.workify.projectservice.domains.*;
import com.workify.projectservice.repositories.FreelancerRepository;
import com.workify.projectservice.repositories.OfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class Reviewcontroller {

    private final OfferRepository      offerRepository;
    private final FreelancerRepository freelancerRepository;

    @PostMapping("/offer/{offerId}")
    public ResponseEntity<?> submitReview(
            @PathVariable Long offerId,
            @RequestBody ReviewRequest request) {

        Offer offer = offerRepository.findById(offerId)
                .orElseThrow(() -> new RuntimeException("Offer not found"));

        if (offer.getStatus() != OfferStatus.ACCEPTED)
            return ResponseEntity.badRequest().body("Review only allowed on ACCEPTED offers");

        if (offer.getRating() != null)
            return ResponseEntity.badRequest().body("This offer has already been reviewed");

        if (request.getRating() == null || request.getRating() < 1 || request.getRating() > 5)
            return ResponseEntity.badRequest().body("Rating must be between 1 and 5");

        offer.setRating(request.getRating());
        offer.setReviewComment(request.getComment());
        offer.setReviewedAt(LocalDateTime.now());
        offerRepository.save(offer);

        updateFreelancerAverageRating(offer.getFreelancer());

        return ResponseEntity.ok(offer);
    }

    @PostMapping("/offer/{offerId}/reply")
    public ResponseEntity<?> submitReply(
            @PathVariable Long offerId,
            @RequestBody FreelancerReplyRequest request) {

        Offer offer = offerRepository.findById(offerId)
                .orElseThrow(() -> new RuntimeException("Offer not found"));

        if (offer.getRating() == null)
            return ResponseEntity.badRequest().body("Cannot reply before a review is submitted");

        if (offer.getFreelancerReply() != null)
            return ResponseEntity.badRequest().body("Already replied to this review");

        offer.setFreelancerReply(request.getReply());
        offer.setFreelancerRepliedAt(LocalDateTime.now());
        offerRepository.save(offer);

        return ResponseEntity.ok(offer);
    }

    @GetMapping("/freelancer/{freelancerId}")
    public ResponseEntity<List<Offer>> getFreelancerReviews(
            @PathVariable Long freelancerId) {
        return ResponseEntity.ok(
                offerRepository.findByFreelancerIdAndRatingIsNotNull(freelancerId)
        );
    }

    private void updateFreelancerAverageRating(Freelancer freelancer) {
        if (freelancer == null) return;

        List<Offer> reviewedOffers = offerRepository
                .findByFreelancerIdAndRatingIsNotNull(freelancer.getId());

        if (reviewedOffers.isEmpty()) return;

        double average = reviewedOffers.stream()
                .mapToInt(Offer::getRating)
                .average()
                .orElse(0.0);

        freelancer.setNoteMoyenne(Math.round(average * 10.0) / 10.0);
        freelancerRepository.save(freelancer);
    }
}