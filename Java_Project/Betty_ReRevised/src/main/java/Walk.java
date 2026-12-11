import java.time.LocalDate;

public class Walk {

    // Instance variables
    private int walkID;
    private float duration;
    private LocalDate date;
    private float distance;
    private int dogID;

    // Constructor with parameters
    public Walk(int walkID, float duration, LocalDate date, float distance, int dogID) {
        this.walkID = walkID;
        this.duration = duration;
        this.date = date;
        this.distance = distance;
        this.dogID = dogID;
    }

    // Empty constructor
    public Walk(){

    }

    // Getters
    public int getWalkID() {
        return walkID;
    }

    public float getDuration() {
        return duration;
    }

    public LocalDate getDate() { return date; }

    public float getDistance() {
        return distance;
    }

    public int getDogID() {
        return dogID;
    }

    // Setters
    public void setWalkID(int walkID) {
        this.walkID = walkID;
    }

    public void setDuration(float duration) {
        this.duration = duration;
    }

    public void setDate(LocalDate date) { this.date = date;}

    public void setDistance(float distance) {
        this.distance = distance;
    }

    public void setDogID(int dogID) {
        this.dogID = dogID;
    }

}
