import java.util.Scanner;

public class ProgramStudents {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] subject = {"English Language", "Arabic Language", "Computer Skills", "Calculus101", "Programming Fundamentals", "Linear Algebra", "Physics"};
        System.out.println("Enter number of students: ");
        int students = input.nextInt();
        String []namesOfStudents = new String[students];
        float[][]gradeOfSubject = new float[students][7];
        float[] grades = new float[7];
        float[] hours = new float[7];
        float[] finalGrades = new float[7];
        float[] generalAverage = new float[students];
        float totalGrades;
        float totalHours;
        String [][]percentageOfSubject = new String[students][7];
        String []percentage = new String[students];
        boolean inputName = false,inputGrades = false;
        int choice;
        do {
            System.out.println("Choose one option of the following:");
            System.out.println("1_Enter names of students ");
            System.out.println("2_Enter grade of students ");
            System.out.println("3_Display information of students ");
            System.out.println("4_Who did students fail ?");
            System.out.println("5-Who is the first student ?");
            System.out.println("6-To Exit from the program.");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    for (int i = 0; i < students; i++) {
                        System.out.println("Enter student name#"+(i+1)+" : ");
                        namesOfStudents[i] = input.next();
                    }
                    inputName = true;
                break;
                case 2:
                    if (inputName){
                        for (int s = 0; s < students; s++) {
                            totalGrades = 0;
                            totalHours = 0;
                            System.out.println("Oh," + namesOfStudents[s]);
                            for (int i = 0; i < subject.length; i++) {
                                System.out.println("Enter your grade of subject " + subject[i] + " : ");
                                grades[i] = input.nextFloat();
                             //   System.out.println("Enter final grade of subject " + subject[i] + " : ");
                               if (i==0||i==1) {
                                   finalGrades[i] = 100;
                                   // System.out.println("Enter hours of subject " + subject[i] + " : ");
                                   hours[i] = 2;
                               }
                               else if (i==2||i==3||i==4||i==5) {
                                   finalGrades[i] = 150;
                                   hours[i] = 3;
                               }
                               else{
                                   finalGrades[i] =200;
                                   hours[i] = 4;
                               }
                                gradeOfSubject[s][i] = (grades[i] / finalGrades[i]) * 100;
                                totalGrades += gradeOfSubject[s][i] * hours[i];
                                percentageOfSubject[s][i] = "Failing";
                                if (gradeOfSubject[s][i] > 90) percentageOfSubject[s][i] = "Excellent";
                                else if (gradeOfSubject[s][i] > 80) percentageOfSubject[s][i] = "Very Good";
                                else if (gradeOfSubject[s][i] > 70) percentageOfSubject[s][i] = "Good";
                                else if (gradeOfSubject[s][i] > 50) percentageOfSubject[s][i] = "Accepted";
                                totalHours += hours[i];
                            }
                            generalAverage[s] = totalGrades / totalHours;
                            percentage[s] = "Failing";
                            if (generalAverage[s] > 90) percentage[s] = "Excellent";
                            else if (generalAverage[s] > 80) percentage[s] = "Very Good";
                            else if (generalAverage[s] > 70) percentage[s] = "Good";
                            else if (generalAverage[s] > 50) percentage[s] = "Accepted";
                        }
                        inputGrades = true;
                    }else
                        System.out.println("Please input students`names in the first!!");
                break;
                case 3:
                    if (inputName && inputGrades){
                        System.out.print("Name | ");

                            int k = 0;
                            while (k < subject.length) {
                                System.out.print(subject[k] + " | ");
                                k++;
                            }
                        System.out.print(" | Average | Percentage \n");
                        for (int s = 0; s < students; s++) {
                            System.out.print(namesOfStudents[s]+" | ");
                            for (int a = 0; a < subject.length; a++)
                                System.out.printf("%.2f%% %s |",gradeOfSubject[s][a],percentageOfSubject[s][a]);
                            System.out.println(generalAverage[s]+"%"+percentage[s]);
                        }
                    }
                    else
                        System.out.println("Please input students`grade and students`names in the first!!");
                break;
                case 4:
                    if (inputName && inputGrades)
                        for (int s = 0; s < students; s++)
                            if (generalAverage[s] <50){
                                System.out.println("students failed are ");
                                System.out.println(namesOfStudents[s] +" "+generalAverage[s]+" "+percentage[s]);
                            }
                    else
                        System.out.println("In the first input students`grade and students`names!!");
                break;
                case 5:
                    if (inputName && inputGrades){
                        float maxGrade = generalAverage[0];
                        int ord=0;
                        for (int s = 0; s < students; s++)
                            if (maxGrade < generalAverage[s]){
                                generalAverage[s]=maxGrade;
                                ord=s;
                            }
                        System.out.println("First student in the class is "+namesOfStudents[ord]+" "+generalAverage[ord]+" "+percentage[ord]);
                    }
                    else
                        System.out.println("Please input students`grade and students`names!!");
                break;
                default:
                    System.out.println("Your choice is wrong!");
            }
        }while (choice !=6);
    }
}