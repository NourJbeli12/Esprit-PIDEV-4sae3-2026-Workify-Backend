package com.esprit.ticketservice.entities;

import com.esprit.ticketservice.enums.StatusAfterResolution;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "ticket_responses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Message is required")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    @Column(name = "response_date")
    private LocalDate responseDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_after_resolution")
    private StatusAfterResolution statusAfterResolution;

    /**
     * Microservice Isolation: Request is managed by a separate service.
     * We store only the requestId reference instead of a JPA relationship.
     */
    @Column(name = "request_id")
    private Long requestId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id", nullable = false)
    @NotNull(message = "Ticket is required")
    private Ticket ticket;
}
