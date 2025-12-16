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
import static org.mockito.Mockito.*;

class TicketSystemTest {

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
    private Ticket ticket1;
    @Mock
    private Ticket ticket2;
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
        when(bookedTicket1.getClassVip()).thenReturn(true);
        when(bookedTicket1.getPrice()).thenReturn(60);

        when(bookedTicket2.ticketStatus()).thenReturn(true);
        when(bookedTicket2.getTicketId()).thenReturn(2);

        when(ticket1.ticketStatus()).thenReturn(false);
        when(ticket1.getTicketId()).thenReturn(3);
        when(ticket1.getFlight()).thenReturn(flight1);
        when(ticket1.getClassVip()).thenReturn(true);
        when(ticket1.getPrice()).thenReturn(60);

        when(ticket2.ticketStatus()).thenReturn(false);
        when(ticket2.getTicketId()).thenReturn(4);
        when(ticket2.getFlight()).thenReturn(flight2);
        when(ticket2.getClassVip()).thenReturn(true);
        when(ticket1.getPrice()).thenReturn(60);

        TicketCollection.addTicket(bookedTicket1);
        TicketCollection.addTicket(bookedTicket2);
        TicketCollection.addTicket(ticket1);
        TicketCollection.addTicket(ticket2);
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    @Test
    void testShowTicket()
    {
        ticketSystem = new TicketSystem();
        ticketSystem.flight = flight1;
        ticketSystem.ticket = ticket1;
        ticketSystem.showTicket();
        assertTrue(outContent.toString().contains(flight1.getDepartFrom()), "Cannot Find flight message");
        assertTrue(outContent.toString().contains(ticket1.toString()), "Cannot Find flight message");
    }

    // 1. When choosing a ticket, a valid city is used.
    @Test
    void testIfDirectFlightExistsDoNotThrowErrorsIfCityNameIsValid() throws Exception {
        // For the sake of just checking if direct flight exist, we will use a ticket that's already booked.
        String simulatedUserInput = "1\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);

        String city1 = "Melbourne";
        String city2 = "Sydney";
        ticketSystem.chooseTicket(city1, city2);
        String expectedOutput = "Ticket is purchased by another passenger";
        assertTrue(outContent.toString().contains(expectedOutput), "Error message should be displayed for already booked ticket.");
    }

    @Test
    void testInvalidCityName(){
        String city1 = "%(^(&(p:p%^";
        String city2 = "%(^(&(p:p%^";
        //If the city name is illegal, then the system should throw an IllegalArgumentException.
        assertThrows(IllegalArgumentException.class, () -> ticketSystem.chooseTicket(city1, city2), "Please enter a valid city name");

        String city3 = "Melbourne";
        assertThrows(IllegalArgumentException.class, () -> ticketSystem.chooseTicket(city3, city2), "Please enter a valid city name");
        assertThrows(IllegalArgumentException.class, () -> ticketSystem.chooseTicket(city2, city3), "Please enter a valid city name");
    }

    @Test
    void testIfCorrectMessageIsShownIfCityNameIsValidWithoutDirectFlights() throws Exception {
        // For the sake of just checking if direct flight exist, we will use a ticket that's already booked.
        String city1 = "Melbourne";
        String city2 = "China";
        ticketSystem.chooseTicket(city1, city2);
        String expectedOutput = "Couldn't find any alternative flights";
        assertTrue(outContent.toString().contains(expectedOutput), "Cannot Find flight message");
    }

    @Test
    void testValidatePassengerInfoDirectFlight() throws Exception {
        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n1\n" +
                "1111222222223333\n123\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);
        try(MockedStatic<Airplane> mockedAirplane = mockStatic(Airplane.class)) {
            // Stub the static method to return the mock instance
            mockedAirplane.when(() -> Airplane.getAirPlaneInfo(anyInt())).thenReturn(airplane1);
            assertDoesNotThrow(() -> ticketSystem.buyTicket(3));
        }
    }

    @Test
    void testValidatePassengerInfoTwoTrip() throws Exception {
        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n1\n" +
                "1111222222223333\n123\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);
        try(MockedStatic<Airplane> mockedAirplane = mockStatic(Airplane.class)) {
            // Stub the static method to return the mock instance
            mockedAirplane.when(() -> Airplane.getAirPlaneInfo(anyInt())).thenReturn(airplane1);
            assertDoesNotThrow(() -> ticketSystem.buyTicket(3, 4));
        }
    }

    @Test
    void testInvalidPassengerInformationThrowsErrorDirectFlight() throws Exception {
        String simulatedUserInput = "\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);
        try(MockedStatic<Airplane> mockedAirplane = mockStatic(Airplane.class)) {
            // Stub the static method to return the mock instance
            mockedAirplane.when(() -> Airplane.getAirPlaneInfo(anyInt())).thenReturn(airplane1);
            assertThrows(IllegalArgumentException.class, () -> ticketSystem.buyTicket(3));
        }
    }

