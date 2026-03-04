package com.esprit.ticketservice.dto;

import com.esprit.ticketservice.enums.StatusAfterResolution;
import lombok.Data;

import java.time.LocalDate;

/**
 * DTO for outgoing TicketResponse data returned to clients.
 */
@Data
public class TicketResponseResponseDTO {

    private Long id;
    private String message;
    private LocalDate responseDate;
    private StatusAfterResolution statusAfterResolution;
    private Long requestId;
    private Long ticketId;
}
