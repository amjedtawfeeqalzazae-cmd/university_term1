import java.util.Scanner;

public class MethodLesson2 {

       static int n;
    //Method to calculate factorial number
     public static int factor(){
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter number to calculate factorial");
         int n=sc.nextInt();
         int fact=1;
         for(int i=1;i<=n;i++)
             fact=fact*i;
         return fact;
     }


    //Method to calculate factorial number
     public static void factor(int n){
         int fact=1;
         if (n != 0)
             for(int i=1;i<=n;i++)
                 fact=fact*i;
         System.out.println("factorial of "+n+" is "+fact);
     }



    //Method to calculate factorial number
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++)
            fact *= i;
        return fact;
    }





    //Method to calculate factorial number
    public static void factorial(){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter a number to calculate factorial:");
        int n=input.nextInt();
        int fact =1;
        if(n != 0)
            for(int i=1;i<=n;i++)
                fact=fact*i;
        System.out.println("Factorial of "+n+" is "+fact);
    }


    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);

        System.out.println("Factorial of "+n+" is "+factor());

        System.out.println("Enter a number to calculate factorial:");
        int num=in.nextInt();
        factor(num);

        System.out.println("Enter a number to calculate factorial:");
        int n=in.nextInt();
        int fact = factorial(n);
        System.out.println("Factorial of "+n+" is "+fact);

        factorial();


    }
}
