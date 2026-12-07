public class gpa_calculator {
    public static void main(String[] args) {
        double[] credits = {3.0, 3.0, 3.0, 2.0, 1.5};

        double[][] studentGrades = {
                {4.0, 4.0, 3.75, 3.75, 4.0},
                {4.0, 3.0, 2.75, 3.75, 4.0},
                {4.0, 4.0, 2.75, 2.75, 3.0},
                {4.0, 3.5, 4.0, 3.5, 2.75},
                {4.0, 3.25, 3.0, 3.75, 3.25}
        };

        double[] cgpa = new double[5];

        double totalCredits = 0;
        for (int j = 0; j < credits.length; j++) {
            totalCredits += credits[j];
        }
        for (int i = 0; i < studentGrades.length; i++) {
            double weightedSum = 0;
            for (int j = 0; j < studentGrades[i].length; j++) {
                weightedSum += studentGrades[i][j] * credits[j];
            }
            double cgpa_g = weightedSum / totalCredits;
            cgpa[i] = cgpa_g;
        }

        for(int i = 0; i < 5; i++){
            System.out.printf("Student #%d CGPA: %.2f\n ",i+1, cgpa[i]);
        }
    }
}
