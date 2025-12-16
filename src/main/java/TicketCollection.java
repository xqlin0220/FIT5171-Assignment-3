import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

public class TicketCollection {
	
	protected static List<Ticket> tickets = new ArrayList<>();
	private static final Logger logger = Logger.getLogger(TicketCollection.class.getName());

	private TicketCollection() {
		// Private constructor to prevent instantiation
	}

	public static List<Ticket> getTickets() {
		return tickets;
	}

	public static void addTickets(List<Ticket> newTickets) {
		TicketCollection.tickets.addAll(newTickets);
	}

	public static void addTicket(Ticket ticket) {
		if (ticket == null) {
			throw new IllegalArgumentException("Ticket cannot be null");
		}
		// Check for duplicates before adding
		for (Ticket existingTicket : tickets) {
			if (existingTicket.getTicketId() == ticket.getTicketId()) {
				throw new IllegalArgumentException("There can't be duplicate tickets");
			}
		}
		tickets.add(ticket);
	}

	public static void getAllTickets() {
		if (logger.isLoggable(Level.INFO)) {  // Correct method to check if INFO level is enabled
			for (Ticket ticket : tickets) {
				System.out.println(ticket.toString());
			}
		}
	}

	public static Ticket getTicketInfo(int ticketId) {
	for (Ticket ticket : tickets) {
		if (ticket.getTicketId() == ticketId) {  // Make sure the method getTicketId follows camelCase too
			return ticket;
		}
	}
	return null;
}
}
