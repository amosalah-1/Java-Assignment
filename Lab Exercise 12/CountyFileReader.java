import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CountyFileReader {
    public static void main(String[] args) {

        try (BufferedReader reader =
                 new BufferedReader(new FileReader("counties.txt"))) {

            String county;
            int lineNumber = 1;

            while ((county = reader.readLine()) != null) {
                System.out.println(lineNumber + ". " + county);
                lineNumber++;
            }

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
