import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TicketTest {

    private Ticket ticket1;
    private Ticket ticket2;
    private Ticket ticket3;
    private Ticket ticket4;
    private Ticket ticket5;

    @Mock
    private Passenger passenger1;
    private Flight flight1;

    @BeforeEach
    void setUp()
    {
        passenger1 = mock(Passenger.class);
        Passenger passenger2 = mock(Passenger.class);
        Passenger passenger3 = mock(Passenger.class);
        Passenger passenger4 = mock(Passenger.class);
        Passenger passenger5 = mock(Passenger.class);
        flight1 = mock(Flight.class);
        ticket1 = new Ticket(1, 100, flight1, true, passenger1);
        ticket2 = new Ticket(2, 100, flight1, false, passenger2);
        ticket3 = new Ticket(3, 100, flight1, false, passenger3);
        ticket4 = new Ticket(4, 100, flight1, false, passenger4);
        ticket5 = new Ticket(6, 100, flight1, false, passenger5);
        when(passenger1.getAge()).thenReturn(14);
        when(passenger2.getAge()).thenReturn(15);
        when(passenger3.getAge()).thenReturn(25);
        when(passenger4.getAge()).thenReturn(60);
        when(passenger5.getAge()).thenReturn(61);
    }

    //1. Values for the ticket status must be ‘True’ or ‘False’ for the booked and available tickets respectively.
    @Test
    void testNotSoldTicketStatus(){
        ticket1.setTicketStatus(true);
        assertTrue(ticket1.ticketStatus());
    }

    @Test
    void testSoldFlightStatus(){
        ticket1.setTicketStatus(false);
        assertFalse(ticket1.ticketStatus());
    }

    //2. Discount is always applied based on the age category of the passenger.
    @Test
    void testTeenagePrice()
    {
        ticket1.setTicketStatus(true);
        assertEquals(56, ticket1.getPrice());
    }

    @Test
    void test15YearOldPrice()
    {
        ticket2.setTicketStatus(true);
        assertEquals(112, ticket2.getPrice());
    }

    @Test
    void testAdultPrice()
    {
        ticket3.setTicketStatus(true);
        assertEquals(112, ticket3.getPrice());
    }

    @Test
    void testSeniorPrice()
    {
        ticket5.setTicketStatus(true);
        ticket4.setTicketStatus(true);
        assertEquals(0, ticket4.getPrice());
        assertEquals(0, ticket5.getPrice());
    }

    //3. Price is always applied to ticket.
    @ParameterizedTest
    @ValueSource(ints = {100, 200, 300, 400, 500})
    void testTicketPrice(int ticketPrice)
    {
        int expectedPrice = (int) (ticketPrice * 0.5 * 1.12);
        ticket1.setPrice(ticketPrice);
        assertEquals(expectedPrice, ticket1.getPrice());
    }

    //4. The price and service tax must be valid values (non-negative integers or real numbers)
    @ParameterizedTest
    @ValueSource(ints = {-100, -200, -300, -400, -500})
    void testNegativePrices(int ticketPrice){
        assertThrows(IllegalArgumentException.class, () -> ticket1.setPrice(ticketPrice));
    }

    // Additional test
    @ParameterizedTest
    @ValueSource(ints = {0})
    void testZeroPrices(int ticketPrice){
        assertDoesNotThrow(() -> {ticket1.setPrice(ticketPrice);});
    }

    //5. The service tax is always applied when a ticket is sold.
    @Test
    void testServiceTax(){
        ticket1.setPrice(100);
        int actualTax = ticket1.getPrice() - 50;
        assertEquals(6, actualTax);
    }

    //6. Test that Ticket class receives valid information of flight and passenger.
    @Test
    void testTicketPassengerDetails()
    {
        assertEquals(passenger1, ticket1.getPassenger());
    }

    @Test
    void testTicketFlightDetails()
    {
        assertEquals(flight1, ticket1.getFlight());
    }

    //7. Some extra tests.
    @Test
    void testGetClassVip()
    {
        assertTrue(ticket1.getClassVip());
    }

    @Test
    void testNonVipClass()
    {
        assertFalse(ticket2.getClassVip());
    }

    @Test
    void testToString()
    {
        Ticket newTicket = new Ticket(123, 100, flight1, false, passenger1);
        assertTrue(newTicket.toString().contains("100"));
        assertTrue(newTicket.toString().contains("false"));
    }

}