package com.esprit.ticketservice.dto;

import com.esprit.ticketservice.enums.StatusAfterResolution;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

/**
 * DTO for incoming TicketResponse creation/update requests.
 */
@Data
public class TicketResponseRequestDTO {

    @NotBlank(message = "Message is required")
    private String message;

    private LocalDate responseDate;

    private StatusAfterResolution statusAfterResolution;

    private Long requestId;

    @NotNull(message = "Ticket ID is required")
    private Long ticketId;
}
