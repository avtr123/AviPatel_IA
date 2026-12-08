public class Party {
    private String id;
    private String arrivalTime;
    private int size;

    public Party(String id, String arrivalTime, int size) {
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.size = size;
    }

    public String getId() {
        return id;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public int getSize() {
        return size;
    }

}