    @Test
    void testInvalidPassengerInformationThrowsErrorTwoTrip() throws Exception {
        String simulatedUserInput = "\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);
        try(MockedStatic<Airplane> mockedAirplane = mockStatic(Airplane.class)) {
            // Stub the static method to return the mock instance
            mockedAirplane.when(() -> Airplane.getAirPlaneInfo(anyInt())).thenReturn(airplane1);
            assertThrows(IllegalArgumentException.class, () -> ticketSystem.buyTicket(3, 4));
        }
    }

    //5. Appropriate checks have been implemented to validate ticket information.
    @Test
    void testInvalidTicketIDWillReturnErrorMessageDirectFlight() throws Exception {
        ticketSystem.buyTicket(5);
        String expectedOutput = "This ticket does not exist.";
        assertTrue(outContent.toString().contains(expectedOutput), "Error message should be displayed for already booked ticket.");
    }

    @Test
    void testInvalidTicketIDWillReturnErrorMessageTwoTripFlight() throws Exception {
        ticketSystem.buyTicket(5, 6);
        String expectedOutput = "This ticket does not exist.";
        assertTrue(outContent.toString().contains(expectedOutput), "Error message should be displayed for already booked ticket.");
    }

    @Test
    void businessSitNumberChangedWhenBuyTicket() throws Exception {
        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n1\n" +
                "1111222222223333\n123\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);

        // Mock a passenger object
        Passenger mockPassenger = mock(Passenger.class);
        when(mockPassenger.getAge()).thenReturn(20);

        // Create an airplane object
        Airplane airplane_1 = new Airplane(1, "Boeing 777", 20, 200, 10);

        // Create a flight with the two cities and add to FlightCollection;
        Flight newFlight_1 = new Flight(5, "Paris", "London", "123", "Test Company",
                Timestamp.valueOf("2024-05-25 10:00:00"),
                Timestamp.valueOf("2024-05-26 15:00:00"),
                airplane_1);

        ArrayList<Flight> newFlights = new ArrayList<>();
        newFlights.add(newFlight_1);
        FlightCollection.addFlights(newFlights);

        // Create a ticket with the flight and add to the collection
        Ticket ticket_1 = new Ticket(100, 100, newFlight_1, true, mockPassenger);
        ArrayList<Ticket> tickets = new ArrayList<Ticket>();
        tickets.add(ticket_1);
        TicketCollection.addTickets(tickets);

        int numberOfBusinessSeat = airplane_1.getBusinessSitsNumber();
        ticketSystem.buyTicket(100);
        int numberOfBusinessSeatAfter = airplane_1.getBusinessSitsNumber();
        assertEquals(numberOfBusinessSeatAfter + 1, numberOfBusinessSeat);
    }

