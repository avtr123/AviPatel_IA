import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File tablesFile = new File("tables.csv");

        try( Scanner input = new Scanner(tablesFile)) {
            int tableCount = 0;
            int totalSeats = 0;

            if(input.hasNextLine()); {
                input.nextLine();
            }

            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] fields = line.split(",", -1);
                
                String tableId = fields[0];
                int capacity = Integer.parseInt(fields[1]);

                System.out.println(tableId + " has " + capacity + " seats. ");
                tableCount++;
                totalSeats += capacity;
            }
            
            System.out.println("Tables: " + tableCount);
            System.out.println("Total seats: " + totalSeats);
        } catch(FileNotFoundException e){
            System.out.println("Could not find tables.csv.");
        }


    }
}
