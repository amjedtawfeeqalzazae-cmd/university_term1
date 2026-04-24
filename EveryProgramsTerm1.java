import java.util.Random;
import java.util.Scanner;
public class EveryProgramsTerm1 {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int ch;
            do {
                System.out.println("choose the task from the following list:");
                System.out.println("1-Welcome program ");
                System.out.println("2-Operators in java ");
                System.out.println("3-Functions of Math class ");
                System.out.println("4-Functions of String class");
                System.out.println("5-Find the maximum number");
                System.out.println("6-Find even and odd numbers");
                System.out.println("7-Email_Checker ");
                System.out.println("8-Username_Checker");
                System.out.println("9-Login_Authentication ");
                System.out.println("10-Ascending sort for numbers");
                System.out.println("11-Simple calculator ");
                System.out.println("12-Weekly scheduling ");
                System.out.println("13-Summation of consecutive numbers");
                System.out.println("14-Summation of different numbers");
                System.out.println("15-Find squares of numbers");
                System.out.println("16-Find the positions of specific character");
                System.out.println("17-Factorial program using while ");
                System.out.println("18-The difference between while and do-while ");
                System.out.println("19-Number guessing game ");System.out.println("20-Triangle of stars drawing");
                System.out.println("21-Exit the program");
                ch = input.nextInt();

                switch (ch) {
                    case 1:
                        System.out.print("Hello,");
                        System.out.println("welcome to ");
                        System.out.println("java programming course ");
                    break;
                    case 2: {
                        System.out.println("enter the number");
                        float num = input.nextFloat();
                        //input.nextLine();
                        System.out.println("1-The value of num1 is :" + num++);
                        System.out.println("2-The value of num1 is :" + num);
                        System.out.println("3-The value of num1 is :" + ++num);
                        num += 1;
                        System.out.println("4-The value of num1 is :" + num);
                        num += 2;
                        System.out.println("5-The value of num1 is :" + num);
                        num = num + 2;
                        System.out.println("6-The value of num1 is :" + num);
                        System.out.println("***********************************************************************");
                        System.out.println("1-The value of num1 is :" + num--);
                        System.out.println("2-The value of num1 is :" + num);
                        System.out.println("*********************** Logical operators ******************************");
                        boolean a = true, b = false;

                        boolean c1 = (a && a);
                        boolean c2 = (a && b);
                        boolean c3 = (b && b);
                        boolean c4 = (a || a);
                        boolean c5 = (a || b);
                        boolean c6 = (b || b);
                        boolean c7 = !a;
                        boolean c8 = !b;
                        System.out.println("and:\n1:" + c1 + "\t2:" + c2 + "\t3:" + c3);
                        System.out.println("or:\n4:" + c4 + "\t5:" + c5 + "\t6:" + c6);
                        System.out.println("not:\n7:" + c7 + "\t8:" + c8);
                    }
                    break;



                    case 3: {
                        double a, b, c;
                        double circum, area, radius;
                        // Scanner input3 = new Scanner(System.in);

                        System.out.println("************ Solving The Equation# c2=a2+b2 ***********");
                        System.out.println("Enter the value of side a:");
                        a = input.nextDouble();
                        System.out.println("Enter the value of side b:");
                        b = input.nextDouble();
                        // input.nextLine();
//                                      a = 4
//                                       b = 5

                        double x = Math.pow(a, 2); // x = 16
                        double y = Math.pow(b, 2); // y = 25
                        double sum = x + y;        // sum = 36
                        double squere = Math.sqrt(sum); // squere = 6

                        c = Math.sqrt( Math.pow(a, 2) + Math.pow(b, 2) );
                        System.out.println("The value of side c :" + c);
                        System.out.printf("The value of side c:%.2f\n ", c);

                        System.out.println("*********************************************************");
                        System.out.println("Enter The radius  of the circle: ");
                        radius = input.nextDouble();
                        //input.nextLine();

                        circum = 2 * Math.PI * radius;
                        area = Math.PI * Math.pow(radius, 2);

                        System.out.printf("The circum is:%.2f\n", circum);
                        System.out.printf("The area is:%.2f\n", area);
                        System.out.println("**********************************************************");
                    }
                    break;

                    case 4: {
                        String greeting = "Hello,world";
                        System.out.println("The length of string is :" + greeting.length());
                        System.out.printf("The length of string is :%d%n", greeting.length());
                        String greeting2 = "welcome to java programming";
                        System.out.println("The concatenated string is :" + greeting.concat(greeting2));

                        String name1 = "java course ";
                        String name2 = new String("JAVA COURSE");

                        if (name1.equalsIgnoreCase(name2))
                            System.out.println("Equal");
                        else
                            System.out.println("Not Equal");

                        System.out.println("The position is :" + name2.indexOf('S'));
                        System.out.println("The SUBSTRING is :" + name1.substring(2));
                        System.out.println("The uppercase is :" + name1.toUpperCase());
                        System.out.println("The lowercase is :" + name2.toLowerCase());
                        System.out.println(name1.replace('s', 'o'));
                        System.out.println(name1.trim());
                        System.out.println(name1.contains("ou"));
                    }
                    break;

                    case 5: {
//input.nextLine();
                        System.out.println("1-Maximum of 2 numbers");
                        System.out.println("2-Minimum of 3 numbers");
                        int ch2 = input.nextInt();

                        switch (ch2) {
                            case 1: {
                                System.out.println("enter the number:");
                                float num1 = input.nextFloat();
                                System.out.println("enter the number:");
                                float num2 = input.nextFloat();

                                if (num1 == num2)
                                    System.out.println("The numbers are equals");
                                else if (num1 > num2)
                                    System.out.println("The Max number is " + num1);
                                else
                                    System.out.println("The Max number is:" + num2);
                            }
                            break;

                            case 2: {
                                System.out.println("enter the first number:");
                                float num1 = input.nextFloat();
                                System.out.println("enter the second number:");
                                float num2 = input.nextFloat();
                                System.out.println("enter the third number:");
                                float num3 = input.nextFloat();

                                float max = Math.max(num1, num2);
                                if (num3 > max)
                                    max = num3;

                                System.out.println("The Max number is:" + max);
                            }
                            break;
                        }
                    }
                    break;

                    case 6: {
                        // input.nextLine();
                        System.out.println("please enter the number:");
                        float num = input.nextFloat();

                        if (num >= 0) {
                            if (num % 2 == 0)
                                System.out.println("The number is Even ");
                            else
                                System.out.println("The number is Odd ");
                        } else
                            System.out.println("The number is negative !! ");
                    }
                    break;

                    case 7: {
                        // input.nextLine();
                        System.out.println("Enter your Email:");
                        String email = input.nextLine();

                        if (email.contains("@")) {
                            String username = email.substring(0, email.indexOf("@"));
                            String domain = email.substring(email.indexOf("@") + 1);

                            System.out.println("The username is : " + username);
                            System.out.println("The domain is : " + domain);
                        } else
                            System.out.println("The Email is not valid !");
                    }
                    break;

                    case 8: {
                        // input.nextLine();
                        System.out.println("Enter your name:");
                        String name = input.nextLine();

                        if ((name.length() >= 5 && name.length() <= 10)
                                && (!name.contains(" ") && !name.contains("_"))) {

                            System.out.println("Welcome\t" + name);
                        }
                        else {
                            if (name.length() < 5 || name.length() > 10)
                                System.out.println("name must be between 5 and 10 ");

                            if (name.contains(" ") || name.contains("_"))
                                System.out.println("name must not contain spaces or underscores");
                        }
                    }
                    break;

                    case 9: {
                        // input.nextLine();
                        String myusername = "Amjed AL-Zazae";
                        String mypassword = "am111za1";

                        System.out.println("Enter your name :");
                        String name = input.nextLine();

                        System.out.println("Enter your password :");
                        String password = input.nextLine();

                        if (name.equals(myusername) && password.equals(mypassword)) {
                            System.out.println(" Login Successful");
                        } else
                            System.out.println(" try again , your name or your password is wrong!");
                    }
                    break;

                    case 10: {
                        //input.nextLine();
                        System.out.println("for 2 numbers:");
                        System.out.println("for 3 numbers:");
                        String ch3 = input.nextLine();

                        switch (ch3) {
                            case "2": {
                                System.out.println("enter the first number:");
                                int num1 = input.nextInt();

                                System.out.println("enter the second number:");
                                int num2 = input.nextInt();

                                if (num1 < num2)
                                    System.out.println(num1 + "," + num2);
                                else
                                    System.out.println(num2 + "," + num1);
                            }
                            break;

                            case "3": {
                                System.out.println("enter the first number:");
                                int num1 = input.nextInt();

                                System.out.println("enter the second number:");
                                int num2 = input.nextInt();

                                System.out.println("enter the third number:");
                                int num3 = input.nextInt();

                                int temp;
                                if (num1 > num2) {
                                    temp = num1;
                                    num1 = num2;
                                    num2 = temp;
                                }
                                if (num1 > num3) {
                                    temp = num1;
                                    num1 = num3;
                                    num3 = temp;
                                }
                                if (num2 > num3) {
                                    temp = num2;
                                    num2 = num3;
                                    num3 = temp;
                                }

                                System.out.println(num1 + "," + num2 + "," + num3);
                            }
                            break;
                        }
                    }
                    break;
                    case 11:
                        // input.nextLine();
                        System.out.println("enter the first number:");
                        int num1 = input.nextInt();
                        System.out.println("choose one operation ,+\t,-\t,*\t,/ :");
                        char ch4 = input.next().charAt(0);
                        System.out.println("enter the second number:");
                        int num2 = input.nextInt();
                        switch (ch4) {
                            case '+':
                                System.out.println(num1 + "+" + num2 + "=" + (num1 + num2));
                                break;
                            case '-':
                                System.out.println(num1 + "-" + num2 + "=" + (num1 - num2));
                                break;
                            case '*':
                                System.out.println(num1 + "*" + num2 + "=" + (num1 * num2));
                                break;
                            case '/':
                                System.out.println(num1 + "/" + num2 + "=" + (num1 / num2));
                                break;
                            default:
                                System.out.println("vaild input");
                        }
                    break;
                    case 12:
                        // input.nextLine();
                        System.out.println("enter today :");
                        String today = input.nextLine();
                        switch (today) {
                            case "saturday":
                                System.out.println("organize time ");
                                break;
                            case "sunday":
                                System.out.println("study three subject");
                                break;
                            case "monday":
                                System.out.println("Work and study ");
                                break;
                            case "tuesday":
                                System.out.println(" clean my clothes");
                                break;
                            case "wednesday":
                                System.out.println(" test physics");
                                break;
                            case "thursday":
                                System.out.println("visit my friends");
                                break;
                            case "friday":
                                System.out.println("weekend,relax");
                                break;
                            default:
                                System.out.println("error failed");
                        }
                    break;
                    case 13:
                        int sumeven = 0, sumodd = 0;
                        System.out.println("Enter the first number:");
                        int st = input.nextInt();
                        System.out.println("Enter the last number:");
                        int end = input.nextInt();
                        for (int i = st; i <= end; i++) {
                            System.out.print(i + "\t");
                            if (i % 2 == 0)
                                sumeven += i;
                            else
                                sumodd += i;
                        }
                        System.out.println("\nThe sum is:" + (sumeven + sumodd));
                        System.out.println("The sum of even numbers:" + sumeven);
                        System.out.println("The sum of odd numbers:" + sumodd);
                    break;
                    case 14:
                        int sum = 0;
                        System.out.println("How many numbers do you want to sum?");
                        int numbers = input.nextInt();
                        for (int i = 1; i <= numbers; i++) {
                            System.out.println("Enter the num " + i);
                            int num = input.nextInt();
                            sum += num;
                        }
                        System.out.println("The total is:" + sum);
                    break;
                    case 15:
                        System.out.println("Numbers Squares");
                        for (int i = 0; i <= 10; i++)
                            System.out.println(i + " \t\t\t " + Math.pow(i, 2));
                    break;
                    case 16: {
                        input.nextLine();
                        System.out.println("Entetr your name:");
                        String name = input.nextLine().toLowerCase();
                        System.out.println("Enter the char:");
                        char CH = input.next().charAt(0);
                        int countchar = 0;
                        System.out.println(name.indexOf(CH));
                        System.out.println(name.lastIndexOf(CH));
                        System.out.println("The positions of char :" + CH);
                        for (int i = 0; i < name.length(); i++) {
                            if (name.charAt(i) == CH) {
                                System.out.print(i + "\t");
                                countchar++;
                            }
                        }
                        System.out.println("\nThe count of char " + CH + ": " + countchar);
                    }
                    break;
                    case 17: {
                        int fact = 1;
                        int num;
                        System.out.println("Enter the number:");
                        //Scanner input2 = new Scanner(System.in);
                        num = input.nextInt();
                        if (num == 0 || num == 1)
                            System.out.println("The factorial is " + num + "=" + fact);
                        else if (num > 0) {
                            int i = num;
                            while (i >= 1) {
                                fact = fact * i;
                                i--;
                            }
                            System.out.println("The factorial is " + num + "=" + fact);
                        }
                    }
                    break;
                    case 18: {
                        String name = " ";
                        while (name.isBlank()) {
                            // Scanner input3 = new Scanner(System.in);
                            System.out.println("Enter your name:");
                            name = input.nextLine();
                        }
                        System.out.println("Wellcome " + name);
                        System.out.println("***************************** do_while*******************");
                        do {
                            Scanner input4 = new Scanner(System.in);
                            System.out.println("Enter your name:");
                            name = input4.nextLine();
                        } while (name.isBlank());
                        System.out.println("Hello " + name);
                    }
                    break;
                    case 19: {
                        int random_number, max, min;
                        int guess;
                        int attempts = 0;
                        // Scanner input5 = new Scanner(System.in);
                        System.out.println("enter the min :");
                        min = input.nextInt();
                        System.out.println("enter the max :");
                        max = input.nextInt();
                        Random random = new Random();
                        random_number = random.nextInt(min, max);
                        System.out.println("Number Guessing game ");
                        System.out.println("Guess the number between:" + min + "," + max);
                        do {
                            attempts++;
                            System.out.println("enter your guess:");
                            guess = input.nextInt();
                            if (guess < random_number)
                                System.out.println("your guess lower than random");
                            else if (guess > random_number)
                                System.out.println("your guess higher than random");
                            else {
                                System.out.println("you win the game after" + attempts + " attempts");
                                System.out.println("your guess " + guess);
                                System.out.println("the random number is " + random_number);
                            }
                        } while (guess != random_number);
                        System.out.println("you have quit the game !!");
                    }
                    break;
                    case 20: {
                        System.out.println("enter of rows :");
                        int rows = input.nextInt();
                        for (int i = 1; i <= rows; i++) {
                            System.out.println();
                            for (int j = 1; j <= i; j++) {
                                System.out.print("*");
                            }
                        }
                    }
                    break;
                    default:
                        System.out.println("error failed");
                }
                System.out.println("*************************************************************************************");
                System.out.println("*************************************************************************************");
            } while (ch != 21);
            System.out.println("Your exit the program !!,Good bay ");
        }
}

