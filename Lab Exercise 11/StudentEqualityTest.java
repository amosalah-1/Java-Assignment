import java.util.Objects;

class Student {
    private String registrationNumber;
    private String name;

    public Student(String registrationNumber, String name) {
        this.registrationNumber = registrationNumber;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Student other = (Student) obj;

        return Objects.equals(
                registrationNumber,
                other.registrationNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(registrationNumber);
    }
}

public class StudentEqualityTest {
    public static void main(String[] args) {
        Student student1 =
                new Student("CS001", "Peter");

        Student student2 =
                new Student("CS001", "John");

        System.out.println(student1.equals(student2));
    }
}
