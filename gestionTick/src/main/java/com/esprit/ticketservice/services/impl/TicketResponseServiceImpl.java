package com.esprit.ticketservice.services.impl;

import com.esprit.ticketservice.dto.TicketResponseRequestDTO;
import com.esprit.ticketservice.dto.TicketResponseResponseDTO;
import com.esprit.ticketservice.entities.Ticket;
import com.esprit.ticketservice.entities.TicketResponse;
import com.esprit.ticketservice.mappers.TicketResponseMapper;
import com.esprit.ticketservice.repositories.TicketRepository;
import com.esprit.ticketservice.repositories.TicketResponseRepository;
import com.esprit.ticketservice.services.TicketResponseService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TicketResponseServiceImpl implements TicketResponseService {

    private final TicketResponseRepository ticketResponseRepository;
    private final TicketRepository ticketRepository;
    private final TicketResponseMapper ticketResponseMapper;

    @Override
    @Transactional(readOnly = true)
    public List<TicketResponseResponseDTO> getAllResponses() {
        return ticketResponseRepository.findAll()
                .stream()
                .map(ticketResponseMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TicketResponseResponseDTO> getResponseById(Long id) {
        return ticketResponseRepository.findById(id)
                .map(ticketResponseMapper::toDto);
    }

    @Override
    public TicketResponseResponseDTO createResponse(TicketResponseRequestDTO dto) {
        // Resolve the Ticket entity from the ticketId in the DTO
        Ticket ticket = ticketRepository.findById(dto.getTicketId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Ticket not found with id: " + dto.getTicketId()));

        TicketResponse response = ticketResponseMapper.toEntity(dto);
        response.setTicket(ticket);

        // Auto-set response date if not provided
        if (response.getResponseDate() == null) {
            response.setResponseDate(LocalDate.now());
        }

        TicketResponse saved = ticketResponseRepository.save(response);
        return ticketResponseMapper.toDto(saved);
    }

    @Override
    public TicketResponseResponseDTO updateResponse(Long id, TicketResponseRequestDTO dto) {
        TicketResponse existing = ticketResponseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("TicketResponse not found with id: " + id));

        ticketResponseMapper.updateEntityFromDto(dto, existing);
        TicketResponse updated = ticketResponseRepository.save(existing);
        return ticketResponseMapper.toDto(updated);
    }

    @Override
    public void deleteResponse(Long id) {
        if (!ticketResponseRepository.existsById(id)) {
            throw new EntityNotFoundException("TicketResponse not found with id: " + id);
        }
        ticketResponseRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketResponseResponseDTO> getResponsesByTicketId(Long ticketId) {
        return ticketResponseRepository.findByTicketId(ticketId)
                .stream()
                .map(ticketResponseMapper::toDto)
                .collect(Collectors.toList());
    }
}
