import java.util.ArrayList;

public class Party {
    private String partyId;
    private String arrivalTime;
    private int size;
    private int status;
    private Arraylist<Table> assignedTables;
    private int seatingTime;
    private int departureTime;
    private int releaseTime;
    private int unseatedTime;
    private int unseatedReason;


    public Party(String partyId, String arrivalTime, int size) {
        this.partyId = partyId;
        this.arrivalTime = arrivalTime;
        this.size = size;
    }

    public void assignTables(Arraylist<Table> tables, int time){

    }

    public String getId() {
        return partyId;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public int getSize() {
        return size;
    }

}
