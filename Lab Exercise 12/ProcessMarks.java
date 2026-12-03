import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ProcessMarks {
    public static void main(String[] args) {

        try (BufferedReader reader =
                 new BufferedReader(new FileReader("marks.csv"))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                // Skip blank lines silently
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] fields = line.split(",");

                    // Check for missing fields
                    if (fields.length != 2) {
                        throw new IllegalArgumentException(
                            "Missing field"
                        );
                    }

                    String name = fields[0].trim();
                    double mark = Double.parseDouble(
                        fields[1].trim()
                    );

                    System.out.println(
                        name + " : " + mark
                    );

                } catch (IllegalArgumentException e) {

                    System.out.println(
                        "Skipping invalid line " + lineNumber
                    );
                }
            }

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
