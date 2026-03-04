package com.esprit.ticketservice.dto;

import com.esprit.ticketservice.enums.Priority;
import com.esprit.ticketservice.enums.TicketStatus;
import lombok.Data;

import java.util.List;

/**
 * DTO for outgoing Ticket data returned to clients.
 */
@Data
public class TicketResponseDTO {

    private Long id;
    private String subject;
    private String description;
    private Priority priority;
    private TicketStatus status;
    private Long userId;
    private List<TicketResponseResponseDTO> responses;
}
