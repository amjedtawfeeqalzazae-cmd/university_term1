import java.util.Scanner;
public class DataEmployee {
    public static void main(String[] args) {
        String name=null;
        int age=0;
        double salary=0;
        String department=null;
        while (true){
            Scanner input=new Scanner(System.in);
            System.out.println("=====================choose one of the following options===========================");
            System.out.println("1-input data of employee");
            System.out.println("2-display data of employee");
            System.out.println("3-check Eligibility of employee");
            System.out.println("4-Exit the program !!");
            int choice=input.nextInt();
            input.nextLine();
            switch(choice){
                case 1:
                    System.out.println("Enter employee name:");
                    name=input.nextLine();
                    System.out.println("Enter employee age:");
                    age=input.nextInt();
                    System.out.println("Enter employee salary:");
                    salary=input.nextDouble();
                    System.out.println("Enter employee department:");
                    department=input.next().toUpperCase();
                    break;
                case 2:
                    if (name==null||age==0||salary==0){
                        System.out.println("Don't enter some data!!");
                    }else {
                        System.out.print("Name: " + name);
                        System.out.println("Age: " + age);
                        System.out.print("Salary: " + salary);
                        System.out.println("Department: " + department);
                    }
                    break;
                case 3:
                    if (name==null||age==0||salary==0){
                        System.out.println("enter data first...");
                    }else {
                        if (department.equals("IT") && salary > 4000)
                            System.out.println("The employee is eligible for the reward ");
                        else
                            System.out.println("The employee is not eligible for any reward !!");
                    }
                    break;
                case 4:
                    System.out.println("good bye.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
            if(choice==4)
                break;
        }
    }
}

