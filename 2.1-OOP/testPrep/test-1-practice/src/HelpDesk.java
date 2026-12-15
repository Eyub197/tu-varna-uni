import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;

public class HelpDesk implements TicketManager {
    private final String department;
    private Queue<Ticket> tickets;

    public HelpDesk(String department, int numberOfTickets) {
        this.department = department;
        tickets = new PriorityQueue<>();
        generateTickets(numberOfTickets);
    }

    public void addTicket(Ticket ticket) {
        if (ticket == null) {
            throw new InvalidTicketException("the object passing can not be null");
        }

        boolean exits = tickets.stream().anyMatch(ticket1 -> ticket1.getId() == ticket.getId());

        if (exits) throw new InvalidTicketException("this id already exits");

        tickets.add(ticket);
    }

    @Override
    public void generateTickets(int numberTickets) {
        if (numberTickets <= 0) throw new InvalidTicketException("We cant add negative or 0 amount of tickets");

        for (int ticket = 1; ticket <= numberTickets; ticket++) {
            tickets.add(new Ticket(ticket, "description", ticket + 1));
        }
    }

    @Override
    public void processNextTicket() {
        if (tickets.isEmpty()) throw new InvalidTicketException("There are no tickets");
        tickets.poll();
    }

    @Override
    public void updateTicket(int ticketId, String description) {
        Ticket foundTicket = null;

        for (Ticket ticket : tickets) {
            if (ticket.getId() == ticketId) {
                foundTicket = ticket;
                ticket.setDescription(description);
            }
        }

        if (foundTicket == null) {
            throw new InvalidTicketException("There is no ticket with this id");
        }
    }

    @Override
    public void removeTicket(int tickedId) {
//        boolean doesTicketExists = tickets.stream().anyMatch(ticket -> tickedId == ticket.getId());
//
//        if (!doesTicketExists) {
//            throw new InvalidTicketException("There is no ticket with this id to remove");
//        }

        Iterator<Ticket> iterator = tickets.iterator();
        while (iterator.hasNext()) {
            if (tickedId == iterator.next().getId()) {
                iterator.remove();
                return;
            }
        }

        throw new InvalidTicketException("There is no ticket to be found");
    }

    @Override
    public String toString() {
        return "HelpDesk{" +
                "department='" + department + '\'' +
                ", tickets=" + tickets +
                '}';
    }
}
