import java.util.ArrayList;

public class Table {
    private final String tableId;
    private final int capacity;
    private boolean available = true;
    private final ArrayList<String> permittedCombinations;

    public Table(String tableId, int capacity, ArrayList<String> permittedCombinations) {
        this.tableId = tableId;
        this.capacity = capacity;
        this.permittedCombinations = permittedCombinations;
    }

    public String getTableId() {
        return tableId;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isAvailable() {
        return available;
    }
    
    public void setAvailable(boolean available) {
        this.available = available;
    }

    public ArrayList<String> getPermittedCombinations() {
        return permittedCombinations;
    }


}