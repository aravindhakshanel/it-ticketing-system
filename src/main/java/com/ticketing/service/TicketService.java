package com.ticketing.service;

import com.ticketing.model.*;
import com.ticketing.repository.*;
import com.ticketing.exception.*;
import java.util.*;

public class TicketService {

    private final TicketRepository repository;

    //Ticket State Graph
    private static final Map<TicketStatus, Set<TicketStatus>> VALID_TRANSITIONS = Map.of(
            TicketStatus.OPEN, Set.of(TicketStatus.IN_PROGRESS, TicketStatus.CANCELLED),
            TicketStatus.IN_PROGRESS, Set.of(TicketStatus.RESOLVED, TicketStatus.OPEN, TicketStatus.CANCELLED),
            TicketStatus.RESOLVED, Set.of(TicketStatus.CLOSED, TicketStatus.OPEN),
            TicketStatus.CLOSED, Set.of(),
            TicketStatus.CANCELLED, Set.of()
    );

    public TicketService(TicketRepository repository){
        this.repository = repository;
    }

    //Create Ticket
    public Ticket createTicket(String title, String description, TicketPriority priority){
        validateTicketData(title, description, priority);

        Ticket ticket = new Ticket(title, description, priority);
        return repository.save(ticket);
    }

    public Ticket getTicketById(String ticketId){
        return repository.findById(ticketId).orElseThrow(()-> new TicketNotFoundException(ticketId));
    }

    public List<Ticket> getAllTickets(){
        return repository.findAll();
    }

    public List<Ticket> getTicketsByStatus(TicketStatus status){
        return repository.findByStatus(status);
    }

    public List<Ticket> getTicketByAssignee(String assignee){
        if(assignee == null || assignee.trim().isEmpty()){
            throw new InvalidTicketDataException("Assignee cannot be empty");
        }
        return repository.findByAssignee(assignee);
    }

    public Ticket updateTitle(String ticketId, String newTitle){
        if (newTitle == null || newTitle.trim().isEmpty()){
            throw new InvalidTicketDataException("Title cannot be empty");
        }
        Ticket ticket = getTicketById(ticketId);
        ticket.setTitle(newTitle);
        return repository.save(ticket);
    }

    public Ticket updateDescription(String ticketId, String newDescription){
        Ticket ticket = getTicketById(ticketId);
        ticket.setDescription(newDescription);
        return repository.save(ticket);
    }

    public Ticket updatePriority(String ticketId, TicketPriority newPriority){
        if(newPriority == null){
            throw new InvalidTicketDataException("Priority cannot be null");
        }
        Ticket ticket = getTicketById(ticketId);
        ticket.setPriority(newPriority);
        return repository.save(ticket);
    }

    public Ticket assignTicket(String ticketId, String assignee){
        if(assignee == null || assignee.trim().isEmpty()){
            throw new InvalidTicketDataException("Assignee cannot be empty");
        }

        Ticket ticket = getTicketById(ticketId);
        ticket.setAssignedTo(assignee);
        return repository.save(ticket);
    }

    public  Ticket transitionStatus(String ticketId, TicketStatus newStatus){
        if(newStatus==null){
            throw new InvalidTicketDataException("Status cannot be null");
        }
        Ticket ticket = getTicketById(ticketId);
        TicketStatus currentStaus = ticket.getStatus();
        if(!isValidTransition(currentStaus,newStatus)){
            throw new InvalidStatusTransitionException(currentStaus,newStatus);
        }

        ticket.setStatus(newStatus);
        return repository.save(ticket);
    }

    public boolean isValidTransition(TicketStatus from, TicketStatus to){
        Set<TicketStatus> allowedTransitions = VALID_TRANSITIONS.get(from);
        return allowedTransitions !=null && allowedTransitions.contains(to);
    }

    public boolean deleteTicket(String ticketId){
        if(!repository.existsById(ticketId)){
            throw new TicketNotFoundException(ticketId);
        }
        return repository.deletedById(ticketId);
    }

    public int getTicketCount(){
        return repository.count();
    }

    private void validateTicketData(String title, String Description, TicketPriority priority){
        if(title == null || title.trim().isEmpty()){
            throw new InvalidTicketDataException("Title cannot be empty");
        }
        if (priority==null){
            throw new InvalidTicketDataException(("Priority cannot be null"));
        }
    }

}
