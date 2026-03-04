package com.esprit.ticketservice.services;

import com.esprit.ticketservice.dto.TicketRequestDTO;
import com.esprit.ticketservice.dto.TicketResponseDTO;

import java.util.List;
import java.util.Optional;

public interface TicketService {

    List<TicketResponseDTO> getAllTickets();

    Optional<TicketResponseDTO> getTicketById(Long id);

    TicketResponseDTO createTicket(TicketRequestDTO dto);

    TicketResponseDTO updateTicket(Long id, TicketRequestDTO dto);

    void deleteTicket(Long id);

    List<TicketResponseDTO> getTicketsByUserId(Long userId);
}