    @Test
    void economySitNumberChangedWhenBuyTicket() throws Exception {
        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n1\n" +
                "1111222222223333\n123\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);

        // Mock a passenger object
        Passenger mockPassenger = mock(Passenger.class);
        when(mockPassenger.getAge()).thenReturn(20);

        // Create an airplane object
        Airplane airplane_1 = new Airplane(1, "Boeing 777", 20, 200, 10);

        // Create a flight with the two cities and add to FlightCollection;
        Flight newFlight_1 = new Flight(5, "Paris", "London", "123", "Test Company",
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

        int numberOfEconomySeat = airplane_1.getEconomySitsNumber();
        ticketSystem.buyTicket(101);
        int numberOfEconomySeatAfter = airplane_1.getEconomySitsNumber();
        assertEquals(numberOfEconomySeatAfter + 1, numberOfEconomySeat);
    }

    @Test
    void testRequestInfo(){
        // Create a passenger
        Passenger passenger2 = new Passenger.Builder()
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
        ticketSystem.passenger = passenger2;
        // Generate user simulated data
        String simulatedUserInput = "John\nDoe\n25\nWoman\njohn.doe@domain.com\n0412345678\nAB123456\n1\n" +
                "1111222222223333\n123\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);

        // request input
        ticketSystem.requestInfo();
        String expectedOutput1 = "Enter your First Name:";
        String expectedOutput2 = "Enter your Second name:";
        String expectedOutput3 = "Enter your age:";
        String expectedOutput4 = "Enter your gender:";
        String expectedOutput5 = "Enter your e-mail address";
        String expectedOutput6 = "Enter your phone number (+7):";
        String expectedOutput7 = "Enter your passport number:";
        String expectedOutput8 = "Do you want to purchase?";


        // Verify
        assertEquals(9, airplane1.getBusinessSitsNumber() - 1);
        assertEquals(9, airplane2.getBusinessSitsNumber() - 1);
        assertTrue(outContent.toString().contains(expectedOutput1), "Should request first name");
        assertEquals("John", ticketSystem.passenger.getFirstName());
        assertTrue(outContent.toString().contains(expectedOutput2), "Should request second name");
        assertEquals("Doe", ticketSystem.passenger.getSecondName());
        assertTrue(outContent.toString().contains(expectedOutput3), "Should request age");
        assertEquals(25, ticketSystem.passenger.getAge());
        assertTrue(outContent.toString().contains(expectedOutput4), "Should request gender");
        assertEquals("Woman", ticketSystem.passenger.getGender());
        assertTrue(outContent.toString().contains(expectedOutput5), "Should request e-mail address");
        assertEquals("john.doe@domain.com", ticketSystem.passenger.getEmail());
        assertTrue(outContent.toString().contains(expectedOutput6), "Should request phone number");
        assertEquals("0412345678", ticketSystem.passenger.getPhoneNumber());
        assertTrue(outContent.toString().contains(expectedOutput7), "Should request passport number");
        assertEquals("AB123456", ticketSystem.passenger.getPassport());
        assertTrue(outContent.toString().contains(expectedOutput8), "Should request purchase");
    }

    @Test
    void SitNumberChangedWhenBuyTwoTicket() throws Exception {
        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n1\n" +
                "1111222222223333\n123\n";
        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        ticketSystem.in = new Scanner(System.in);

        // Mock a passenger object
        Passenger mockPassenger = mock(Passenger.class);
        when(mockPassenger.getAge()).thenReturn(20);

        // Create an airplane object
        Airplane airplane_1 = new Airplane(1, "Boeing 777", 20, 200, 10);
        Airplane airplane_2 = new Airplane(2, "Airbus A330", 18, 100, 8);

        // Create 2 flights with the two cities and add to FlightCollection;
        Flight newFlight_1 = new Flight(199, "Paris", "London", "100", "Test Company",
                Timestamp.valueOf("2024-05-25 10:00:00"),
                Timestamp.valueOf("2024-05-26 15:00:00"),
                airplane_1);
        Flight newFlight_2 = new Flight(200, "London", "NewYork", "111", "Test Company",
                Timestamp.valueOf("2024-05-25 10:00:00"),
                Timestamp.valueOf("2024-05-26 15:00:00"),
                airplane_2);

        ArrayList<Flight> newFlights = new ArrayList<>();
        newFlights.add(newFlight_1);
        newFlights.add(newFlight_2);
        FlightCollection.addFlights(newFlights);

        // Create a ticket with the flight and add to the collection
        Ticket ticket_1 = new Ticket(201, 100, newFlight_1, false, mockPassenger);
        Ticket ticket_2 = new Ticket(200, 100, newFlight_2, true, mockPassenger);
        ArrayList<Ticket> tickets = new ArrayList<Ticket>();
        tickets.add(ticket_1);
        tickets.add(ticket_2);
        TicketCollection.addTickets(tickets);



        int numberOfEconomySeat = airplane_1.getEconomySitsNumber();

        int numberOfBusinessSeat = airplane_2.getBusinessSitsNumber();

        ticketSystem.buyTicket(201, 200);
        int numberOfEconomySeatAfter = airplane_1.getEconomySitsNumber();
        int numberOfBusinessSeatAfter = airplane_2.getBusinessSitsNumber();

        assertEquals(numberOfEconomySeatAfter + 1, numberOfEconomySeat);
        assertEquals(numberOfBusinessSeatAfter + 1, numberOfBusinessSeat);
    }


//    @Test
//    void buyTicketWithValidTicketId() throws Exception {
//        String simulatedUserInput = "John\nDoe\n25\nMan\njohn.doe@domain.com\n0412345678\nAB123456\n1\n" +
//                "1111222222223333\n123\n";
//        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
//        System.setIn(in);
//        ticketSystem.in = new Scanner(System.in);
//
//        // Mock a passenger object
//        Passenger mockPassenger = mock(Passenger.class);
//        when(mockPassenger.getAge()).thenReturn(20);
//
//        // Create an airplane object
//        Airplane airplane_1 = new Airplane(1, "Boeing 777", 20, 200, 10);
//
//        // Create a flight with the two cities and add to FlightCollection;
//        Flight newFlight_1 = new Flight(5, "Paris", "London", "123", "Test Company",
//                Timestamp.valueOf("2024-05-25 10:00:00"),
//                Timestamp.valueOf("2024-05-26 15:00:00"),
//                airplane_1);
//
//        ArrayList<Flight> newFlights = new ArrayList<>();
//        newFlights.add(newFlight_1);
//        FlightCollection.addFlights(newFlights);
//
//        // Create a ticket with the flight and add to the collection
//        Ticket ticket_1 = new Ticket(102, 100, newFlight_1, false, mockPassenger);
//        ArrayList<Ticket> tickets = new ArrayList<Ticket>();
//        tickets.add(ticket_1);
//        TicketCollection.addTickets(tickets);
//
//        // VerifyOutPut
//        String expectedOutput1 = "Your bill:";
//        String expectedOutput2 = "Enter your card number:";
//        String expectedOutput3 = "Enter your security code:";
//
//        assertEquals(outContent.toString(),expectedOutput1);
//        assertTrue(outContent.toString().contains(expectedOutput1), "Should display the ticket price.");
//        assertTrue(outContent.toString().contains(expectedOutput2), "Should request card number.");
//        assertEquals(mockPassenger.getCardNumber(), "1111222222223333", "Should set card number.");
//        assertTrue(outContent.toString().contains(expectedOutput3), "Should request security code.");
//        assertEquals(mockPassenger.getSecurityCode(), "123", "Should set security code.");
//    }
}