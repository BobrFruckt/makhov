public class Workout {
    private int id;
    private int clientId;
    private int trainerId;
    private String dateTime;
    private int duration;

    public Workout(int id, int clientId, int trainerId, String dateTime, int duration) {
        this.id = id;
        this.clientId = clientId;
        this.trainerId = trainerId;
        this.dateTime = dateTime;
        this.duration = duration;
    }
    // геттеры и сеттеры
    public int getId() { return id; }
    public int getClientId() { return clientId; }
    public int getTrainerId() { return trainerId; }
    public String getDateTime() { return dateTime; }
    public int getDuration() { return duration; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }
    public void setDuration(int duration) { this.duration = duration; }
}