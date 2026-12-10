public class Table {
    private String id;
    private int capacity;
    private String permittedCombinations;

    public Table(String id, int capacity, String permittedCombinations) {
        this.id = id;
        this.capacity = capacity;
        this.permittedCombinations = permittedCombinations;
    }

    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getPermittedCombinations() {
        return permittedCombinations;
    }

    public boolean isAvailable() {
        return (capacity == 0);
    }

    public void setAvailable(boolean available){
        
    }
}