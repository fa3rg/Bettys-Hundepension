public class Dog {

    // Instance variables
    private int dogID;
    private String name;
    private int age;
    private String race;
    private String preferredMeal;
    private boolean vaccinated;
    private boolean insured;
    private boolean fleaTreated;
    private String specialNeeds;
    private float weight;
    private int ownerID;
    private int vetID;
    private int expectedStayDuration;

    // Constructor with parameters
    public Dog(int dogID, String name, int age, String race,
               String preferredMeal, boolean vaccinated,
               boolean insured, boolean fleaTreated,
               String specialNeeds, float weight, int ownerID, int vetID, int expectedStayDuration) {

        this.dogID = dogID;
        this.name = name;
        this.age = age;
        this.race = race;
        this.preferredMeal = preferredMeal;
        this.vaccinated = vaccinated;
        this.insured = insured;
        this.fleaTreated = fleaTreated;
        this.specialNeeds = specialNeeds;
        this.weight = weight;
        this.ownerID = ownerID;
        this.vetID = vetID;
        this.expectedStayDuration = expectedStayDuration;

    }

    // Empty constructor (needed by JDBI's mapToBean)
    public Dog(){

    }

    // Setters (used automatically by .mapToBean)
    public void setDogID(int dogID) {
        this.dogID = dogID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public void setPreferredMeal(String preferredMeal) {
        this.preferredMeal = preferredMeal;
    }

    public void setVaccinated(boolean vaccinated) {
        this.vaccinated = vaccinated;
    }

    public void setInsured(boolean insured) {
        this.insured = insured;
    }

    public void setFleaTreated(boolean fleaTreated) {
        this.fleaTreated = fleaTreated;
    }

    public void setSpecialNeeds(String specialNeeds) {
        this.specialNeeds = specialNeeds;
    }

    public void setWeight(float weight){this.weight = weight;}

    public void setOwnerID(int ownerID) {
        this.ownerID = ownerID;
    }

    public void setVetID(int vetID) {
        this.vetID = vetID;
    }

    public void setExpectedStayDuration(int expectedStayDuration) {
        this.expectedStayDuration = expectedStayDuration;
    }

    // Getters for retrieving info
    public int getDogID() { return dogID; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getRace() { return race; }
    public String getPreferredMeal() { return preferredMeal; }
    public boolean isVaccinated() { return vaccinated; }
    public boolean isInsured() { return insured; }
    public boolean isFleaTreated() { return fleaTreated; }
    public String getSpecialNeeds() { return specialNeeds; }
    public float getWeight() { return weight; }
    public int getOwnerID() { return ownerID; }
    public int getVetID() { return vetID; }
    public int getExpectedStayDuration() { return expectedStayDuration; }

}