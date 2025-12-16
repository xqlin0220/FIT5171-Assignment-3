import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.MockitoAnnotations;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

public class TicketSystemIntegrationTest {

    private TicketSystem ticketSystem;
    @Mock
    private Airplane airplane1;
    @Mock
    private Airplane airplane2;
    @Mock
    private Flight flight1;
    @Mock
    private Flight flight2;
    @Mock
    private Ticket bookedTicket1;
    @Mock
    private Ticket bookedTicket2;
    @Mock
    private Ticket bookedTicket3;
    @Mock
    private Ticket bookedTicket4;
    @Mock
    private Ticket ticket1;
    @Mock
    private Ticket ticket2;
    @Mock
    private Ticket ticket3;
    @Mock
    private Ticket ticket4;

    @Mock
    private Passenger passenger1;

    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @BeforeEach
    public void setUp()
    {
        MockitoAnnotations.initMocks(this);
        ticketSystem = new TicketSystem();
        System.setOut(new PrintStream(outContent));
        FlightCollection.flights.clear();
        TicketCollection.tickets.clear();

        // Mocking Airplanes
        when(airplane1.getAirplaneID()).thenReturn(1);
        when(airplane1.getEconomySitsNumber()).thenReturn(10);
        when(airplane1.getBusinessSitsNumber()).thenReturn(10);

        when(airplane2.getAirplaneID()).thenReturn(2);
        when(airplane2.getEconomySitsNumber()).thenReturn(10);
        when(airplane2.getBusinessSitsNumber()).thenReturn(10);

        // Mocking Flights
        when(flight1.getFlightID()).thenReturn(1);
        when(flight1.getCode()).thenReturn("AZ001");
        when(flight1.getDepartFrom()).thenReturn("Melbourne");
        when(flight1.getDepartTo()).thenReturn("Sydney");
        when(flight1.getAirplane()).thenReturn(airplane1);

        when(flight2.getFlightID()).thenReturn(2);
        when(flight1.getCode()).thenReturn("AZ002");
        when(flight2.getDepartFrom()).thenReturn("Sydney");
        when(flight2.getDepartTo()).thenReturn("Perth");
        when(flight2.getAirplane()).thenReturn(airplane2);

        FlightCollection.addFlight(flight1);
        FlightCollection.addFlight(flight2);

        // Mocking Tickets
        when(bookedTicket1.ticketStatus()).thenReturn(true);
        when(bookedTicket1.getTicketId()).thenReturn(1);
        when(bookedTicket1.getFlight()).thenReturn(flight1);

        when(bookedTicket2.ticketStatus()).thenReturn(true);
        when(bookedTicket2.getTicketId()).thenReturn(2);

        when(bookedTicket3.ticketStatus()).thenReturn(false);
        when(bookedTicket3.getTicketId()).thenReturn(7);
        when(bookedTicket3.getFlight()).thenReturn(flight1);

        when(bookedTicket4.ticketStatus()).thenReturn(true);
        when(bookedTicket4.getTicketId()).thenReturn(8);
        when(bookedTicket4.getFlight()).thenReturn(flight2);

        when(ticket1.ticketStatus()).thenReturn(false);
        when(ticket1.getTicketId()).thenReturn(3);
        when(ticket1.getFlight()).thenReturn(flight1);
        when(ticket1.getClassVip()).thenReturn(true);
        when(ticket1.getPrice()).thenReturn(60);

        when(ticket2.ticketStatus()).thenReturn(false);
        when(ticket2.getTicketId()).thenReturn(4);
        when(ticket2.getFlight()).thenReturn(flight2);
        when(ticket2.getClassVip()).thenReturn(true);
        when(ticket2.getPrice()).thenReturn(60);

        when(ticket3.ticketStatus()).thenReturn(false);
        when(ticket3.getTicketId()).thenReturn(5);
        when(ticket3.getFlight()).thenReturn(flight1);
        when(ticket3.getClassVip()).thenReturn(false);
        when(ticket3.getPrice()).thenReturn(60);

        when(ticket4.ticketStatus()).thenReturn(false);
        when(ticket4.getTicketId()).thenReturn(6);
        when(ticket4.getFlight()).thenReturn(flight2);
        when(ticket4.getClassVip()).thenReturn(false);
        when(ticket4.getPrice()).thenReturn(60);

        TicketCollection.addTicket(bookedTicket1);
        TicketCollection.addTicket(bookedTicket2);
        TicketCollection.addTicket(bookedTicket3);
        TicketCollection.addTicket(bookedTicket4);
        TicketCollection.addTicket(ticket1);
        TicketCollection.addTicket(ticket2);
        TicketCollection.addTicket(ticket3);
        TicketCollection.addTicket(ticket4);
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    @Test
    void testChoosingDirectFlightReturnsNoPossibleVariantIfFlightDoesNoTExist() throws Exception {
        System.setOut(new PrintStream(outContent));
        ticketSystem.chooseTicket("Brisbane", "Melbourne");
        String expectedOutput = "Couldn't find any alternative flights";
        assertTrue(outContent.toString().contains(expectedOutput), "There are no direct flights");
    }

    @Test
    void testChooseTicketWhenFlightDoesExistAppropriateMessage() throws Exception {
        // Mock a passenger object
        Passenger mockPassenger = mock(Passenger.class);
        when(mockPassenger.getAge()).thenReturn(20);

        // Create an airplane object
        Airplane airplane_1 = new Airplane(1, "Boeing 777", 20, 200, 10);

        // Create a flight with the two cities and add to FlightCollection;
        Flight newFlight_1 = new Flight(10, "Melbourne", "Sydney", "500", "Test Company",
                Timestamp.valueOf("2024-05-25 10:00:00"),
                Timestamp.valueOf("2024-05-26 15:00:00"),
                airplane_1);

        ArrayList<Flight> newFlights = new ArrayList<>();
        newFlights.add(newFlight_1);
        FlightCollection.addFlights(newFlights);

        // Create a ticket with the flight and add to the collection
        Ticket ticket_1 = new Ticket(101, 100, newFlight_1, false, mockPassenger);
        ArrayList<Ticket> tickets = new ArrayList<Ticket>();
        tickets.add(ticket_1);
        TicketCollection.addTickets(tickets);

        String simulatedUserInput = "1\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);
        String city1 = "Melbourne";
        String city2 = "Sydney";
        ticketSystem.chooseTicket(city1, city2);
        String expectedOutput1 = "Here are the tickets";
        String expectedOutput2 = "Enter ID of ticket you want to choose:";
        assertTrue(outContent.toString().contains(expectedOutput1), "Flight exists message");
        assertTrue(outContent.toString().contains(expectedOutput2), "Flight exists message");
        assertTrue(outContent.toString().contains(ticket_1.toString()));
    }

    @Test
    void testBuyTicketDirectDisplayErrorMessageIfTicketIsAlreadyBooked() throws Exception {
        ticketSystem.buyTicket(1);
        String expectedOutput = "Ticket is purchased by another passenger";
        assertTrue(outContent.toString().contains(expectedOutput), "Error message for already booked ticket");
    }

    @Test
    void testBuyTicketTwoTripDisplayErrorMessageIfTicketIsAlreadyBookedFirstTicket() throws Exception {
        ticketSystem.buyTicket(1, 2);
        String expectedOutput = "Ticket is purchased by another passenger";
        assertTrue(outContent.toString().contains(expectedOutput), "Error message for already booked ticket");
    }

    @Test
    void testBuyTicketTwoTripDisplayErrorMessageIfTicketIsAlreadyBookedSecondTicket() throws Exception {
        ticketSystem.buyTicket(3, 2);
        String expectedOutput = "Ticket is purchased by another passenger";
        assertTrue(outContent.toString().contains(expectedOutput), "Error message for already booked ticket");
    }

    //6. A correct value is displayed to the passenger when buying a ticket.
    @Test
    void testWhenUserPurchasesDirectTicketItDisplaysCorrectMessage() throws Exception {
        // Create a passenger
        Passenger passenger1 = new Passenger.Builder()
                .firstName("Dan")
                .secondName("Murphy")
                .age(100)
                .gender("Man")
                .email("lm@domain.com")
                .phoneNumber("0423115611")
                .passport("EL2299")
                .cardNumber("222333444555")
                .securityCode(23)
                .build();
        ticketSystem.passenger = passenger1;

        // Generate user simulated data
        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n1\n" +
                "1111222222223333\n123\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);

        try(MockedStatic<Airplane> mockedAirplane = mockStatic(Airplane.class)) {
            // Stub the static method to return the mock instance
            mockedAirplane.when(() -> Airplane.getAirPlaneInfo(anyInt())).thenReturn(airplane1);

            // Initialize appropriate method
            ticketSystem.buyTicket(3);
            String expectedOutput1 = "Purchase Success";
            String expectedOutput2 = "Your bill:";
            String expectedOutput3 = "Enter your card number:";
            String expectedOutput4 = "Enter your security code:";

            assertEquals(9, airplane1.getBusinessSitsNumber() - 1);
            assertTrue(outContent.toString().contains(expectedOutput1), "Ticket purchase successful");
            assertTrue(outContent.toString().contains(expectedOutput2), "Should display ticket price");
            assertTrue(outContent.toString().contains(expectedOutput3), "Should request card number");
            assertEquals("1111222222223333", passenger1.getCardNumber());
            assertTrue(outContent.toString().contains(expectedOutput4), "Should request security code");
            assertEquals(123, passenger1.getSecurityCode());

        }
    }

    @Test
    void testWhenUserPurchasesTwoWayTicketItDisplaysCorrectMessage() throws Exception {
        // Create a passenger
        Passenger passenger1 = new Passenger.Builder()
                .firstName("Dan")
                .secondName("Murphy")
                .age(100)
                .gender("Man")
                .email("lm@domain.com")
                .phoneNumber("0423115611")
                .passport("EL2299")
                .cardNumber("222333444555")
                .securityCode(23)
                .build();
        ticketSystem.passenger = passenger1;
        // Generate user simulated data
        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n1\n" +
                "1111222222223333\n123\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);

        try (MockedStatic<Airplane> mockedAirplane = mockStatic(Airplane.class)) {
            // Stub the static method to return the mock instance
            mockedAirplane.when(() -> Airplane.getAirPlaneInfo(anyInt())).thenReturn(airplane1);

            // Initialize appropriate method
            ticketSystem.buyTicket(3, 4);
            String expectedOutput1 = "Purchase Success";
            String expectedOutput2 = "Processing...";
            String expectedOutput3 = "--*-*-*";
            String expectedOutput4 = "--*-*--";
            String expectedOutput5 = "Your bill:";
            String expectedOutput6 = "Enter your card number:";
            String expectedOutput7 = "Enter your security code:";

            // Verify
            assertEquals(9, airplane1.getBusinessSitsNumber() - 1);
            assertEquals(9, airplane2.getBusinessSitsNumber() - 1);
            assertTrue(outContent.toString().contains(expectedOutput1), "Ticket purchase successful");
            assertTrue(outContent.toString().contains("3 4"), "Should contain the ticket id");
            assertTrue(outContent.toString().contains(expectedOutput2), "Should contain the message");
            assertTrue(outContent.toString().contains(expectedOutput3), "Should contain the message");
            assertTrue(outContent.toString().contains(expectedOutput4), "Should contain the message");
            assertTrue(outContent.toString().contains(expectedOutput5), "Should display the ticket price");
            assertTrue(outContent.toString().contains(expectedOutput6), "Should request the card number");
            assertEquals("1111222222223333", passenger1.getCardNumber());
            assertTrue(outContent.toString().contains(expectedOutput7), "Should request security code");
            assertEquals(123, passenger1.getSecurityCode());
            assertEquals(134, ticketSystem.ticket.getPrice());
        }
    }

    //7. Extra tests for branch coverage.
    @Test
    void testBuyVoidTicket() throws Exception {
        ticketSystem.buyTicket(11);
        String expectedOutput = "This ticket does not exist.";
        assertTrue(outContent.toString().contains(expectedOutput), "Error message should be displayed for not existing ticket.");
    }

    @Test
    void testBuyTicketTwoTripDisplayErrorMessageIfOnlyTheSecondTicketIsAlreadyBooked() throws Exception {
        ticketSystem.buyTicket(7, 8);
        String expectedOutput = "Ticket is purchased by another passenger";
        assertTrue(outContent.toString().contains(expectedOutput), "Error message should be displayed for already booked ticket.");
    }

    @Test
    void testBuyTwoNonExistingTickets() throws Exception {
        ticketSystem.buyTicket(10, 11);
        String expectedOutput = "This ticket does not exist.";
        assertTrue(outContent.toString().contains(expectedOutput), "Ticket does not exist.");
    }

    @Test
    void testBuyOneNonExistingTickets() throws Exception {
        ticketSystem.buyTicket(1, 11);
        String expectedOutput = "This ticket does not exist.";
        assertTrue(outContent.toString().contains(expectedOutput), "Ticket does not exist.");
    }

    @Test
    void testBuySecondNonExistingTickets() throws Exception {
        ticketSystem.buyTicket(12, 2);
        String expectedOutput = "This ticket does not exist.";
        assertTrue(outContent.toString().contains(expectedOutput), "Ticket does not exist.");
    }

    @Test
    void testWhenUserPurchasesTwoWayTicketNonVIP() throws Exception {
        // Generate user simulated data
        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n1\n" +
                "1111222222223333\n123\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);

        try(MockedStatic<Airplane> mockedAirplane = mockStatic(Airplane.class)) {
            // Stub the static method to return the mock instance
            mockedAirplane.when(() -> Airplane.getAirPlaneInfo(anyInt())).thenReturn(airplane1);

            // Initialize appropriate method
            ticketSystem.buyTicket(5, 6);
            String expectedOutput = "Purchase Success";
            assertEquals(9, airplane1.getEconomySitsNumber() - 1);
            assertEquals(9, airplane2.getEconomySitsNumber() - 1);
            assertTrue(outContent.toString().contains(expectedOutput), "Ticket purchase successful");
        }
    }

    @Test
    void testWhenUserPurchasesDirectTicketButCancels() throws Exception {
        // Generate user simulated data
        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n0\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);

        try(MockedStatic<Airplane> mockedAirplane = mockStatic(Airplane.class)) {
            // Stub the static method to return the mock instance
            mockedAirplane.when(() -> Airplane.getAirPlaneInfo(anyInt())).thenReturn(airplane1);

            // Initialize appropriate method
            assertDoesNotThrow(() -> {ticketSystem.buyTicket(3);});
        }
    }

