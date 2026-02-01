package com.ticketing.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private final String ticketId;
    private String title;
    private String description;
    private TicketStatus status;
    private TicketPriority priority;
    private String assignedTo;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Ticket(String title, String description, TicketPriority priority){
        this.ticketId = generateTicketId();
        this.title = title;
        this.description = description;
        this.status = TicketStatus.OPEN;
        this.priority = priority;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    private String generateTicketId(){
        String vvid = UUID.randomUUID().toString().substring(0,8);
        return "TKT-"+vvid.toUpperCase();
    }

    public String getTicketId() { return ticketId;}
    public String getTitle() {return title; }
    public String getDescription() { return description; }
    public TicketStatus getStatus() {return status; }
    public TicketPriority getPriority() {return priority;}
    public String getAssignedTo() {return assignedTo;}
    public LocalDateTime getCreatedAt() {return createdAt;}
    public LocalDateTime getUpdatedAt() {return updatedAt; }

    public void setTitle(String title) {
        if(title==null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
        this.updatedAt = LocalDateTime.now();
    }

    public void setDescription(String description){
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }

    public void setPriority(TicketPriority priority){
        if(priority== null){
            throw new IllegalArgumentException("Priority cannot be null");
        }
        this.priority = priority;
        this.updatedAt = LocalDateTime.now();
    }

    public void setAssignedTo(String assignedTo){
        this.assignedTo = assignedTo;
        this.updatedAt = LocalDateTime.now();
    }

    public void  setStatus(TicketStatus status){
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    @Override
    public String toString(){
        return String.format("Ticket[ID=%s, Title=%s, Status=%s, Priority=%s, Created=%s]",ticketId,title,status,priority,createdAt);
    }
}
