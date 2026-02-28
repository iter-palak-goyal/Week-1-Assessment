package TrainingProgressEvalation;

import java.util.ArrayList;
import java.util.List;


// Main Class
public class TrainingProgressEvauation {

    public static void main(String[] args) {

        List<Trainee> traineeList = new ArrayList<>();

        // Using given dataset
        traineeList.add(new TechnicalTrainee("T01", "Amit", 12));
        traineeList.add(new SoftSkillTrainee("T02", "Neha", 15));
        traineeList.add(new TechnicalTrainee("T03", "Rohit", 9));
        traineeList.add(new SoftSkillTrainee("T04", "Sneha", 20));

        TrainingReport report = new TrainingReport(traineeList);
        report.generateReport();
    }
}
