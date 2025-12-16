import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FlightTest {

    @Mock
    Airplane airplane;

    Flight flight;
    Timestamp tm1 = Timestamp.valueOf("2024-12-13 10:00:00");
    Timestamp tm2 = Timestamp.valueOf("2024-12-13 11:00:00");

    @BeforeEach
    void setup() {

        airplane = mock(Airplane.class);
        when(airplane.toString()).thenReturn("Plane");
        flight = new Flight(1, "Melbourne", "Sydney", "AX001", "JetAir", tm1, tm2 , airplane);
    }

    @Test
    void testFlightHasBeenCreatedWithAllFieldsPopulated() {
        assertEquals(1, flight.getFlightID());
        assertEquals("Melbourne", flight.getDepartTo());
        assertEquals("Sydney", flight.getDepartFrom());
        assertEquals("AX001", flight.getCode());
        assertEquals("JetAir", flight.getCompany());
        assertEquals(tm1, flight.getDateFrom());
        assertEquals(tm2, flight.getDateTo());
        assertEquals(airplane, flight.getAirplane());
    }

    @Test
    void testSetFlightIDShouldReturnIllegalArgumentExceptionIfInputIsLessThanZero() {
        assertThrows(IllegalArgumentException.class, () -> flight.setFlightID(-2));
    }

    @Test
    void testSetFlightIDShouldReturnCorrectValue() {
        flight.setFlightID(3);
        assertEquals(3, flight.getFlightID());
    }

    @Test
    void testSetDepartToShouldReturnIllegalArgumentExceptionIfNullInput() {
        assertThrows(IllegalArgumentException.class, () -> flight.setDepartTo(null));
    }

    @Test
    void testSetDepartToShouldReturnCorrectValue() {
        flight.setDepartTo("Melb");
        assertEquals("Melb", flight.getDepartTo());
    }

    @Test
    void testSetDepartFromShouldReturnIllegalArgumentExceptionIfNullInput() {
        assertThrows(IllegalArgumentException.class, () -> flight.setDepartFrom(null));
    }

    @Test
    void testSetDepartFromShouldReturnCorrectValue() {
        flight.setDepartFrom("Melb");
        assertEquals("Melb", flight.getDepartFrom());
    }

    @Test
    void testSetCodeShouldReturnIllegalArgumentExceptionIfNullInput() {
        assertThrows(IllegalArgumentException.class, () -> flight.setCode(null));
    }

    @Test
    void testSetCodeShouldReturnCorrectValue() {
        flight.setCode("AZ123");
        assertEquals("AZ123", flight.getCode());
    }

    @Test
    void testSetCompanyShouldReturnIllegalArgumentExceptionIfNullInput() {
        assertThrows(IllegalArgumentException.class, () -> flight.setCompany(null));
    }

    @Test
    void testSetCompanyShouldReturnCorrectValue() {
        flight.setCompany("Qantas");
        assertEquals("Qantas", flight.getCompany());
    }

    @Test
    void testSetDateFromShouldReturnIllegalArgumentExceptionIfNullInput() {
        assertThrows(IllegalArgumentException.class, () -> flight.setDateFrom(null));
    }

    @Test
    void testSetDateFromShouldReturnCorrectValue() {
        Timestamp tm1 = new Timestamp(1710912318);
        flight.setDateFrom(tm1);
        assertEquals(tm1, flight.getDateFrom());
    }
    @Test
    void testGetFormattedDateFromReturnsCorrectDate() {
        Timestamp tm1 = Timestamp.valueOf("2024-12-13 10:00:00");
        flight.setDateFrom(tm1);
        String expectedValue = formatTimestamp(tm1);
        assertEquals(expectedValue, flight.getFormattedDateFrom());
    }

    @Test
    void setDateFrom_shouldThrowWhenDateFromIsAfterDateTo() {
        Timestamp dateFrom = Timestamp.valueOf("2024-12-15 10:00:00");
        Timestamp dateTo = Timestamp.valueOf("2024-12-14 10:00:00");
        flight.setDateTo(dateTo);
        assertThrows(IllegalArgumentException.class, () -> flight.setDateFrom(dateFrom));
    }

    @Test
    void testSetDateToShouldReturnIllegalArgumentExceptionIfNullInput() {
        assertThrows(IllegalArgumentException.class, () -> flight.setDateTo(null));
    }

    @Test
    void testSetDateToShouldReturnCorrectValue() {
        Timestamp tm1 = Timestamp.valueOf("2024-12-13 20:00:00");
        flight.setDateTo(tm1);
        assertEquals(tm1, flight.getDateTo());
    }

    @Test
    void testGetFormattedDateReturnsCorrectDate() {
        Timestamp tm1 = Timestamp.valueOf("2024-12-13 20:00:00");
        flight.setDateTo(tm1);
        String expectedValue = formatTimestamp(tm1);
        assertEquals(expectedValue, flight.getFormattedDateTo());
    }

    @Test
    void setDateToShouldThrowWhenDateToIsBeforeDateFrom() {
        Timestamp dateFrom = Timestamp.valueOf("2024-12-13 10:00:00");
        flight.setDateFrom(dateFrom);
        Timestamp dateTo = Timestamp.valueOf("2024-12-12 10:00:00");
        assertThrows(IllegalArgumentException.class, () -> flight.setDateTo(dateTo));
    }

    @Test
    void testSetAirplaneShouldReturnIllegalArgumentExceptionIfNullInput() {
        assertThrows(IllegalArgumentException.class, () -> flight.setAirplane(null));
    }

    @Test
    void testSetAirplaneShouldReturnCorrectValue() {
        Airplane airplane2 = mock(Airplane.class);
        flight.setAirplane(airplane2);
        assertEquals(airplane2, flight.getAirplane());
    }

    @Test
    void testFlightClassToStringMethod() {
        String flightInfo = flight.toString();
        String expectedInfo = "Flight{Plane, date to=13/12/24 11:00:00, ', date from='13/12/24 10:00:00', depart from='Sydney', depart to='Melbourne', code=AX001', company=JetAir'}";
        assertEquals(expectedInfo, flightInfo);
    }

    private String formatTimestamp(Timestamp timestamp) {
        LocalDateTime dateTime = timestamp.toLocalDateTime();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yy HH:mm:ss");
        return dateTime.format(formatter);
    }



    @Test
    public void testSetFlightID_withZero() {
        flight.setFlightID(0);
        assertEquals(0, flight.getFlightID());
    }



}