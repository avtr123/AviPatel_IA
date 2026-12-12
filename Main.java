import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        File tablesFile = new File("tables.csv");

        try {
            ArrayList<Table> tables = loadTables("tables.csv");
            ArrayList<Party> parties = loadParties("arrivals.csv");

            int totalSeats = 0;
            for (Table table : tables) {
                System.out.println(table.getId() + " has "
                        + table.getCapacity() + " seats.");
                totalSeats += table.getCapacity();
            }
            System.out.println("Tables: " + tables.size());
            System.out.println("Total seats: " + totalSeats);
        
            System.out.println();

            int totalDiners = 0;
            for (Party party : parties) {
                System.out.println(party.getId() + " arrives at "
                        + party.getArrivalTime() + " with "
                        + party.getSize() + " diners.");
                totalDiners += party.getSize();
            }
            System.out.println("Parties: " + parties.size());
            System.out.println("Total diners: " + totalDiners);
        } catch (FileNotFoundException e) {
            System.out.println("Could not open input file: " + e.getMessage());
        }
    }

    private static ArrayList<Table> loadTables(String filename)
            throws FileNotFoundException {
            ArrayList<Table> tables = new ArrayList<>();

        try (Scanner input = new Scanner(new File(filename))) {
            if (input.hasNextLine()) {
                input.nextLine(); // Skip the header.
            }

            while (input.hasNextLine()) {
                String[] fields = input.nextLine().split(",", -1);
                String id = fields[0].trim();
                int capacity = Integer.parseInt(fields[1].trim());
                String combinations = fields[2].trim();

                tables.add(new Table(id, capacity, combinations));
            }
        }

        return tables;
    }

    private static ArrayList<Party> loadParties(String filename)
            throws FileNotFoundException {
        ArrayList<Party> parties = new ArrayList<>();

        try (Scanner input = new Scanner(new File(filename))) {
            if (input.hasNextLine()) {
                input.nextLine(); // Skip the header.
            }

            while (input.hasNextLine()) {
                String[] fields = input.nextLine().split(",", -1);
                String id = fields[0].trim();
                String arrivalTime = fields[1].trim();
                int size = Integer.parseInt(fields[2].trim());

                parties.add(new Party(id, arrivalTime, size));
            }
        }

        return parties;
    }

}
