import java.util.Arrays;
import java.util.List;

public abstract class Person //abstract class Person
{
    private String firstName;
    private String secondName;
    private int age;
    private String gender;

    protected Person(){}

    protected Person(String firstName, String secondName, int age, String gender){
        this.age=age;
        this.firstName=firstName;
        this.secondName=secondName;
        this.gender=gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 129) { // Adjust the condition based on your requirements
            throw new IllegalArgumentException("Age must be between 0 and 129.");
        }
        this.age = age;
    }


    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        List<String> validGenders = Arrays.asList("Woman", "Man", "Non-binary|gender diverse", "Prefer not to say", "Other");
        if (gender == null || !validGenders.contains(gender)) {
            throw new IllegalArgumentException("Invalid gender specified");
        }
        this.gender = gender;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    @Override
    public String toString()
    {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", secondName='" + secondName + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }
}
