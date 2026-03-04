package com.esprit.ticketservice.services;

import com.esprit.ticketservice.dto.TicketResponseRequestDTO;
import com.esprit.ticketservice.dto.TicketResponseResponseDTO;

import java.util.List;
import java.util.Optional;

public interface TicketResponseService {

    List<TicketResponseResponseDTO> getAllResponses();

    Optional<TicketResponseResponseDTO> getResponseById(Long id);

    TicketResponseResponseDTO createResponse(TicketResponseRequestDTO dto);

    TicketResponseResponseDTO updateResponse(Long id, TicketResponseRequestDTO dto);

    void deleteResponse(Long id);

    List<TicketResponseResponseDTO> getResponsesByTicketId(Long ticketId);
}
