public class StudentMarkTest {

    static class InvalidMarkException extends RuntimeException {
        public InvalidMarkException(String message) {
            super(message);
        }
    }

    static class Student {
        private double mark;

        public void setMark(double mark) {
            if (mark < 0 || mark > 100) {
                throw new InvalidMarkException(
                    "Mark must be between 0 and 100."
                );
            }

            this.mark = mark;
        }

        public double getMark() {
            return mark;
        }
    }

    public static void main(String[] args) {
        Student student = new Student();

        try {
            student.setMark(120);

            System.out.println("Student mark: " + student.getMark());

        } catch (InvalidMarkException e) {
            System.out.println(e.getMessage());
        }
    }
}
