import java.util.Scanner;
public class Array1D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter size of array");
        int size = input.nextInt();
        int[] array = new int[size];
        boolean flag = false,stat=false;
        int choice;
        do {
            System.out.println("choose one of the following options:");
            System.out.println("1_Enter elements of array");
            System.out.println("2_Display elements of array");
            System.out.println("3_Ordering elements of array");
            System.out.println("4_Print Maximum element of array");
            System.out.println("5_Search a number within array");
            System.out.println("6_Enter data of student , display name and average");
            System.out.println("7_Display Even and Odd numbers of array 2 Dimensions ");
            System.out.println("6_Exit the program ");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    for (int i = 0; i < size; i++) {
                        System.out.println("Enter element " + (i + 1));
                        array[i] = input.nextInt();
                    }
                    flag = true;
                    break;
                case 2:
                    if (flag)
                        for (int i = 0; i < size; i++)
                            System.out.println(array[i]);
                    else
                        System.out.println("Sorry,not exist any element");
                    break;
                case 3:
                    if (flag) {

                        int temp;
                        System.out.println("What is type of ordering :");
                        System.out.println("1_Ascending order");//تصاعدي
                        System.out.println("2_Descending order");
                        int order = input.nextInt();
                        switch (order) {
                            case 1:
                                for (int i = 0; i < size; i++)
                                    for (int j = i + 1; j < size; j++)
                                        if (array[i] > array[j]) {
                                            temp = array[i];
                                            array[i] = array[j];
                                            array[j] = temp;
                                        }
                                stat = true;
                            break;
                            case 2:
                                for (int i = 0; i < size; i++)
                                    for (int j = i + 1; j < size; j++)
                                        if (array[i] < array[j]) {
                                            temp = array[i];
                                            array[i] = array[j];
                                            array[j] = temp;
                                        }
                            break;
                        }
                    } else
                        System.out.println("Sorry,not exist any element");
                    break;
                case 4:
                    if (flag) {
                        int max = array[0];
                        for (int i = 1; i < size; i++)
                            if (array[i] > max)
                                max = array[i];
                        System.out.println("Maximum element is " + max);
                    } else
                        System.out.println("Sorry,not exist any element");
                    break;
                case 5:
                    if (flag) {
                        int index = -1;
                        System.out.println("What is type of searching :");
                        System.out.println("1_Linear search");
                        System.out.println("2_Binary search");
                        int search = input.nextInt();
                        System.out.println("Enter number that you want to searching it :");
                        int number = input.nextInt();
                        switch (search) {
                            case 1:
                                for (int i = 0; i < size; i++)
                                    if (array[i] == number){
                                        index = i;
                                        break;
                                    }
                                if (index != -1)
                                    System.out.println("The number is exist in " + index);
                                else
                                    System.out.println("The number is not exist in array !!");
                                break;
                            case 2:
                                if (stat) {
                                    int start = 0;
                                    int end = size - 1;
                                    int mid;
                                    while (start <= end) {
                                        mid = (start + end) / 2;
                                        if (number == array[mid])
                                            index = mid;
                                        else if (number < array[mid])
                                            start = mid - 1;
                                        else
                                            end = mid + 1;
                                    }
                                    if (index != -1)
                                        System.out.println("The number is exist in " + index);
                                    else
                                        System.out.println("The number is not exist in array !!");
                                }else System.out.println("Sorry,You must be order ascending in the first !");
                                break;
                        }
                    } else
                        System.out.println("Sorry,not exist any element");
                break;
                case 6:
                    System.out.println("Enter number of students");
                    int students = input.nextInt();
                    System.out.println("Enter number of subjects");
                    int subjects = input.nextInt();
                    String[] studentsArray = new String[students];
                    float [][] grade = new float[students][subjects];
                    float [] average = new float[students];
                    for (int i = 0; i < students; i++) {
                        float totalGrades = 0;
                        System.out.println("Enter student " + (i + 1) + "'s name :");
                        studentsArray[i] = input.next();
                        for (int j = 0; j < subjects; j++) {
                            System.out.println("Enter subject " + (j + 1) + "'s grade :");
                            grade[i][j] = input.nextFloat();
                            totalGrades += grade[i][j];
                        }
                        average[i] = totalGrades / subjects;
                    }
                    for (int i = 0; i < students; i++) {
                        System.out.println("grade " + studentsArray[i] + ": " + average[i]);
                    }
                break;
                case 7:
                    int numbers[][]={{22,33,44,55},{43,23,78,12},{54,42,31,17}};
                    int even=0,odd=0;
                    for (int i = 0; i < numbers.length; i++) {
                        for (int j = 0; j < numbers[i].length; j++) {
                            if (numbers[i][j]%2==0)
                                even++;
                            else
                                odd++;
                        }
                    }
                    int []arrayEven=new int[even];
                    int []arrayOdd=new int[odd];
                    even=-1;
                    odd=-1;
                    for (int i = 0; i < numbers.length; i++) {
                        for (int j = 0; j < numbers[i].length; j++) {
                            if (numbers[i][j]%2==0) {
                                even++;
                                arrayEven[even] = numbers[i][j];
                            }
                            else {
                                odd++;
                                arrayOdd[odd] = numbers[i][j];
                            }
                        }
                    }
                    System.out.println("The number is even :");
                    for (int i = 0; i < arrayEven.length; i++) {
                        System.out.print(arrayEven[i]+" ");
                    }
                    System.out.println("\nThe number is odd :");
                    for (int i = 0; i < arrayOdd.length; i++) {
                        System.out.print(arrayOdd[i]+" ");
                    }
                    System.out.println();
                break;
                default:
                     System.out.println("The choice is wrong !!");
            }
        }while (choice!=6);
    }
}