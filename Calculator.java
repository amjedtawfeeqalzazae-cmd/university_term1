import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        do {
            System.out.println(" choose one operations :");
            System.out.println("1- calculator ");
            System.out.println("2-task today");
            System.out.println("3-Exit of program !!");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("enter first number : ");
                    float n1 = input.nextInt();
                    System.out.println(" choose one operations \t,+\t-\t*\t/ :");
                    char op = input.next().charAt(0);
                    System.out.println("enter second number : ");
                    float n2 = input.nextInt();
                    switch (op) {
                        case '+':
                            System.out.println(n1 + "+" + n2 + "=" + (n1 + n2));
                            break;
                        case '-':
                            System.out.println(n1 + "-" + n2 + "=" + (n1 - n2));
                            break;
                        case '*':
                            System.out.println(n1 + "*" + n2 + "=" + (n1 * n2));
                            break;
                        case '/':
                            System.out.println(n1 + "/" + n2 + "=" + (n1 / n2));
                            break;
                        default:
                            System.out.println("Invalid input operations");
                    }
                    break;
                case 2:
                    input.nextLine();
                    System.out.println("enter today :");
                    String day = input.nextLine().toLowerCase();

                    switch (day) {
                        case "sunday":
                            System.out.println("study");
                            break;
                        case "monday":
                            System.out.println("exam");
                            break;
                        case "tuesday":
                            System.out.println("work on the bus");
                            break;
                        case "wednesday":
                            System.out.println("clean the clothes ");
                            break;
                        case "thursday":
                            System.out.println("sleeping");
                            break;
                        case "friday":
                            System.out.println("weekend");
                            break;
                        case "saturday":
                            System.out.println("holiday ");
                            break;
                        default:
                            System.out.println("error input");
                    }

                    break;
                case 3:
                    System.out.println("Good bye ");
                    break;
                default:
                    System.out.println("Invalid enter");
            }
        }while (choice != 3);
    }
}
