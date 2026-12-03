import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CountyFileWriter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try (FileWriter writer = new FileWriter("counties.txt")) {

            for (int i = 1; i <= 5; i++) {
                System.out.print("Enter county " + i + ": ");
                String county = input.nextLine();

                writer.write(county + System.lineSeparator());
            }

            System.out.println("County names saved successfully.");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        input.close();
    }
}
