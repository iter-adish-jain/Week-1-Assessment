package Task1;

public abstract class Trainee {
    protected String id;
    protected String name;
    protected String trainingType;

    public Trainee(String id, String name, String trainingType) {
        this.id = id;
        this.name = name;
        this.trainingType = trainingType;
    }

    // Abstract Method
    public abstract double calculateProgressScore();

    // Concrete Method
    public void displayDetails() {
        System.out.println(id + " - " + name + " - " + trainingType);
    }
}
