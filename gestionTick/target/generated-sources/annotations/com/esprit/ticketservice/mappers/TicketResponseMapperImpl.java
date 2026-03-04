package com.esprit.ticketservice.mappers;

import com.esprit.ticketservice.dto.TicketResponseRequestDTO;
import com.esprit.ticketservice.dto.TicketResponseResponseDTO;
import com.esprit.ticketservice.entities.Ticket;
import com.esprit.ticketservice.entities.TicketResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-18T23:00:20+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.4.1 (Oracle Corporation)"
)
@Component
public class TicketResponseMapperImpl implements TicketResponseMapper {

    @Override
    public TicketResponse toEntity(TicketResponseRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TicketResponse ticketResponse = new TicketResponse();

        ticketResponse.setMessage( dto.getMessage() );
        ticketResponse.setResponseDate( dto.getResponseDate() );
        ticketResponse.setStatusAfterResolution( dto.getStatusAfterResolution() );
        ticketResponse.setRequestId( dto.getRequestId() );

        return ticketResponse;
    }

    @Override
    public TicketResponseResponseDTO toDto(TicketResponse ticketResponse) {
        if ( ticketResponse == null ) {
            return null;
        }

        TicketResponseResponseDTO ticketResponseResponseDTO = new TicketResponseResponseDTO();

        ticketResponseResponseDTO.setTicketId( ticketResponseTicketId( ticketResponse ) );
        ticketResponseResponseDTO.setId( ticketResponse.getId() );
        ticketResponseResponseDTO.setMessage( ticketResponse.getMessage() );
        ticketResponseResponseDTO.setResponseDate( ticketResponse.getResponseDate() );
        ticketResponseResponseDTO.setStatusAfterResolution( ticketResponse.getStatusAfterResolution() );
        ticketResponseResponseDTO.setRequestId( ticketResponse.getRequestId() );

        return ticketResponseResponseDTO;
    }

    @Override
    public void updateEntityFromDto(TicketResponseRequestDTO dto, TicketResponse ticketResponse) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getMessage() != null ) {
            ticketResponse.setMessage( dto.getMessage() );
        }
        if ( dto.getResponseDate() != null ) {
            ticketResponse.setResponseDate( dto.getResponseDate() );
        }
        if ( dto.getStatusAfterResolution() != null ) {
            ticketResponse.setStatusAfterResolution( dto.getStatusAfterResolution() );
        }
        if ( dto.getRequestId() != null ) {
            ticketResponse.setRequestId( dto.getRequestId() );
        }
    }

    private Long ticketResponseTicketId(TicketResponse ticketResponse) {
        if ( ticketResponse == null ) {
            return null;
        }
        Ticket ticket = ticketResponse.getTicket();
        if ( ticket == null ) {
            return null;
        }
        Long id = ticket.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
