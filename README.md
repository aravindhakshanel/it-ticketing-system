# IT Ticketing System

A backend application demonstrating real-world software system workflows through an IT ticket management system. This project showcases clean code architecture, robust business logic, and professional software engineering practices.

## 🎯 Project Overview

This system manages IT support tickets with proper state management, validation, and CRUD operations. It demonstrates understanding of:
- Object-Oriented Programming principles
- Layered architecture (Model-Repository-Service)
- Business logic implementation
- Error handling and edge case management
- Clean, maintainable code design

## 🏗️ Architecture

The project follows a **three-layer architecture**:
```
┌─────────────────────────────────────┐
│         CLI Interface               │  (User Interaction)
├─────────────────────────────────────┤
│         Service Layer               │  (Business Logic)
├─────────────────────────────────────┤
│       Repository Layer              │  (Data Access)
├─────────────────────────────────────┤
│         Model Layer                 │  (Domain Entities)
└─────────────────────────────────────┘
```

### Layer Responsibilities

- **Model Layer**: Domain entities (Ticket, TicketStatus, TicketPriority)
- **Repository Layer**: Data storage and retrieval operations
- **Service Layer**: Business logic, validation, and state transitions
- **CLI Layer**: User interface for interacting with the system

## ✨ Features

### Core Functionality
- ✅ **Create Tickets**: Generate new support tickets with title, description, and priority
- ✅ **Read Tickets**: View individual tickets or list all tickets
- ✅ **Update Tickets**: Modify ticket details, status, priority, and assignments
- ✅ **Delete Tickets**: Remove tickets from the system
- ✅ **Assign Tickets**: Assign tickets to support staff

### Business Logic
- **Status Transitions**: Enforced workflow with validation
    - OPEN → IN_PROGRESS, CANCELLED
    - IN_PROGRESS → RESOLVED, OPEN, CANCELLED
    - RESOLVED → CLOSED, OPEN
    - CLOSED → (Terminal state)
    - CANCELLED → (Terminal state)

- **Priority Levels**: LOW, MEDIUM, HIGH, CRITICAL
- **Validation**: Input validation and error handling for all operations
- **Edge Case Handling**: Null checks, invalid transitions, non-existent tickets

## 📊 Valid Status Transitions
```
    OPEN
     ├─→ IN_PROGRESS
     │    ├─→ RESOLVED
     │    │    ├─→ CLOSED (final)
     │    │    └─→ OPEN
     │    ├─→ OPEN
     │    └─→ CANCELLED (final)
     └─→ CANCELLED (final)
```

## 🛠️ Technology Stack

- **Language**: Java 25
- **IDE**: IntelliJ IDEA
- **Architecture Pattern**: Layered Architecture
- **Data Storage**: In-memory (HashMap-based repository)

## 📁 Project Structure
```
it-ticketing-system/
├── src/
│   └── main/
│       └── java/
│           └── com/ticketing/
│               ├── model/
│               │   ├── Ticket.java
│               │   ├── TicketStatus.java
│               │   └── TicketPriority.java
│               ├── repository/
│               │   └── TicketRepository.java
│               ├── service/
│               │   └── TicketService.java
│               ├── exception/
│               │   ├── TicketNotFoundException.java
│               │   ├── InvalidStatusTransitionException.java
│               │   └── InvalidTicketDataException.java
│               ├── cli/
│               │   └── TicketCLI.java
│               └── Main.java
└── README.md
```

## 🚀 Getting Started

### Prerequisites
- Java JDK 11 or higher
- Git (for cloning the repository)

### Installation

1. Clone the repository
```bash
git clone https://github.com/yourusername/it-ticketing-system.git
cd it-ticketing-system
```

2. Compile the project
```bash
javac -d out src/main/java/com/ticketing/**/*.java
```

3. Run the demo application
```bash
java -cp out com.ticketing.Main
```

4. Run the CLI interface
```bash
java -cp out com.ticketing.cli.TicketCLI
```

### Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA
2. Wait for the IDE to index the project
3. Run `Main.java` for the demo
4. Run `TicketCLI.java` for the interactive interface

## 💻 Usage Examples

### Programmatic Usage
```java
// Initialize the system
TicketRepository repository = new TicketRepository();
TicketService service = new TicketService(repository);

// Create a ticket
Ticket ticket = service.createTicket(
    "Cannot access email",
    "User unable to login to email system",
    TicketPriority.HIGH
);

// Assign the ticket
service.assignTicket(ticket.getTicketId(), "support@company.com");

// Update status through valid transitions
service.transitionStatus(ticket.getTicketId(), TicketStatus.IN_PROGRESS);
service.transitionStatus(ticket.getTicketId(), TicketStatus.RESOLVED);
service.transitionStatus(ticket.getTicketId(), TicketStatus.CLOSED);

// Retrieve tickets
List<Ticket> openTickets = service.getTicketsByStatus(TicketStatus.OPEN);
Ticket specificTicket = service.getTicketById(ticket.getTicketId());
```

### CLI Interface
```
========== MENU ==========
1. Create New Ticket
2. View All Tickets
3. View Ticket by ID
4. Update Ticket Status
5. Assign Ticket
6. Update Ticket Priority
7. Delete Ticket
8. View Tickets by Status
0. Exit
==========================
```

## 🔍 Key Implementation Details

### 1. State Machine Implementation
The system implements a finite state machine for ticket status transitions with validation:
```java
private static final Map<TicketStatus, Set<TicketStatus>> VALID_TRANSITIONS = Map.of(
    TicketStatus.OPEN, Set.of(TicketStatus.IN_PROGRESS, TicketStatus.CANCELLED),
    TicketStatus.IN_PROGRESS, Set.of(TicketStatus.RESOLVED, TicketStatus.OPEN, TicketStatus.CANCELLED),
    // ... more transitions
);
```

### 2. Exception Handling
Custom exceptions for different error scenarios:
- `TicketNotFoundException`: When ticket ID doesn't exist
- `InvalidStatusTransitionException`: When status transition violates business rules
- `InvalidTicketDataException`: When input validation fails

### 3. Immutability
- Ticket IDs are final and auto-generated (UUID-based)
- Creation timestamp is immutable
- Update timestamp automatically maintained

### 4. Validation
- Title cannot be null or empty
- Priority must be specified
- Status transitions must follow business rules
- Assignee must be a valid non-empty string

## 🎓 Learning Outcomes

This project demonstrates understanding of:

1. **Software Design Principles**
    - Separation of Concerns
    - Single Responsibility Principle
    - Clean Code practices

2. **Data Structures**
    - HashMap for O(1) lookups
    - Streams for filtering and transforming collections
    - Optional for null-safe operations

3. **Business Logic**
    - State machines
    - Validation rules
    - Workflow enforcement

4. **Error Handling**
    - Custom exception hierarchies
    - Graceful error recovery
    - Input validation

## 🔮 Future Enhancements

Potential features for expansion:
- [ ] Database persistence (PostgreSQL/MySQL)
- [ ] REST API with Spring Boot
- [ ] User authentication and authorization
- [ ] Ticket comments and attachments
- [ ] Email notifications
- [ ] Audit trail/history tracking
- [ ] Search and filtering capabilities
- [ ] Dashboard and analytics
- [ ] SLA (Service Level Agreement) tracking

## 📝 License

This project is created for educational purposes.

## 👤 Author

**Aravindhakshan**
- GitHub: [aravindhakshanel](https://github.com/aravindhakshanel)

## 🙏 Acknowledgments

This project was developed as a learning exercise to understand:
- Real-world software workflows
- Professional code organization
- Business logic implementation
- Clean architecture principles

---

**Note**: This is a learning project demonstrating backend development concepts. It uses in-memory storage and is not production-ready.