package com.ticketing.repository;

import com.ticketing.model.Ticket;
import com.ticketing.model.TicketStatus;
import java.util.*;
import java.util.stream.Collectors;

public class TicketRepository {

    private final Map<String, Ticket> ticketStore;

    public TicketRepository(){
        this.ticketStore = new HashMap<>();
    }

    public Ticket save(Ticket ticket){
        if (ticket == null){
            throw new IllegalArgumentException("Ticket cannot be null");
        }
        ticketStore.put(ticket.getTicketId(), ticket);
        return ticket;
    }

    public Optional<Ticket> findById(String ticketId){
        return Optional.ofNullable(ticketStore.get(ticketId));
    }

    public List<Ticket> findAll(){
        return new ArrayList<>(ticketStore.values());
    }

    public List<Ticket> findByStatus(TicketStatus status){
        return ticketStore.values()
                .stream()
                .filter(ticket -> ticket.getStatus()==status)
                .collect(Collectors.toList());
    }

    public List<Ticket> findByAssignee(String assingnee){
        return ticketStore.values()
                .stream().filter(ticket -> assingnee.equals(ticket.getAssignedTo()))
                .collect(Collectors.toList());
    }

    public boolean deletedById(String ticketId){
        return ticketStore.remove(ticketId)!=null;
    }

    public boolean existsById(String ticketId){
        return ticketStore.containsKey(ticketId);
    }

    public int count(){
        return ticketStore.size();
    }

    public void clear(){
        ticketStore.clear();
    }
}
