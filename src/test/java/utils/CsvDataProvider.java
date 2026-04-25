package utils;

import org.testng.annotations.DataProvider;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvDataProvider {

    @DataProvider(name = "userData")
    public static Object[][] getUserData() {
        List<Object[]> data = new ArrayList<>();
        String filePath = "src/test/resources/testdata/users.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                if (isHeader) { isHeader = false; continue; }

                String[] values = line.split(",", -1);
                if (values.length < 3) {
                    System.out.println("Skipping malformed row: " + line);
                    continue;
                }

                data.add(new Object[]{
                    values[0].trim(), // phone
                    values[1].trim(), // otp
                    values[2].trim()  // collections (pipe-separated)
                });
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to read CSV: " + e.getMessage());
        }

        return data.toArray(new Object[0][]);
    }
}