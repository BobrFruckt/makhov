public class ExercisePlan {
    private int id;
    private int clientId;
    private String exerciseName;
    private int sets;
    private int repetitions;
    private String progress;

    public ExercisePlan(int id, int clientId, String exerciseName, int sets, int repetitions, String progress) {
        this.id = id;
        this.clientId = clientId;
        this.exerciseName = exerciseName;
        this.sets = sets;
        this.repetitions = repetitions;
        this.progress = progress;
    }
    // геттеры и сеттеры
    public int getId() { return id; }
    public int getClientId() { return clientId; }
    public String getExerciseName() { return exerciseName; }
    public int getSets() { return sets; }
    public int getRepetitions() { return repetitions; }
    public String getProgress() { return progress; }
    public void setSets(int sets) { this.sets = sets; }
    public void setRepetitions(int repetitions) { this.repetitions = repetitions; }
    public void setProgress(String progress) { this.progress = progress; }
}