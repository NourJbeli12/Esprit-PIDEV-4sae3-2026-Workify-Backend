package com.esprit.ticketservice.mappers;

import com.esprit.ticketservice.dto.TicketResponseRequestDTO;
import com.esprit.ticketservice.dto.TicketResponseResponseDTO;
import com.esprit.ticketservice.entities.TicketResponse;
import org.mapstruct.*;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TicketResponseMapper {

    /**
     * Convert TicketResponseRequestDTO → TicketResponse entity.
     * The 'ticket' association is set manually in the service layer using ticketId.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "ticket", ignore = true)
    TicketResponse toEntity(TicketResponseRequestDTO dto);

    /**
     * Convert TicketResponse entity → TicketResponseResponseDTO.
     * Maps ticket.id → ticketId.
     */
    @Mapping(source = "ticket.id", target = "ticketId")
    TicketResponseResponseDTO toDto(TicketResponse ticketResponse);

    /**
     * Merge updated fields from TicketResponseRequestDTO into an existing entity.
     * Used for PUT (update) operations.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "ticket", ignore = true)
    void updateEntityFromDto(TicketResponseRequestDTO dto, @MappingTarget TicketResponse ticketResponse);
}
