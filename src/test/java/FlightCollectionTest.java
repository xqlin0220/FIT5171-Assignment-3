import net.bytebuddy.implementation.bytecode.Throw;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FlightCollectionTest {

    @Mock
    private Flight flight1;

    @BeforeEach
    public void setUp()
    {
        MockitoAnnotations.initMocks(this);
        // Clear the flights to avoid conflicts as flights will persist even after setup as contents are static
        FlightCollection.flights.clear();

        // When statements
        when(flight1.getFlightID()).thenReturn(1);
        when(flight1.getCode()).thenReturn("AZ001");
        when(flight1.getDepartTo()).thenReturn("Perth");
        when(flight1.getDepartFrom()).thenReturn("Hobart");

        // Creating a list of flights
        FlightCollection.addFlight(flight1);
    }

    @Test
    void testAddFlight()
    {
        Flight flight2 = mock(Flight.class);
        when(flight2.getFlightID()).thenReturn(2);
        when(flight2.getCode()).thenReturn("AZ002");
        FlightCollection.addFlight(flight2);
        assertTrue(FlightCollection.getFlights().contains(flight2));
    }

    @Test
    void testAddingNullFlight() {
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.addFlight(null));
    }

    @Test
    void testAddTwoFlights() {
        Flight flight2 = mock(Flight.class);
        FlightCollection.addFlight(flight2);
        when(flight2.getFlightID()).thenReturn(2);
        when(flight2.getCode()).thenReturn("AZ001");
        assertTrue(FlightCollection.getFlights().contains(flight2));

        Flight flight3 = mock(Flight.class);
        when(flight3.getFlightID()).thenReturn(3);
        FlightCollection.addFlight(flight3);
        when(flight3.getCode()).thenReturn("AZ002");
        assertTrue(FlightCollection.getFlights().contains(flight3));
    }

    @Test
    void testDuplicateFlightsTriggerThrow() {
        Flight flight2 = mock(Flight.class);
        FlightCollection.addFlight(flight2);
        assertTrue(FlightCollection.getFlights().contains(flight2));

        assertThrows(IllegalArgumentException.class, () -> FlightCollection.addFlight(flight2));
    }

    @Test
    void testGetFlightEmptyInitially() {
        FlightCollection.flights.clear();
        List<Flight> retrievedFlights = FlightCollection.getFlights();
        assertTrue(retrievedFlights.isEmpty());
    }

    @Test
    void testGetFlightReturnsCorrectList() {
        FlightCollection.flights.clear();
        Flight flight2 = mock(Flight.class);
        when(flight2.getFlightID()).thenReturn(2);
        when(flight2.getCode()).thenReturn("AZ001");
        Flight flight3 = mock(Flight.class);
        when(flight3.getFlightID()).thenReturn(3);
        when(flight3.getCode()).thenReturn("AZ002");
        Flight flight4 = mock(Flight.class);
        when(flight4.getFlightID()).thenReturn(4);
        when(flight4.getCode()).thenReturn("AZ003");
        FlightCollection.addFlight(flight2);
        FlightCollection.addFlight(flight3);
        FlightCollection.addFlight(flight4);

        assertTrue(FlightCollection.getFlights().contains(flight2));
        assertTrue(FlightCollection.getFlights().contains(flight3));
        assertTrue(FlightCollection.getFlights().contains(flight4));
    }

    @Test
    void testAddFlights()
    {
        FlightCollection.flights.clear();
        ArrayList<Flight> flights = new ArrayList<>();
        Flight flight2 = mock(Flight.class);
        Flight flight3 = mock(Flight.class);
        when(flight2.getFlightID()).thenReturn(2);
        when(flight2.getCode()).thenReturn("AZ001");
        when(flight3.getFlightID()).thenReturn(3);
        when(flight3.getCode()).thenReturn("AZ002");
        flights.add(flight2);
        flights.add(flight3);
        FlightCollection.addFlights(flights);

        assertEquals(2, FlightCollection.getFlights().toArray().length);
    }

    @Test
    void testAddFlightsShouldThrowIllegalArgumentExceptionIfListIsEmpty() {
        ArrayList<Flight> flights = new ArrayList<>();
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.addFlights(flights));
    }

    @Test
    void testAddFlightShouldThrowIllegalArgumentExceptionIfInputListContainsNull(){
        ArrayList<Flight> flights = new ArrayList<>();
        flights.add(null);
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.addFlights(flights));
    }

    @Test
    void testAddFlightShouldThrowIllegalArgumentExceptionIfFlightAlreadyExistsBasedOnFlightID() {
        Flight flight2 = mock(Flight.class);
        when(flight2.getFlightID()).thenReturn(2);
        when(flight2.getCode()).thenReturn("AZ002");
        Flight flight3 = mock(Flight.class);
        when(flight3.getFlightID()).thenReturn(2);
        when(flight3.getCode()).thenReturn("AZ003");

        FlightCollection.addFlight(flight2);
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.addFlight(flight3));
    }

    @Test
    void testAddFlightShouldThrowIllegalArgumentExceptionIfFlightAlreadyExistsBasedOnCode() {
        Flight flight2 = mock(Flight.class);
        when(flight2.getFlightID()).thenReturn(2);
        when(flight2.getCode()).thenReturn("AZ002");

        Flight flight3 = mock(Flight.class);
        when(flight3.getFlightID()).thenReturn(3);
        when(flight3.getCode()).thenReturn("AZ002");

        FlightCollection.addFlight(flight2);
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.addFlight(flight3));
    }

    @Test
    void testGetFlightInfoShouldThrowIllegalArgumentExceptionIfEitherCitiesAreNull() {
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.getFlightInfo(null, null));
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.getFlightInfo("Melb", null));
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.getFlightInfo(null, "Melb"));
    }

    @Test
    void testGetFlightInfoShouldThrowIllegalArgumentIfNonAlphabetInput() {
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.getFlightInfo(null, null));
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.getFlightInfo("@#$@#$", null));
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.getFlightInfo(null, "%#$%#$%"));
    }

    @Test
    void testGetFlightInfoDirectFlight() {
        Flight flight2 = mock(Flight.class);
        when(flight2.getFlightID()).thenReturn(2);
        when(flight2.getDepartFrom()).thenReturn("Melbourne");
        when(flight2.getDepartTo()).thenReturn("Sydney");
        FlightCollection.addFlight(flight2);

        Flight result = FlightCollection.getFlightInfo("Melbourne", "Sydney");
        assertEquals(flight2, result);
    }

    @Test
    void testGetFlightInfoDirectFlightIfFlightDoesNotExistInTheCollection() {
        assertThrows(NoSuchElementException.class, () -> FlightCollection.getFlightInfo("Jibber", "Jabber"));
    }

    @Test
    void testGetFlightInfoDepartShouldReturnIllegalArgumentErrorIfNullIsInput() {
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.getFlightInfo(null));
    }

    @Test
    void testGetFlightInfoDepartReturnsAllFlightsWithThatDestination() {
        Flight flight2 = mock(Flight.class);
        when(flight2.getFlightID()).thenReturn(2);
        when(flight2.getDepartTo()).thenReturn("Sydney");
        FlightCollection.addFlight(flight2);

        Flight result = FlightCollection.getFlightInfo("Sydney");
        assertEquals(flight2, result);
    }

    @Test
    void testGetFlightInfoOneParameterThrowsIllegalArgumentIfInputHasNonAlphabet() {
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.getFlightInfo("!@#!@$"));
    }

    @Test
    void testGetFlightInfoOneParameterThrowsNoSuchElementIfFlightDoesNotExist() {
        assertThrows(NoSuchElementException.class, () -> FlightCollection.getFlightInfo("Jabber"));
    }

    @Test
    void testGetFlightInfoIDShouldReturnIllegalArgumentErrorIfNumberIsNegativeOrDifferentFormat() {
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.getFlightInfo(-2));
    }

    @Test
    void testGetFlightInfoIDWithValidFlightID()
    {
        int flight_id = 1;
        Flight result = FlightCollection.getFlightInfo(flight_id);
        assertEquals(flight1, result);
        verify(flight1).getFlightID();
    }

    @Test
    void testGetFlightInfoIDShouldThrowNotFoundExceptionIfFlightIDDoesNotExist()
    {
        assertThrows(NoSuchElementException.class,
                () -> FlightCollection.getFlightInfo(4),
                "Flight does not exist");
    }

    @Test
    void testGetFlightsReturnsCorrectList()
    {
        int flight_id = 1;
        boolean flight_found = false;
        for(Flight flight: FlightCollection.getFlights())
        {
            if(flight.getFlightID() == flight_id)
            {
                flight_found = true;
                break;
            }
        }
        assertTrue(flight_found);
    }

    @Test
    void testGetFlightInfoWithBoundaryValues() {
        // Test with flightId just below the boundary
        assertThrows(IllegalArgumentException.class, () -> FlightCollection.getFlightInfo(-1));

        // Test with flightId exactly at the boundary
        assertThrows(NoSuchElementException.class, () -> FlightCollection.getFlightInfo(0));

        // Test with flightId just above the boundary, assuming no flight with ID 1 is added
        assertThrows(NoSuchElementException.class, () -> FlightCollection.getFlightInfo(2));
    }

}