    @Test
    void testWhenUserPurchasesTwoWayTicketButCancels() throws Exception {
        // Generate user simulated data
        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n0\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);

        try(MockedStatic<Airplane> mockedAirplane = mockStatic(Airplane.class)) {
            // Stub the static method to return the mock instance
            mockedAirplane.when(() -> Airplane.getAirPlaneInfo(anyInt())).thenReturn(airplane1);

            // Initialize appropriate method
            assertDoesNotThrow(() -> {ticketSystem.buyTicket(3, 4);});
        }
    }

    @Test
    void testWhenUserPurchasesDirectTicketNonVIP() throws Exception {
        // Generate user simulated data
        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n1\n" +
                "1111222222223333\n123\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);

        try(MockedStatic<Airplane> mockedAirplane = mockStatic(Airplane.class)) {
            // Stub the static method to return the mock instance
            mockedAirplane.when(() -> Airplane.getAirPlaneInfo(anyInt())).thenReturn(airplane1);

            // Initialize appropriate method
            ticketSystem.buyTicket(5);
            assertEquals(9, airplane1.getEconomySitsNumber() - 1);
        }
    }

    @Test
    void testChooseTicketWhenCityNameIsNull() throws Exception {
        String simulatedUserInput = "1\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);
        String city1 = null;
        String city2 = null;
        assertThrows(IllegalArgumentException.class, () -> {ticketSystem.chooseTicket(city1, city2);});
    }

    @Test
    void testChooseTicketWhenOneCityNameIsNull() throws Exception {
        String simulatedUserInput = "1\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);
        String city1 = "Melbourne";
        String city2 = null;
        assertThrows(IllegalArgumentException.class, () -> {ticketSystem.chooseTicket(city1, city2);});
    }

    @Test
    void testChooseTicketWithValidCityName() throws Exception {
        String simulatedUserInput = "1\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);
        String city1 = "Melbourne";
        String city2 = "Perth";
        String expectedOutput1 = "Finding connecting flights";
        String expectedOutput2 = "There is special way to go there. And it is transfer way, like above. Way №1";
        String expectedOutput3 = "Could not find any possible variants";
        String expectedOutput4 = "Processing";
        ticketSystem.chooseTicket(city1, city2);
        assertTrue(outContent.toString().contains(expectedOutput1));
        assertTrue(outContent.toString().contains(expectedOutput2), outContent.toString());
        assertFalse(outContent.toString().contains(expectedOutput3));
        assertTrue(outContent.toString().contains(expectedOutput4));
    }

    @Test
    void testChooseTicketWithNoConnectingCity() {
        String simulatedUserInput = "1\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);
        String city1 = "Paris";
        String city2 = "Perth";
        String expectedOutput1 = "There is no possible variants";
        ticketSystem.chooseTicket(city1, city2);
        assertTrue(outContent.toString().contains(expectedOutput1));
    }
}
