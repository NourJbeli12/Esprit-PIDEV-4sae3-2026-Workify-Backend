package com.esprit.ticketservice.controllers;

import com.esprit.ticketservice.dto.TicketResponseRequestDTO;
import com.esprit.ticketservice.dto.TicketResponseResponseDTO;
import com.esprit.ticketservice.services.TicketResponseService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-responses")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TicketResponseController {

    private final TicketResponseService ticketResponseService;

    /**
     * GET /api/ticket-responses
     * Retrieve all ticket responses.
     */
    @GetMapping
    public ResponseEntity<List<TicketResponseResponseDTO>> getAllResponses() {
        return ResponseEntity.ok(ticketResponseService.getAllResponses());
    }

    /**
     * GET /api/ticket-responses/{id}
     * Retrieve a ticket response by its ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseResponseDTO> getResponseById(@PathVariable Long id) {
        return ticketResponseService.getResponseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/ticket-responses/ticket/{ticketId}
     * Retrieve all responses for a specific ticket.
     */
    @GetMapping("/ticket/{ticketId}")
    public ResponseEntity<List<TicketResponseResponseDTO>> getResponsesByTicketId(@PathVariable Long ticketId) {
        return ResponseEntity.ok(ticketResponseService.getResponsesByTicketId(ticketId));
    }

    /**
     * POST /api/ticket-responses
     * Create a new ticket response.
     */
    @PostMapping
    public ResponseEntity<TicketResponseResponseDTO> createResponse(
            @Valid @RequestBody TicketResponseRequestDTO dto) {
        try {
            TicketResponseResponseDTO created = ticketResponseService.createResponse(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * PUT /api/ticket-responses/{id}
     * Update an existing ticket response.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TicketResponseResponseDTO> updateResponse(
            @PathVariable Long id,
            @Valid @RequestBody TicketResponseRequestDTO dto) {
        try {
            TicketResponseResponseDTO updated = ticketResponseService.updateResponse(id, dto);
            return ResponseEntity.ok(updated);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/ticket-responses/{id}
     * Delete a ticket response by its ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResponse(@PathVariable Long id) {
        try {
            ticketResponseService.deleteResponse(id);
            return ResponseEntity.noContent().build();
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
