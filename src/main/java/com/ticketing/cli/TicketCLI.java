package com.ticketing.cli;

import com.ticketing.exception.*;
import com.ticketing.model.*;
import com.ticketing.repository.*;
import com.ticketing.service.*;
import java.util.Scanner;

public class TicketCLI {
    private final TicketService service;
    private final Scanner scanner;

    public TicketCLI(){
        this.service  = new TicketService(new TicketRepository());
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("**********************************");
        System.out.println("* IT Ticketing Management System *");
        System.out.println("**********************************");

        while (true){
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            try{
                switch (choice){
                    case 1 -> createTicket();
                    case 2 -> viewAllTicket();
                    case 3 -> viewTicketById();
                    case 4 -> updateTicketStatus();
                    case 5 -> assignTicket();
                    case 6 -> updateTicketPriority();
                    case 7 -> deleteTicket();
                    case 8 -> viewTicketsByStatus();
                    case 0 -> {
                        System.out.println("*** Thank you ***");
                        return;
                    }
                    default -> System.out.println(" X Invaild choice.");
                }
            }catch(Exception e){
                System.out.println("-Error: "+ e.getMessage());
            }
            System.out.println();
        }
    }

    private void displayMenu() {
        System.out.println("\n********* MENU ***********");
        System.out.println("1. Create New Ticket");
        System.out.println("2. View All Tickets");
        System.out.println("3. Update Ticket by ID");
        System.out.println("4. Update Ticket Status");
        System.out.println("5. Assign Ticket");
        System.out.println("6. Update Ticket Priority");
        System.out.println("7. Delete Ticket");
        System.out.println("8. View Tickets by Status");
        System.out.println("0. Exit");
        System.out.println("********* MENU ***********");
    }

    private void  createTicket(){
        System.out.println("\n********Create New Ticket*********");
        String title = getStringInput("Enter Title: ");
        String description = getStringInput("Enter Description: ");
        TicketPriority priority = selectPriority();
        Ticket ticket = service.createTicket(title,description,priority);
        System.out.println("--Ticket Created Successfully!");
        System.out.println(ticket);
    }

    private void viewAllTicket(){
        System.out.println("\n*****All Tickets ******");
        var tickets = service.getAllTickets();
        if(tickets.isEmpty()){
            System.out.println("No Tickets found");
        }else{
            tickets.forEach(System.out::println);
            System.out.println("\nTotal: "+tickets.size()+" tickets");
        }
    }

    private void viewTicketById(){
        String ticketId = getStringInput("Enter ticket ID: ");
        try {
            Ticket ticket = service.getTicketById(ticketId);
            System.out.println("\n"+ticket);
        } catch (TicketNotFoundException e) {
            System.out.println("\n"+ e.getMessage());
        }
    }

    private void updateTicketStatus(){
        String ticketId = getStringInput("Enter Ticket ID: ");
        TicketStatus newStatus = selectStatus();
        try{
            service.transitionStatus(ticketId,newStatus);
            System.out.println("--Status Update Successfully!");
        }catch (InvalidStatusTransitionException | TicketNotFoundException e){
            System.out.println("\n"+e.getMessage());
        }
    }

    private void assignTicket(){
        String ticketId = getStringInput("Enter ticket ID: ");
        String assignee = getStringInput("Enter assignee email: ");
        try{
            service.assignTicket(ticketId, assignee);
            System.out.println("--Ticket assigned successfully");
        }catch (TicketNotFoundException e){
            System.out.println("\n"+ e.getMessage());
        }
    }

    private void updateTicketPriority(){
        String ticketId = getStringInput("Enter Ticket ID: ");
        TicketPriority priority = selectPriority();

        try{
            service.updatePriority(ticketId,priority);
            System.out.println("--Ticket priority updated Sucessfully");
        }catch (TicketNotFoundException e){
            System.out.println("\n"+e.getMessage());
        }
    }

    private void deleteTicket(){
        String ticketId = getStringInput("Enter Ticket ID: ");
        String confirm = getStringInput("Are you sure? yes/no: ");

        if(confirm.equalsIgnoreCase("yes")){
            try{
                service.deleteTicket(ticketId);
                System.out.println("--Ticket Deleted Successfully");
            }catch (TicketNotFoundException e){
                System.out.println("\n"+ e.getMessage());
            }
        }else {
            System.out.println("Deletion Cancelled");
        }
    }

    private void viewTicketsByStatus(){
        TicketStatus status = selectStatus();
        var ticket = service.getTicketsByStatus(status);
        System.out.println("\n****Ticket with "+status+" are*****");
        if (ticket.isEmpty()){
            System.out.println("No ticket found");
        }else {
            ticket.forEach((System.out::println));
            System.out.println("\nTotal: "+ticket.size()+" tickets");
        }
    }

    private TicketPriority selectPriority(){
        System.out.println("Select Priority: ");
        System.out.println("1. LOW");
        System.out.println("2. MEDIUM");
        System.out.println("3. HIGH");
        System.out.println("4. CRITICAL");
        int choice = getIntInput("Enter choice (1-4): ");
        return switch (choice){
            case 1 -> TicketPriority.LOW;
            case 2 -> TicketPriority.MEDIUM;
            case 3 -> TicketPriority.HIGH;
            case 4 -> TicketPriority.CRITICAL;
            default -> {
                System.out.println("Invalid choice. Set default Medium");
                yield TicketPriority.MEDIUM;
            }
        };
    }

    private TicketStatus selectStatus(){
        System.out.println("***Select Status***");
        System.out.println("1. OPEN");
        System.out.println("2. IN PROGRESS");
        System.out.println("3. RESOLVED");
        System.out.println("4. CLOSED");
        System.out.println("5. CANCELLED");
        int choice = getIntInput("Enter choice (1-5): ");
        return switch (choice){
            case 1 ->TicketStatus.OPEN;
            case 2 ->TicketStatus.IN_PROGRESS;
            case 3 ->TicketStatus.RESOLVED;
            case 4 ->TicketStatus.CLOSED;
            case 5 ->TicketStatus.CANCELLED;
            default -> {
                System.out.println("Invalid choice. default OPEN will be set");
                yield TicketStatus.OPEN;
            }
        };
    }

    private String getStringInput(String prompt){
        System.out.println(prompt);
        return scanner.nextLine().trim();
    }

    private int getIntInput(String prompt){
        while(true){
            try{
                System.out.println(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            }catch (NumberFormatException e){
                System.out.println("--Invalid input. Please Enter a Number.");
            }
        }
    }

    public static void main(String[] args){
        new TicketCLI().start();
    }
}
