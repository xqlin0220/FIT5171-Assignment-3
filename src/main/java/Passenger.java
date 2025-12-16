public class Passenger extends Person
{
    private String email;
    private String phoneNumber;
    private String cardNumber;
    private int securityCode;
    private String passport;
    // Define a constant instead of duplicating this literal "Input cannot be empty"
    private static final String EMPTY_INPUT_ERROR = "Input cannot be empty";

    private Passenger(Builder builder) {
        super(builder.firstName, builder.secondName, builder.age, builder.gender);
        this.email = builder.email;
        this.phoneNumber = builder.phoneNumber;
        this.cardNumber = builder.cardNumber;
        this.securityCode = builder.securityCode;
        this.passport = builder.passport;
    }

    public static class Builder {
        private String firstName;
        private String secondName;
        private int age;
        private String gender;
        private String email;
        private String phoneNumber;
        private String passport;
        private String cardNumber;
        private int securityCode;

        public Builder firstName(String val) {
            firstName = val;
            return this;
        }

        public Builder secondName(String val) {
            secondName = val;
            return this;
        }

        public Builder age(int val) {
            age = val;
            return this;
        }

        public Builder gender(String val) {
            gender = val;
            return this;
        }

        public Builder email(String val) {
            if (val == null || val.isEmpty()) {
                throw new IllegalArgumentException("Email cannot be null or empty");
            }
            if (!val.contains("@") || val.startsWith("@") || val.endsWith("@")) {
                throw new IllegalArgumentException("Email must follow the pattern username@domain.com");
            }
            email = val;
            return this;
        }

        public Builder phoneNumber(String val) {
            if (val == null || val.isEmpty()) {
                throw new IllegalArgumentException("Phone number cannot be null or empty");
            }
            phoneNumber = val;
            return this;
        }

        public Builder passport(String val) {
            if (val == null || val.isEmpty()) {
                throw new IllegalArgumentException("Passport cannot be null or empty");
            }
            if (val.length() > 9) {
                throw new IllegalArgumentException("Passport number should not be more than 9 characters long");
            }
            passport = val;
            return this;
        }

        public Builder cardNumber(String val) {
            if (val == null || val.isEmpty()) {
                throw new IllegalArgumentException(EMPTY_INPUT_ERROR);
            }
            cardNumber = val;
            return this;
        }

        public Builder securityCode(int val) {
            if (val <= 0) {
                throw new IllegalArgumentException("Security code must be positive");
            }
            securityCode = val;
            return this;
        }

        public Passenger build() {
            return new Passenger(this);
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (!email.contains("@") || email.startsWith("@") || email.endsWith("@")) {
            throw new IllegalArgumentException("Email must follow the pattern username@domain.com");
        }
        this.email  = email;
    }

    @Override
    public void setSecondName(String secondName) {
        if (secondName == null) {
            throw new IllegalArgumentException("Second name can not be null");
        }

        if (secondName.isEmpty()) {
            throw new IllegalArgumentException(EMPTY_INPUT_ERROR);
        }

        if (!Character.isLetter(secondName.charAt(0))) {
            throw new IllegalArgumentException("Second name should not start with a number or symbol");
        }

        if (!secondName.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("Second name can contain only lower-case and upper-case letters");
        }
        super.setSecondName(secondName);
    }

    @Override
    public void setFirstName(String firstName) {
        if (firstName == null) {
            throw new IllegalArgumentException("First name can not be null");
        }

        if (firstName.isEmpty()) {
            throw new IllegalArgumentException(EMPTY_INPUT_ERROR);
        }

        if (!Character.isLetter(firstName.charAt(0))) {
            throw new IllegalArgumentException("First name should not start with a number or symbol");
        }

        if (!firstName.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("First name can contain only lower-case and upper-case letters");
        }
        super.setFirstName(firstName);
    }

    public String getPassport() {
        return passport;
    }

    @Override
    public void setGender(String gender) {
        if (gender == null) {
            throw new IllegalArgumentException("Gender can not be null");
        }
        if (gender.isEmpty()) {
            throw new IllegalArgumentException(EMPTY_INPUT_ERROR);
        }
        super.setGender(gender);
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getSecurityCode() {
        return securityCode;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        if (cardNumber == null) {
            throw new IllegalArgumentException("Card number cannot be null");
        }
        if (cardNumber.isEmpty()) {
            throw new IllegalArgumentException(EMPTY_INPUT_ERROR);
        }
        this.cardNumber = cardNumber;
    }

    public void setSecurityCode(int securityCode) {
        if (securityCode == -1) {
            throw new IllegalArgumentException("Security code cannot be null");
        }
        this.securityCode = securityCode;
    }

    @Override
    public void setAge(int age) {
        if (age == -1) {
            throw new IllegalArgumentException("Age can not be null");
        }
        super.setAge(age);
    }

    public void setPassport(String passport) {
        if (passport == null || passport.isEmpty()) {
            throw new IllegalArgumentException("Passport cannot be null or empty");
        }
        if (passport.length() > 9) {
            throw new IllegalArgumentException("Passport number should not be more than 9 characters long");
        }
        this.passport = passport;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be null or empty");
        }
        // Validation for international phone numbers
        if (phoneNumber.startsWith("+")) {
            if (!phoneNumber.matches("^\\+\\d{10,12}$")) {
                throw new IllegalArgumentException("International phone number should start with '+' followed by 10 to 12 digits");
            }
        }
        // Validation for national phone numbers
        else if (phoneNumber.startsWith("04") || phoneNumber.startsWith("05")) {
            if (!phoneNumber.matches("^\\d{10}$")) {
                throw new IllegalArgumentException("National phone number should start with 04 or 05 and be 10 digits long");
            }
        } else {
            throw new IllegalArgumentException("Phone number must start with '+', '04', or '05'");
        }
        this.phoneNumber = phoneNumber;
    }




    @Override
    public String toString()
    {
        return "Passenger{" + " Fullname= "+ super.getFirstName()+" "+super.getSecondName()+
                " ,email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", passport='" + passport +
                '}';
    }
}
