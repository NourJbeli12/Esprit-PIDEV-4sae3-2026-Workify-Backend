package com.esprit.ticketservice.mappers;

import com.esprit.ticketservice.dto.TicketRequestDTO;
import com.esprit.ticketservice.dto.TicketResponseDTO;
import com.esprit.ticketservice.entities.Ticket;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {
        TicketResponseMapper.class }, nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TicketMapper {

    /**
     * Convert TicketRequestDTO → Ticket entity.
     * The 'responses' list is ignored on input (managed separately).
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "responses", ignore = true)
    Ticket toEntity(TicketRequestDTO dto);

    /**
     * Convert Ticket entity → TicketResponseDTO.
     * Maps the nested responses list using TicketResponseMapper.
     */
    TicketResponseDTO toDto(Ticket ticket);

    /**
     * Merge updated fields from TicketRequestDTO into an existing Ticket entity.
     * Used for PUT (update) operations.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "responses", ignore = true)
    void updateEntityFromDto(TicketRequestDTO dto, @MappingTarget Ticket ticket);
}
