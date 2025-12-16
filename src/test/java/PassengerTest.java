import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PassengerTest {
    private Passenger passenger1;
    private Person person1;
    private Passenger passenger;

    @BeforeEach
    public void setUp() {
        // Create a passenger object
        passenger1 = new Passenger.Builder()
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
        // Create the mock object of person
        person1 = mock(Person.class);
        passenger = new Passenger.Builder().build();
    }

    @Test
        // 1. Test all the required fields for passenger
    void testAllFieldsOfThePassengerShouldReturnCorrectValue() {
        // Mock the person behaviour
        when(person1.getFirstName()).thenReturn("Dan");
        when(person1.getSecondName()).thenReturn("Murphy");
        when(person1.getAge()).thenReturn(100);
        when(person1.getGender()).thenReturn("Man");

        assertEquals(person1.getFirstName(), passenger1.getFirstName());
        assertEquals(person1.getSecondName(), passenger1.getSecondName());
        assertEquals(person1.getAge(), passenger1.getAge());
        assertEquals(person1.getGender(), passenger1.getGender());

        assertEquals("0423115611", passenger1.getPhoneNumber());
        assertEquals("lm@domain.com", passenger1.getEmail());
        assertEquals("EL2299", passenger1.getPassport());
        assertEquals("222333444555", passenger1.getCardNumber());
        assertEquals(23, passenger1.getSecurityCode());
    }

    @Test
        // 2. Test wrong mobile prefix for number within Australia
    void testWrongIndicatorOfNationalPhoneNumberThrowAnException() {
        // Incorrect prefix and format for national number
        assertThrows(IllegalArgumentException.class, () -> passenger.setPhoneNumber("0312345678"));
    }

    @Test
        // 3. Test wrong mobile prefix for internation audience
    void testWrongIndicatorOfInternationalPhoneNumberThrowAnException() {
        // Incorrect format (missing '+')
        assertThrows(IllegalArgumentException.class, () -> passenger.setPhoneNumber("123456789012"));
    }

    @Test
        // 4. Test wrong mobile number length for number within Australia
    void testWrongLengthOfNationalPhoneNumberThrowAnException() {
        // Test with a national number that is too long
        Exception exception = assertThrows(IllegalArgumentException.class, () -> passenger.setPhoneNumber("041234567890"));
        assertEquals("National phone number should start with 04 or 05 and be 10 digits long", exception.getMessage());
    }

    @Test
        // 5. Test wrong mobile number length for internation audience
    void testWrongLengthOfInternationalPhoneNumberThrowAnException() {
        assertThrows(IllegalArgumentException.class, () -> passenger.setPhoneNumber("+1234567890123")); // This should be 13 digits, assuming you allow up to 12.
    }

    @Test
        // 6. Test invalid email pattern that doesn't follow “abc@domain.com”
    void testInvalidEmailPatternThrowAnException() {
        assertThrows(IllegalArgumentException.class, () -> passenger.setEmail("usernamedomain.com")); // No '@' sign.
    }


    @Test
        // 7. Test the length of passport number that over 9 character
    void testLengthOfPassportNumberThrowAnException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger1.setPassport("EL229934564");
        });
        assertEquals("Passport number should not be more than 9 characters long", exception.getMessage());
    }

    @Test
        // 8. Test the phone number field is not being filled
    void testSetPhoneNumberShouldReturnIllegalArgumentExceptionIfNullInput() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> passenger.setPhoneNumber(null));
        assertEquals("Phone number cannot be null or empty", exception.getMessage());
    }

    @Test
        // 9. Test the email field is not being filled
    void testSetEmailShouldReturnIllegalArgumentExceptionIfNullInput() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> passenger.setEmail(null));
        assertEquals("Email cannot be null or empty", exception.getMessage());
    }

    @Test
        // 10. Test the passport field is not being filled
    void testSetPassportShouldReturnIllegalArgumentExceptionIfNullInput() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> passenger.setPassport(null));
        assertEquals("Passport cannot be null or empty", exception.getMessage());
    }

    @Test
        // 11. Test the card number is not being filled
    void testSetCardNumberShouldReturnIllegalArgumentExceptionIfNullInput() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger1.setCardNumber(null);
        });
        assertEquals("Card number cannot be null", exception.getMessage());
    }

    @Test
        // 12. Test the security code is not being filled
    void testSetSecurityCodeShouldReturnIllegalArgumentExceptionIfNullInput() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger1.setSecurityCode(-1);
        });
        assertEquals("Security code cannot be null", exception.getMessage());
    }

    @Test
        // 21. Test the gender field is not being filled
    void testSetGenderShouldReturnIllegalArgumentExceptionIfNullInput() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger1.setGender(null);
        });
        assertEquals("Gender can not be null", exception.getMessage());
    }

    @Test
        // 22. Test the gender field is empty
    void testSetGenderShouldReturnIllegalArgumentExceptionIfEmptyInput() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger1.setGender("");
        });
        assertEquals("Input cannot be empty", exception.getMessage());
    }

    @Test
        // 23. Test the age field is invalid
    void testSetAgeShouldReturnIllegalArgumentExceptionIfInvalidInput() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger1.setAge(-1);
        });
        assertEquals("Age can not be null", exception.getMessage());
    }

    @Test
        // 24. Test the phone number is too short
    void testSetPhoneNumberShouldReturnIllegalArgumentExceptionIfTooShort() {
        // Correct message to match the actual error thrown
        Exception exception = assertThrows(IllegalArgumentException.class, () -> passenger.setPhoneNumber("+1234567"));
        assertEquals("International phone number should start with '+' followed by 10 to 12 digits", exception.getMessage());
    }

    @Test
        // 25. Test the phone number is too long
    void testSetPhoneNumberShouldReturnIllegalArgumentExceptionIfTooLong() {
        // This should fail because it has too many digits for a national number.
        assertThrows(IllegalArgumentException.class, () -> passenger.setPhoneNumber("04123456789012"));
    }

    @Test
        // 26. Test the email field does not have a domain
    void testSetEmailShouldReturnIllegalArgumentExceptionIfNoDomain() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> passenger.setEmail("email@"));
        assertEquals("Email must follow the pattern username@domain.com", exception.getMessage());
    }

    @Test
        // 27. Test the email field does not have a username
    void testSetEmailShouldReturnIllegalArgumentExceptionIfNoUsername() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger1.setEmail("@domain.com");
        });
        assertEquals("Email must follow the pattern username@domain.com", exception.getMessage());
    }


    @Test
        // 28. Test the passport field is empty
    void testSetPassportShouldReturnIllegalArgumentExceptionIfEmptyInput() {
        // Correct expectation to match the actual error message
        Exception exception = assertThrows(IllegalArgumentException.class, () -> passenger.setPassport(""));
        assertEquals("Passport cannot be null or empty", exception.getMessage());
    }

    @Test // 29. Test the passport length is valid (boundary condition)
    void testSetPassportShouldNotThrowExceptionIfLengthIsNine() {
        assertDoesNotThrow(() -> passenger1.setPassport("123456789"));
    }

    @Test
    public void testSetSecondName() {
        // Valid second name
        passenger.setSecondName("Smith");
        assertEquals("Smith", passenger.getSecondName());

        // Second name is null
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setSecondName(null);
        });
        assertEquals("Second name can not be null", exception.getMessage());

        // Second name is empty
        exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setSecondName("");
        });
        assertEquals("Input cannot be empty", exception.getMessage());

        // Second name starts with a number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setSecondName("1Smith");
        });
        assertEquals("Second name should not start with a number or symbol", exception.getMessage());

        // Second name contains invalid characters
        exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setSecondName("Sm!th");
        });
        assertEquals("Second name can contain only lower-case and upper-case letters", exception.getMessage());
    }

    @Test
    public void testSetFirstName() {
        // Valid second name
        passenger.setFirstName("Harry");
        assertEquals("Harry", passenger.getFirstName());

        // Second name is null
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setFirstName(null);
        });
        assertEquals("First name can not be null", exception.getMessage());

        // Second name is empty
        exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setFirstName("");
        });
        assertEquals("Input cannot be empty", exception.getMessage());

        // Second name starts with a number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setFirstName("1Harry");
        });
        assertEquals("First name should not start with a number or symbol", exception.getMessage());

        // Second name contains invalid characters
        exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setFirstName("H@rry");
        });
        assertEquals("First name can contain only lower-case and upper-case letters", exception.getMessage());
    }

    @Test
    public void testToString() {

        // Call the method under test
        String result = passenger1.toString();

        // Assert statements to ensure the toString method includes all required fields.
        assertTrue(result.contains("lm@domain.com"), "The toString output should contain the email.");
        assertTrue(result.contains("0423115611"), "The toString output should contain the phone number.");
        assertTrue(result.contains("EL2299"), "The toString output should contain the passport number.");
    }

}

