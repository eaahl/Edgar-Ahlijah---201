public class assignment{

    public void executeGradeReport (double score){
        if (!validateScore(score)) {
            System.out.println("Invalid Score");
            return;
        }
        char grade = calculateLetterGrade(score);

        displayPerformanceMessage(grade);
    }

    //VERSION 1
    public double calculateClassAverage(double score1, double score2){
        double sum = score1 + score2;
        return sum/2;

    }

    //VERSION 2
    public double calculateClassAverage(double score1, double score2, double score3) {
        double sum = score1 + score2 + score3;
        return sum/3;
    }

    //VERSION 3
    public double calculateClassAverage (double []scores) {
        double sum = 0;
        for (double score : scores) {
            sum += score;
        }
        return sum/scores.length;
    }



}
