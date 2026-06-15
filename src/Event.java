public class Event {
    private long id;
    private String title;
    private EventType eventType;
    private int maxParticipants;
    private int currentCount;

    public Event(long id, String title, EventType eventType, int maxParticipants, int currentCount) {
        this.id = id;
        this.title = title;
        this.eventType = eventType;
        this.maxParticipants = maxParticipants;
        this.currentCount = 0;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public EventType getEventType() {
        return eventType;
    }

    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(int maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public int getCurrentCount() {
        return currentCount;
    }

    public void setCurrentCount(int currentCount) {
        this.currentCount = currentCount;
    }

    public void printEventInfo(){
        System.out.println("Мероприятие: \"" + title + "\" [" + eventType + "]. Мест: " + currentCount + "/" + maxParticipants);
    }
}
