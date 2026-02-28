package Task1;

import java.util.List;

public class TrainingReport {

    public void generateReport(List<Trainee> trainees) {

        Trainee topPerformer = null;
        double highestScore = 0;

        System.out.println("Trainee Details:");

        for (Trainee t : trainees) {
            t.displayDetails();   // Polymorphism
            double score = t.calculateProgressScore();
            System.out.println("Progress Score: " + score);
            System.out.println();

            if (score > highestScore) {
                highestScore = score;
                topPerformer = t;
            }
        }

        System.out.println("Top Performer:");
        System.out.println(topPerformer.name + " with a score of " + highestScore);
    }
}