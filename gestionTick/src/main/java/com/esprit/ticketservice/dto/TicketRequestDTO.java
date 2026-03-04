package com.esprit.ticketservice.dto;

import com.esprit.ticketservice.enums.Priority;
import com.esprit.ticketservice.enums.TicketStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * DTO for incoming Ticket creation/update requests.
 */
@Data
public class TicketRequestDTO {

    @NotBlank(message = "Subject is required")
    private String subject;

    private String description;

    @NotNull(message = "Priority is required")
    private Priority priority;

    @NotNull(message = "Status is required")
    private TicketStatus status;

    private Long userId;
}
