package com.esprit.ticketservice.mappers;

import com.esprit.ticketservice.dto.TicketRequestDTO;
import com.esprit.ticketservice.dto.TicketResponseDTO;
import com.esprit.ticketservice.dto.TicketResponseResponseDTO;
import com.esprit.ticketservice.entities.Ticket;
import com.esprit.ticketservice.entities.TicketResponse;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-18T23:00:20+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.4.1 (Oracle Corporation)"
)
@Component
public class TicketMapperImpl implements TicketMapper {

    @Autowired
    private TicketResponseMapper ticketResponseMapper;

    @Override
    public Ticket toEntity(TicketRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Ticket ticket = new Ticket();

        ticket.setSubject( dto.getSubject() );
        ticket.setDescription( dto.getDescription() );
        ticket.setPriority( dto.getPriority() );
        ticket.setStatus( dto.getStatus() );
        ticket.setUserId( dto.getUserId() );

        return ticket;
    }

    @Override
    public TicketResponseDTO toDto(Ticket ticket) {
        if ( ticket == null ) {
            return null;
        }

        TicketResponseDTO ticketResponseDTO = new TicketResponseDTO();

        ticketResponseDTO.setId( ticket.getId() );
        ticketResponseDTO.setSubject( ticket.getSubject() );
        ticketResponseDTO.setDescription( ticket.getDescription() );
        ticketResponseDTO.setPriority( ticket.getPriority() );
        ticketResponseDTO.setStatus( ticket.getStatus() );
        ticketResponseDTO.setUserId( ticket.getUserId() );
        ticketResponseDTO.setResponses( ticketResponseListToTicketResponseResponseDTOList( ticket.getResponses() ) );

        return ticketResponseDTO;
    }

    @Override
    public void updateEntityFromDto(TicketRequestDTO dto, Ticket ticket) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getSubject() != null ) {
            ticket.setSubject( dto.getSubject() );
        }
        if ( dto.getDescription() != null ) {
            ticket.setDescription( dto.getDescription() );
        }
        if ( dto.getPriority() != null ) {
            ticket.setPriority( dto.getPriority() );
        }
        if ( dto.getStatus() != null ) {
            ticket.setStatus( dto.getStatus() );
        }
        if ( dto.getUserId() != null ) {
            ticket.setUserId( dto.getUserId() );
        }
    }

    protected List<TicketResponseResponseDTO> ticketResponseListToTicketResponseResponseDTOList(List<TicketResponse> list) {
        if ( list == null ) {
            return null;
        }

        List<TicketResponseResponseDTO> list1 = new ArrayList<TicketResponseResponseDTO>( list.size() );
        for ( TicketResponse ticketResponse : list ) {
            list1.add( ticketResponseMapper.toDto( ticketResponse ) );
        }

        return list1;
    }
}
