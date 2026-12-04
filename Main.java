import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File tablesFile = new File("tables.csv");

        try( Scanner input = new Scanner(tablesFile)) {
            while(input.hasNextLine()) {
                String line = input.nextLine();
                System.out.println(line);
            }
        } catch(FileNotFoundException e){
            System.out.println("Could not find tables.csv.");
        }


    }
}
