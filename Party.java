public class Party {
    private final String partyId;
    private final int arrivalTime;
    private final int size;
    private final int inputOrder;
    private Table assignedTable;
    private long seatingTime = -1;
    private long departureTime = -1;
    private long releaseTime = -1;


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

    public void seatAt(Table table, long time, int prepTime, int diningTime, int cleanupTime) {
        assignedTable = table;
        seatingTime = time;
        departureTime = time + prepTime + diningTime;
        releaseTime = departureTime + cleanupTime;
    }

    public Table getAssignedTable() {
        return assignedTable;
    }

    public long getDepartureTime() {
        return departureTime;
    }

    public long getReleaseTime() {
        return releaseTime;
    }

    public long getWaitingTime() {
        if (seatingTime == -1) {
            return -1;
        }
        return seatingTime - arrivalTime;
    }
}
