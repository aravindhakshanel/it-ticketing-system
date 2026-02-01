package com.ticketing.exception;

import com.ticketing.model.TicketStatus;

public class InvalidStatusTransitionException extends RuntimeException{

    public InvalidStatusTransitionException(TicketStatus from, TicketStatus to){
        super(String.format("Invalid status transition from %s to %s",from,to));
    }
}
