public class StudentTest {
    public static void main(String[] args) {
        Student[] students = new Student[5];

        students[0] = new Student("CS001", "Peter");
        students[1] = new Student("CS002", "Mary");
        students[2] = new Student("CS003", "John");
        students[3] = new Student("CS004", "Jane");
        students[4] = new Student("CS005", "David");

        students[0].setMark(0, 80);
        students[0].setMark(1, 75);
        students[0].setMark(2, 90);
        students[0].setMark(3, 85);

        students[1].setMark(0, 60);
        students[1].setMark(1, 65);
        students[1].setMark(2, 70);
        students[1].setMark(3, 55);

        students[2].setMark(0, 45);
        students[2].setMark(1, 50);
        students[2].setMark(2, 55);
        students[2].setMark(3, 60);

        students[3].setMark(0, 90);
        students[3].setMark(1, 85);
        students[3].setMark(2, 95);
        students[3].setMark(3, 80);

        students[4].setMark(0, 70);
        students[4].setMark(1, 72);
        students[4].setMark(2, 68);
        students[4].setMark(3, 75);

        // Bubble sort by mean in descending order
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - 1 - i; j++) {
                if (students[j].mean() < students[j + 1].mean()) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }

        System.out.println("Class List Sorted by Mean");

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        System.out.println("Students created: "
            + Student.getCount());
    }
}
