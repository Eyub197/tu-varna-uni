public interface TicketManager {
    void generateTickets(int numberTickets);

    void processNextTicket();

    void updateTicket(int ticketId, String description);

    void removeTicket(int ticketId);
}
