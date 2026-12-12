import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class Simulation {
    private final ArrayList<Table> tables = new ArrayList<>();
    private final ArrayList<Party> parties = new ArrayList<>();

    private int openingMinute;
    private int closingMinute;
    private int maximumWaitTime;
    private int basePreparationTime;
    private int diningTime;
    private int cleanupTime;
    private int kitchenThreshold;
    private int extraMinutesPerDiner;

    public static void main(String[] args) {
        Simulation simulation = new Simulation();

        if (simulation.loadInputs()) {
            simulation.printSummary();
        }
    }

    public boolean loadInputs() {
        tables.clear();
        parties.clear();

        try {
            loadSettings();
            loadTables();
            loadParties();
            return true;
        } catch (FileNotFoundException e) {
            System.out.println("Could not open input file" + e);
        } catch (IllegalArgumentException e) {
            System.out.println("Input error: " + e);
        }
        tables.clear();
        parties.clear();
        return false;
    }

    private void loadSettings() throws FileNotFoundException {
        String file = "settings.csv";
        ArrayList<String> settingsSeen = new ArrayList<>();

        try (Scanner input = new Scanner(new File(file))) {
            checkHeader(input, file, "setting,value");
            int line = 1;

            while (input.hasNextLine()) {
                String row = input.nextLine();
                line++;
                if (row.trim().isEmpty()) {
                    continue;
                }

                String[] fields = readFields(row, 2, file, line);
                String setting = fields[0];
                String value = fields[1];

                if (settingsSeen.contains(setting)) {
                    throw inputError(file, line, "Duplicate setting: " + setting);
                }

                switch (setting) {
                    case "openingTime":
                        openingMinute = clockMinutes(value, file, line);
                        break;
                    case "closingTime":
                        closingMinute = clockMinutes(value, file, line);
                        break;
                    case "maximumWaitTime":
                        maximumWaitTime = wholeNumber(value, 0, setting, file, line);
                        break;
                    case "basePreparationTime":
                        basePreparationTime = wholeNumber(value, 0, setting, file, line);
                        break;
                    case "diningTime":
                        diningTime = wholeNumber(value, 1, setting, file, line);
                        break;
                    case "cleanupTime":
                        cleanupTime = wholeNumber(value, 0, setting, file, line);
                        break;
                    case "kitchenThreshold":
                        kitchenThreshold = wholeNumber(value, 0, setting, file, line);
                        break;
                    case "extraMinutesPerDiner":
                        extraMinutesPerDiner = wholeNumber(value, 0, setting, file, line);
                        break;
                    default:
                        throw inputError(file, line, "Unknown setting: " + setting);
                }

                settingsSeen.add(setting);
            }
        }

        if (settingsSeen.size() != 8) {
            throw new IllegalArgumentException(file + " is missing a required setting.");
        }

        if (closingMinute <= openingMinute) {
            throw new IllegalArgumentException(
                    file + ": Closing time must be after opening time.");
        }
    }

    private void loadTables() throws FileNotFoundException {
        String file = "tables.csv";
        ArrayList<String> tableIds = new ArrayList<>();

        try (Scanner input = new Scanner(new File(file))) {
            checkHeader(input, file, "tableId,capacity,permittedCombinations");
            int line = 1;

            while (input.hasNextLine()) {
                String row = input.nextLine();
                line++;
                if (row.trim().isEmpty()) {
                    continue;
                }

                String[] fields = readFields(row, 3, file, line);
                String id = fields[0];
                checkId(id, tableIds, file, line);

                int capacity = wholeNumber(fields[1], 1, "Capacity", file, line);

                ArrayList<String> combinations = new ArrayList<>();
                if (!fields[2].isEmpty()) {
                    for (String combination : fields[2].split(";")) {
                        combinations.add(combination.trim());
                    }
                }

                tables.add(new Table(id, capacity, combinations));
                tableIds.add(id);
            }
        } 
        if (tables.isEmpty()) {
            throw new IllegalArgumentException(file + " must contain at least one table.");
        }
    }

    private void loadParties() throws FileNotFoundException {
        String file = "arrivals.csv";
        ArrayList<String> partyIds = new ArrayList<>();

        try (Scanner input = new Scanner(new File(file))) {
            checkHeader(input, file, "partyId,arrivalTime,size");
            int line = 1;

            while (input.hasNextLine()) {
                String row = input.nextLine();
                line++;
                if (row.trim().isEmpty()) {
                    continue;
                }

                String[] fields = readFields(row, 3, file, line);
                String id = fields[0];
                checkId(id, partyIds, file, line);

                int arrivalMinute = clockMinutes(fields[1], file, line);
                if (arrivalMinute < openingMinute || arrivalMinute >= closingMinute) {
                    throw inputError(file, line,
                            "Arrival must be at or after opening and before closing.");
                }

                int size = wholeNumber(fields[2], 1, "Party size", file, line);
                int minutesAfterOpening = arrivalMinute - openingMinute;

                parties.add(new Party(id, minutesAfterOpening, size, parties.size()));
                partyIds.add(id);
            }
        }
    }

    private void printSummary() {
        long totalSeats = 0;
        long totalDiners = 0;

        System.out.println("RESTAURANT SEATING SIMULATION");
        System.out.println("All three input files loaded.");

        System.out.println("\nTables");
        for (Table table : tables) {
            System.out.println(table.getTableId() + " has "
                    + table.getCapacity() + " seats.");
            totalSeats += table.getCapacity();
        }

        System.out.println("\nArrivals");
        for (Party party : parties) {
            System.out.println(party.getPartyId() + " arrives at minute "
                    + party.getArrivalTime() + " with "
                    + party.getSize() + " diners.");
            totalDiners += party.getSize();
        }

        System.out.println("\nTables: " + tables.size());
        System.out.println("Total seats: " + totalSeats);
        System.out.println("Parties: " + parties.size());
        System.out.println("Total diners: " + totalDiners);

        System.out.println("\nSettings");
        System.out.println("Service length: " + (closingMinute - openingMinute) + " minutes");
        System.out.println("Maximum wait: " + maximumWaitTime + " minutes");
        System.out.println("Base preparation: " + basePreparationTime + " minutes");
        System.out.println("Dining: " + diningTime + " minutes");
        System.out.println("Cleanup: " + cleanupTime + " minutes");
        System.out.println("Kitchen threshold: " + kitchenThreshold + " diners");
        System.out.println("Extra prep per diner above threshold: " + extraMinutesPerDiner + " minutes");
    }

    private static void checkHeader(Scanner input, String file, String expected) {
        if (!input.hasNextLine() || !input.nextLine().trim().equals(expected)) {
            throw inputError(file, 1, "Expected header: " + expected);
        }
    }

    private static String[] readFields(String row, int count, String file, int line) {
        String[] fields = row.split(",", -1);
        if (fields.length != count) {
            throw inputError(file, line, "Expected " + count + " columns.");
        }

        for (int i = 0; i < fields.length; i++) {
            fields[i] = fields[i].trim();
        }
        return fields;
    }

    private static void checkId(String id, ArrayList<String> ids, String file, int line) {
        if (id.isEmpty()) {
            throw inputError(file, line, "ID is required.");
        }

        if (ids.contains(id)) {
            throw inputError(file, line, "Duplicate ID: " + id);
        }
    }

    private static int wholeNumber(String text, int minimum, String field, String file, int line) {
        try {
            int value = Integer.parseInt(text);
            if (value >= minimum) {
                return value;
            }
        } catch (NumberFormatException e) {
            //invalid numbers below
        }
        throw inputError(file, line, field + " must be a whole number of " + minimum + " or more.");
    }

    private static int clockMinutes(String time, String file, int line) {
        if (!time.matches("([01][0-9]|2[0-3]):[0-5][0-9]")) {
            throw inputError(file, line, "Time must be valid HH:mm.");
        }

        String[] parts = time.split(":");
        return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
    }

    private static IllegalArgumentException inputError(String file, int line, String message) {
        return new IllegalArgumentException(file + ", line " + line + ": " + message);
    }

}




/*File tablesFile = new File("tables.csv");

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
                input.nextLine();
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
                input.nextLine();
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
 */