public class Ticket implements Comparable<Ticket> {
    private int id;
    private String description;
    private int priority;

    public Ticket(int id, String description, int priority) {
        this.id = id;
        this.description = description;
        setPriority(priority);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        if (priority <= 0) {
            throw new InvalidTicketException("The priority should be a positive number");
        }
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", priority=" + priority +
                '}';
    }


    @Override
    public int compareTo(Ticket ticket) {
        return Integer.compare(this.priority, ticket.getPriority());
//        if (this.priority < ticket.getPriority()) return 1;
//        else if (this.priority > ticket.getPriority()) return -1;
//        else return 0;
    }
}
