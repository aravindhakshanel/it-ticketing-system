package com.ticketing;

import com.ticketing.model.*;
import com.ticketing.exception.*;
import com.ticketing.repository.*;
import com.ticketing.service.*;

public class Main {

    public static void main(String[] args){
        // Initialize repository and service
        TicketRepository repository = new TicketRepository();
        TicketService service = new TicketService(repository);

        System.out.println("=== IT Ticketing System Demo ===\n");

        // 1. Create tickets
        System.out.println("1. Creating tickets...");
        Ticket ticket1 = service.createTicket(
                "Cannot access email",
                "User unable to login to email system",
                TicketPriority.HIGH
        );
        System.out.println("Created: " + ticket1);

        Ticket ticket2 = service.createTicket(
                "Printer not working",
                "Office printer on 3rd floor not responding",
                TicketPriority.MEDIUM
        );
        System.out.println("Created: " + ticket2);

        Ticket ticket3 = service.createTicket(
                "Software installation request",
                "Need Adobe Photoshop installed",
                TicketPriority.LOW
        );
        System.out.println("Created: " + ticket3 + "\n");

        // 2. Assign tickets
        System.out.println("2. Assigning tickets...");
        service.assignTicket(ticket1.getTicketId(), "john.doe@company.com");
        service.assignTicket(ticket2.getTicketId(), "jane.smith@company.com");
        System.out.println("Tickets assigned\n");

        // 3. Valid status transitions
        System.out.println("3. Testing valid status transitions...");
        service.transitionStatus(ticket1.getTicketId(), TicketStatus.IN_PROGRESS);
        System.out.println("Ticket1: OPEN -> IN_PROGRESS ✓");

        service.transitionStatus(ticket1.getTicketId(), TicketStatus.RESOLVED);
        System.out.println("Ticket1: IN_PROGRESS -> RESOLVED ✓");

        service.transitionStatus(ticket1.getTicketId(), TicketStatus.CLOSED);
        System.out.println("Ticket1: RESOLVED -> CLOSED ✓\n");

        // 4. Test invalid transition (this should fail)
        System.out.println("4. Testing invalid status transition...");
        try {
            service.transitionStatus(ticket1.getTicketId(), TicketStatus.OPEN);
            System.out.println("ERROR: Should have thrown exception!");
        } catch (InvalidStatusTransitionException e) {
            System.out.println("✓ Caught expected exception: " + e.getMessage() + "\n");
        }

        // 5. Get tickets by status
        System.out.println("5. Querying tickets by status...");
        System.out.println("Open tickets: " + service.getTicketsByStatus(TicketStatus.OPEN).size());
        System.out.println("Closed tickets: " + service.getTicketsByStatus(TicketStatus.CLOSED).size() + "\n");

        // 6. Update ticket
        System.out.println("6. Updating ticket...");
        service.updatePriority(ticket2.getTicketId(), TicketPriority.CRITICAL);
        Ticket updated = service.getTicketById(ticket2.getTicketId());
        System.out.println("Updated priority: " + updated.getPriority() + "\n");

        // 7. Test ticket not found
        System.out.println("7. Testing ticket not found...");
        try {
            service.getTicketById("INVALID-ID");
            System.out.println("ERROR: Should have thrown exception!");
        } catch (TicketNotFoundException e) {
            System.out.println("✓ Caught expected exception: " + e.getMessage() + "\n");
        }

        // 8. Display all tickets
        System.out.println("8. All tickets in system:");
        service.getAllTickets().forEach(System.out::println);

        System.out.println("\n=== Demo Complete ===");
        System.out.println("Total tickets: " + service.getTicketCount());
    }


}
