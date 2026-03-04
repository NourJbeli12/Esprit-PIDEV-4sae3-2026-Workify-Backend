package com.esprit.ticketservice.services.impl;

import com.esprit.ticketservice.dto.TicketRequestDTO;
import com.esprit.ticketservice.dto.TicketResponseDTO;
import com.esprit.ticketservice.entities.Ticket;
import com.esprit.ticketservice.mappers.TicketMapper;
import com.esprit.ticketservice.repositories.TicketRepository;
import com.esprit.ticketservice.services.TicketService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final TicketMapper ticketMapper;

    @Override
    @Transactional(readOnly = true)
    public List<TicketResponseDTO> getAllTickets() {
        return ticketRepository.findAll()
                .stream()
                .map(ticketMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TicketResponseDTO> getTicketById(Long id) {
        return ticketRepository.findById(id)
                .map(ticketMapper::toDto);
    }

    @Override
    public TicketResponseDTO createTicket(TicketRequestDTO dto) {
        Ticket ticket = ticketMapper.toEntity(dto);
        Ticket saved = ticketRepository.save(ticket);
        return ticketMapper.toDto(saved);
    }

    @Override
    public TicketResponseDTO updateTicket(Long id, TicketRequestDTO dto) {
        Ticket existing = ticketRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Ticket not found with id: " + id));
        ticketMapper.updateEntityFromDto(dto, existing);
        Ticket updated = ticketRepository.save(existing);
        return ticketMapper.toDto(updated);
    }

    @Override
    public void deleteTicket(Long id) {
        if (!ticketRepository.existsById(id)) {
            throw new EntityNotFoundException("Ticket not found with id: " + id);
        }
        ticketRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketResponseDTO> getTicketsByUserId(Long userId) {
        return ticketRepository.findByUserId(userId)
                .stream()
                .map(ticketMapper::toDto)
                .collect(Collectors.toList());
    }
}
