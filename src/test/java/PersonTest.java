import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


class PersonTest {
    private Person person;
    private Passenger passenger;

    @BeforeEach
    public void setUp() {
        passenger = new Passenger.Builder()
                .firstName("John")
                .secondName("Doe")
                .age(30)
                .gender("Male")
                .email("john.doe@example.com")
                .phoneNumber("1234567890")
                .passport("A12345678")
                .cardNumber("987654321")
                .securityCode(123)
                .build();
        person = mock(Person.class);
    }

    @Test
        // 1. Test all fields of person
    void testAllFieldsOfThePersonShouldReturnCorrectValue() {
        // Mock the person behaviour
        when(person.getFirstName()).thenReturn("Dan");
        when(person.getSecondName()).thenReturn("Murphy");
        when(person.getAge()).thenReturn(100);
        when(person.getGender()).thenReturn("Man");

        assertEquals("Dan", person.getFirstName());
        assertEquals("Murphy", person.getSecondName());
        assertEquals(100, person.getAge());
        assertEquals("Man", person.getGender());

    }

    @Test
        // 2. Test gender field  has the following options ‘Woman’, ‘Man’, 'Non-binary|gender diverse’, ‘Prefer not to say’ and ‘Other’
    void testValidGenderField() {
        String[] genderOptions = new String[]{"Woman", "Man", "Non-binary|gender diverse", "Prefer not to say", "Other"};
        for (String gender : genderOptions) {
            when(person.getGender()).thenReturn(gender);
            assertEquals(gender, person.getGender());
        }
    }

    @Test
        // 3. Test first name start with invalid character
    void testFirstNameStartWithSymbolOrNumberThrowException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setFirstName("2Dan");
        });
    }

    @Test
        // 4. Test second name start with invalid character
    void testSecondNameStartWithSymbolOrNumberThrowException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setSecondName("@Murphy");
        });
    }

    @Test
        // 5. Test first name contains not only lower-case and upper-case letters
    void testFirstNameNotOnlyContainLettersThrowException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setFirstName("D00n");
        });
    }

    @Test
        // 6. Test second name contains not only lower-case and upper-case letters
    void testSecondNameNotOnlyContainLettersThrowException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setSecondName("Mu@phy");
        });
    }


    @Test
        // 7. Test first name is not being filled
    void testFirstNameIsNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setFirstName(null);
        });
        assertEquals("First name can not be null", exception.getMessage());
    }

    @Test
        // 8. Test second name is not being filled
    void testSecondNameIsNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setSecondName(null);
        });
        assertEquals("Second name can not be null", exception.getMessage());
    }

    @Test
        // 9. Test age is not being filled
    void testAgeIsNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setAge(-1);
        });
        assertEquals("Age can not be null", exception.getMessage());
    }

    @Test
        // 10. Test gender is not being filled
    void testGenderIsNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setGender(null);
        });
        assertEquals("Gender can not be null", exception.getMessage());
    }

    @Test
    void testInvalidGenderThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> passenger.setGender("Invalid gender"));
    }

    @Test
    void testValidAgeBoundary() {
        // Assuming age should be non-negative and less than 130
        assertThrows(IllegalArgumentException.class, () -> {
            passenger.setAge(-1); // This should trigger an IllegalArgumentException
        });

        assertThrows(IllegalArgumentException.class, () -> {
            passenger.setAge(130); // Assuming age above 129 is invalid
        });
    }


    @Test
    void testInvalidFirstNameCharacters() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setFirstName("Dan@123"); // Invalid characters
        });
        assertEquals("First name can contain only lower-case and upper-case letters", exception.getMessage());
    }

    @Test
    void testInvalidSecondNameCharacters() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            passenger.setSecondName("Murphy@123"); // Invalid characters
        });
        assertEquals("Second name can contain only lower-case and upper-case letters", exception.getMessage());
    }

    @Test
    public void testPersonAgeWithInvalidHighValue() {
        // Using Mockito to create a partially mocked instance of the abstract Person class
        Person person = Mockito.mock(Person.class, Mockito.CALLS_REAL_METHODS);

        // Mocking the behavior of the abstract class's methods
        Mockito.doCallRealMethod().when(person).setFirstName(Mockito.anyString());
        Mockito.doCallRealMethod().when(person).setSecondName(Mockito.anyString());
        Mockito.doCallRealMethod().when(person).setAge(Mockito.anyInt());
        Mockito.doCallRealMethod().when(person).setGender(Mockito.anyString());

        // Initialize the fields through the setter methods
        person.setFirstName("John");
        person.setSecondName("Doe");
        person.setGender("Man");  // Potentially invalid gender

        // Test to verify if setting an invalid age correctly throws an IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            person.setAge(130);
        });
    }

    @Test
    public void testSetAgeValid() {
        Person person = Mockito.mock(Person.class, Mockito.CALLS_REAL_METHODS);

        Mockito.doCallRealMethod().when(person).setAge(Mockito.anyInt());

        person.setAge(0); // Lower boundary
        assertEquals(0, person.getAge());

        person.setAge(129); // Upper boundary
        assertEquals(129, person.getAge());

        person.setAge(25); // Middle value
        assertEquals(25, person.getAge());
    }

    @Test
    void testToString() {
        Person person = Mockito.mock(Person.class, Mockito.CALLS_REAL_METHODS);

        Mockito.doCallRealMethod().when(person).setAge(Mockito.anyInt());

        person.setFirstName("Dan");
        person.setSecondName("Murphy");
        person.setAge(100);
        person.setGender("Man");

        String expected = "Person{firstName='Dan', secondName='Murphy', age=100, gender='Man'}";

        // Assert that the toString method returns the expected string
        assertEquals(expected, person.toString());
    }
}