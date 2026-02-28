package TrainingProgressEvalation;
import java.util.List;


class TrainingReport {

    private List<Trainee> trainees;

    public TrainingReport(List<Trainee> trainees) {
        this.trainees = trainees;
    }

    public void generateReport() {

        System.out.println("Trainee Details:");

        Trainee topPerformer = null;
        double highestScore = 0;

        for (Trainee t : trainees) {

            t.displayDetails();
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
