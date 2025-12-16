import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.sql.Timestamp;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TicketCollectionTest {

    @Mock
    private Ticket ticket1;
    private Ticket ticket2;
    private Ticket ticket3;

    @BeforeEach
    void setUp() {
        TicketCollection.tickets.clear();
        ticket1 = mock(Ticket.class);
        ticket2 = mock(Ticket.class);
        ticket3 = mock(Ticket.class);
    }

    //1. Whenever a ticket is being added to the TicketCollection class, it must be validated.
    @Test
    void testAddSameTicket() {
        when(ticket1.getTicketId()).thenReturn(1);  // Set the ticket ID before adding to the collection
        TicketCollection.addTicket(ticket1);
        assertThrows(IllegalArgumentException.class, () -> TicketCollection.addTicket(ticket1));
    }


    @Test
    void testAddDifferentTicket() {
        when(ticket1.getTicketId()).thenReturn(1);
        when(ticket2.getTicketId()).thenReturn(2);
        TicketCollection.addTicket(ticket1);

        assertDoesNotThrow(() -> TicketCollection.addTicket(ticket2));
    }

    @Test
    void testNullTicket() {
        // This test checks that adding a null ticket throws IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            TicketCollection.addTicket(null); // Attempt to add a null ticket
        });

        // Verify the message is correct
        assertEquals("Ticket cannot be null", exception.getMessage());
    }


    //2. When trying to get a ticket, the correct ticket is returned.
    @Test
    void testGetExistingTicket() {
        ArrayList<Ticket> tickets1 = new ArrayList<>();
        tickets1.add(ticket1);
        tickets1.add(ticket2);
        tickets1.add(ticket3);
        TicketCollection.addTickets(tickets1);

        when(ticket1.getTicketId()).thenReturn(1);
        assertEquals(ticket1, TicketCollection.getTicketInfo(1));
    }

    @Test
    void testGetNonExistingTicket() {
        ArrayList<Ticket> tickets1 = new ArrayList<>();
        tickets1.add(ticket1);
        tickets1.add(ticket2);
        TicketCollection.addTickets(tickets1);

        when(ticket3.getTicketId()).thenReturn(3);
        assertNull(TicketCollection.getTicketInfo(3));
    }

    @Test
    void testAddSameTicketThrowsException() {
        when(ticket1.getTicketId()).thenReturn(1);  // Ensure the ticket ID is set before adding the ticket
        TicketCollection.addTicket(ticket1);         // First addition should succeed

        // Attempting to add the same ticket again should throw an exception
        assertThrows(IllegalArgumentException.class, () -> TicketCollection.addTicket(ticket1),
                "There can't be duplicate tickets");  // Ensure the correct exception message is thrown
    }


    @Test
    void testAddSameTicketThrowsExceptionWithCorrectMessage() {
        // Setup: Prepare the ticket and add it to the collection.
        when(ticket1.getTicketId()).thenReturn(1); // Mock the getTicketId method to always return 1.
        TicketCollection.addTicket(ticket1); // Add the ticket for the first time.

        // Action and Assertion: Attempting to add the same ticket again should throw an exception.
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            TicketCollection.addTicket(ticket1); // This should fail as it's a duplicate.
        });

        // Check that the exception message is as expected.
        assertEquals("There can't be duplicate tickets", exception.getMessage());
    }


    @Test
    void testAddDuplicateTicketThrowsException() {
        when(ticket1.getTicketId()).thenReturn(1);
        TicketCollection.addTicket(ticket1);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> TicketCollection.addTicket(ticket1));
        assertEquals("There can't be duplicate tickets", exception.getMessage());
    }
}