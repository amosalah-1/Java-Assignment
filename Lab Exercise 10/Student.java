public class Student {
    private String regNo;
    private String name;
    private double[] marks = new double[4];

    private static int count = 0;

    public Student(String regNo, String name) {
        this.regNo = regNo;
        this.name = name;
        count++;
    }

    public void setMark(int index, double mark) {
        if (index < 0 || index >= marks.length) {
            throw new IndexOutOfBoundsException(
                "Invalid mark index"
            );
        }

        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException(
                "Mark must be between 0 and 100"
            );
        }

        marks[index] = mark;
    }

    public double mean() {
        double total = 0;

        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
        }

        return total / marks.length;
    }

    public String grade() {
        double average = mean();

        if (average >= 70)
            return "A";
        else if (average >= 60)
            return "B";
        else if (average >= 50)
            return "C";
        else if (average >= 40)
            return "D";
        else
            return "E";
    }

    public static int getCount() {
        return count;
    }

    public String toString() {
        return "Reg No: " + regNo
            + ", Name: " + name
            + ", Mean: " + mean()
            + ", Grade: " + grade();
    }
}
