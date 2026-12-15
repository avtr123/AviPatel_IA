public class Event {
    private final String type;
    private final long time;
    private final Party party;

    public Event(String type, long time, Party party) {
        this.type = type;
        this.time = time;
        this.party = party;
    }

    public String getType() {
        return type;
    }

    public long getTime() {
        return time;
    }

    public Party getParty() {
        return party;
    }
}
