import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AirplaneTest {

    private Airplane airplane1;
    @BeforeEach
    void setUp(){
        airplane1 = new Airplane(100, "Airbus 380", 20, 150, 10);
    }
    //1. Ensure all fields/details for an airplane including Airplane ID, Airplane passengerSeatNumber, crewSeatNumber, etc., are tested.
    @Test
    void testIllegalAirplaneID(){
        int airplaneID = -1;
        int businessSeatNumber = 1;
        int ecoSeatNumber = 1;
        int crewSeatNumber = 1;
        assertThrows(IllegalArgumentException.class,
                () -> {new Airplane(airplaneID, "Airbus 380", businessSeatNumber, ecoSeatNumber, crewSeatNumber);});
    }

    @Test
    void testLegalAirplaneID(){
        int airplaneID = 1;
        int businessSeatNumber = 1;
        int ecoSeatNumber = 1;
        int crewSeatNumber = 1;
        assertDoesNotThrow(() -> {new Airplane(airplaneID, "Airbus 380", businessSeatNumber, ecoSeatNumber, crewSeatNumber);});
    }

    @Test
    void testIllegalAirplaneModel(){
        int airplaneID = 1;
        int businessSeatNumber = 1;
        int ecoSeatNumber = 1;
        int crewSeatNumber = 1;
        assertThrows(IllegalArgumentException.class,
                () -> {new Airplane(airplaneID, "", businessSeatNumber, ecoSeatNumber, crewSeatNumber);});
    }

    @Test
    void testLegalAirplaneModel(){
        int airplaneID = 1;
        int businessSeatNumber = 1;
        int ecoSeatNumber = 1;
        int crewSeatNumber = 1;
        assertDoesNotThrow(() -> {new Airplane(airplaneID, "Airbus 380", businessSeatNumber, ecoSeatNumber, crewSeatNumber);});
    }

    //2. Seat number must be in the range [1, 300].
    @Test
    void testMinIllegalBisSeatsNumber(){
        assertThrows(IllegalArgumentException.class, () -> {new Airplane(1, "Airbus 380", 0, 1, 1);});
    }

    @Test
    void testMinIllegalEcoSeatsNumber(){
        assertThrows(IllegalArgumentException.class, () -> {new Airplane(1, "Airbus 380", 1, 0, 1);});
    }

    @Test
    void testMinIllegalCrewSeatsNumber(){
        assertThrows(IllegalArgumentException.class, () -> {new Airplane(1, "Airbus 380", 1, 1, 0);});
    }

    @Test
    void testMaxIllegalBisSeatsNumber(){
        assertThrows(IllegalArgumentException.class, () -> {new Airplane(1, "Airbus 380", 301, 1, 1);});
    }

    @Test
    void testMaxIllegalEcoSeatsNumber(){
        assertThrows(IllegalArgumentException.class, () -> {new Airplane(1, "Airbus 380", 1, 301, 1);});
    }

    @Test
    void testMaxIllegalCrewSeatsNumber(){
        assertThrows(IllegalArgumentException.class, () -> {new Airplane(1, "Airbus 380", 1, 1, 301);});
    }

    @Test
    void testLegalSeatsNumber(){
        assertDoesNotThrow(() -> {new Airplane(1, "Airbus 380", 1, 1, 1);});
    }

    //3. Other tests.
    @Test
    void testGetAirplaneID(){
        assertEquals(100, airplane1.getAirplaneID());
    }

    @Test
    void testGetAirplaneModel(){
        assertEquals("Airbus 380", airplane1.getAirplaneModel());
    }

    @Test
    void testGetBisSeatsNumber(){
        assertEquals(20, airplane1.getBusinessSitsNumber());
    }

    @Test
    void testGetEcoSeatsNumber(){
        assertEquals(150, airplane1.getEconomySitsNumber());
    }

    @Test
    void testGetCrewSeatsNumber(){
        assertEquals(10, airplane1.getCrewSitsNumber());
    }

    @Test
    public void testGetAirplaneInfo() {
        assertEquals(1, Airplane.getAirPlaneInfo(1).getAirplaneID(), "Airplane ID should match");
        assertEquals("Boeing 777", Airplane.getAirPlaneInfo(1).getAirplaneModel(), "Airplane model should match");
        assertEquals(22, Airplane.getAirPlaneInfo(1).getBusinessSitsNumber(), "Business seat number should match");
        assertEquals(170, Airplane.getAirPlaneInfo(1).getEconomySitsNumber(), "Economy seat number should match");
        assertEquals(10, Airplane.getAirPlaneInfo(1).getCrewSitsNumber(), "Crew seat number should match");

        assertEquals(2, Airplane.getAirPlaneInfo(2).getAirplaneID(), "Airplane ID should match");
        assertEquals("Airbus A330", Airplane.getAirPlaneInfo(2).getAirplaneModel(), "Airplane model should match");
        assertEquals(18, Airplane.getAirPlaneInfo(2).getBusinessSitsNumber(), "Business seat number should match");
        assertEquals(100, Airplane.getAirPlaneInfo(2).getEconomySitsNumber(), "Economy seat number should match");
        assertEquals(8, Airplane.getAirPlaneInfo(2).getCrewSitsNumber(), "Crew seat number should match");
    }

    @Test
    public void testToString() {
        Airplane airplane = new Airplane(1,"Model", 2,3, 4);
        String result = airplane.toString();

        assertTrue(result.contains("Model"), "The toString output should contain the airplaneModel.");
        assertTrue(result.contains("2"), "The toString output should contain the businessSitsNumber.");
        assertTrue(result.contains("3"), "The toString output should contain the economySitsNumber.");
        assertTrue(result.contains("4"), "The toString output should contain the crewSitsNumber.");
    }

    @Test
    public void testSetAirplaneModelEqualNull() {
        Airplane airplane = new Airplane(); // Create empty airplane object
        assertNull(airplane.getAirplaneModel());
    }

    @Test
    public void testSetAirplaneIDNegative() {
        Airplane airplane = new Airplane(); // Create empty airplane object
        assertThrows(IllegalArgumentException.class, () -> {
            airplane.setAirplaneID(-1); // set airplane ID to negative
        }, "Airplane ID cannot be negative");
    }

    @Test
    public void testSetAirplaneIDZero() {
        Airplane airplane = new Airplane(); // Create empty airplane object
        airplane.setAirplaneID(0);
        assertEquals(0, airplane.getAirplaneID(), "Airplane ID should match");
    }

    @Test
    public void testSetAirplaneIDAboveZero() {
        Airplane airplane = new Airplane(); // Create empty airplane object
        airplane.setAirplaneID(1);
        assertEquals(1, airplane.getAirplaneID(), "Airplane ID should match");
    }

    @Test
    void testCheckSeatsNumberLowerBoundary() {
        Airplane airplane = new Airplane();
        assertTrue(airplane.checkSeatsNumber(1), "The method should return true for seat number 1");
    }

    @Test
    void testCheckSeatsNumberUpperBoundary() {
        Airplane airplane = new Airplane();
        assertTrue(airplane.checkSeatsNumber(300), "The method should return true for seat number 300");
    }

    @Test
    void testCheckSeatsNumberBelowLowerBoundary() {
        Airplane airplane = new Airplane();
        assertFalse(airplane.checkSeatsNumber(0), "The method should return false for seat number 0");
    }

    @Test
    void testCheckSeatsNumberAboveUpperBoundary() {
        Airplane airplane = new Airplane();
        assertFalse(airplane.checkSeatsNumber(301), "The method should return false for seat number 301");
    }

    @Test
    void testCheckSeatsNumberWithinRange() {
        Airplane airplane = new Airplane();
        assertTrue(airplane.checkSeatsNumber(150), "The method should return true for seat number 150");
    }

    @Test
    void testCheckSeatsNumberNegativeNumber() {
        Airplane airplane = new Airplane();
        assertFalse(airplane.checkSeatsNumber(-1), "The method should return false for negative seat number");
    }
}