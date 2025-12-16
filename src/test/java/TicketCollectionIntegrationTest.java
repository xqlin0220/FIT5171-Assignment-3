import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Timestamp;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TicketCollectionIntegrationTest {

    private Ticket ticket;

    @BeforeEach
    public void setUp()
    {
        TicketCollection.tickets.clear();
        Timestamp tm1 = new Timestamp(1710912318);
        Timestamp tm2 = new Timestamp(1710912318);
        Passenger passenger1 = new Passenger.Builder()
                .firstName("James")
                .secondName("Young")
                .age(20)
                .gender("male")
                .email("example@mail.com")
                .phoneNumber("0452200495")
                .passport("EAD20565")
                .cardNumber("123456789102")
                .securityCode(123)
                .build();
        Airplane airplane1 = new Airplane(1, "787", 20, 20, 20);
        Flight flight1 = new Flight(1, "Melbourne", "Sydney", "AX001", "JetAir", tm1, tm2, airplane1);
        ticket = new Ticket(2, 100, flight1, true, passenger1);
        Ticket ticket1 = new Ticket(1, 100, flight1, true, passenger1);
        ArrayList<Ticket> tickets = new ArrayList<>();
        tickets.add(ticket1);
        TicketCollection.addTickets(tickets);
    }

    //1. Tests if the actual ticket is stored in ticket collection.
    @Test
    void testTicketExistsInTicketCollection()
    {
        boolean ticket_found = false;
        int ticket_id = 1;
        for (Ticket ticket : TicketCollection.getTickets())
        {
            if(ticket.getTicketId() == ticket_id)
            {
                ticket_found = true;
                break;
            }
        }
        assertTrue(ticket_found);
    }

    //2. Test if the system will return null if an invalid ticket ID is provided.
    @Test
    void testGetTicketInfoWithInvalidTicketID()
    {
        int ticket_id = 4;
        assertNull(TicketCollection.getTicketInfo(ticket_id));
    }

    //3. Tests if the system can correctly add tickets to the collection.
    @Test
    void testAddTickets()
    {
        ArrayList<Ticket> tickets1 = new ArrayList<>();
        tickets1.add(ticket);
        TicketCollection.addTickets(tickets1);
        assertEquals(2, TicketCollection.getTickets().toArray().length);
    }

    //4. Tests if the system can find the ticket stored in its collection with a valid ticket id.
    @Test
    void testGetTicketInfo()
    {
        ArrayList<Ticket> tickets1 = new ArrayList<>();
        tickets1.add(ticket);
        TicketCollection.addTickets(tickets1);
        assertEquals(ticket, TicketCollection.getTicketInfo(ticket.getTicketId()));
    }
}