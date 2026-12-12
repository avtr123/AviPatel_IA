import java.util.ArrayList;

public class Party {
    private final String partyId;
    private final int arrivalTime;
    private final int size;
    private final int inputOrder;

    public Party(String partyId, int arrivalTime, int size, int inputOrder) {
        this.partyId = partyId;
        this.arrivalTime = arrivalTime;
        this.size = size;
        this.inputOrder = inputOrder;
    }

    public String getPartyId() {
        return partyId;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public int getSize() {
        return size;
    }

    public int getInputOrder() {
        return inputOrder;
    }
    
}
