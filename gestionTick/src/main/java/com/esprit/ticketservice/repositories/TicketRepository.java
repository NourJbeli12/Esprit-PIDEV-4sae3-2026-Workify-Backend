package com.esprit.ticketservice.repositories;

import com.esprit.ticketservice.entities.Ticket;
import com.esprit.ticketservice.enums.Priority;
import com.esprit.ticketservice.enums.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByUserId(Long userId);

    List<Ticket> findByStatus(TicketStatus status);

    List<Ticket> findByPriority(Priority priority);
}
