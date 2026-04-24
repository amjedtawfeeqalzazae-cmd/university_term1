import java.util.Scanner;

public class MethodLesson1 {
    static int count=1;
    static int f(int n){
        if(n==1 || n==0 ) return 1;
        else return n*f(n-1);

    }
    static void print(int n){
        System.out.println("factorial = "+f(n));
    }
    static void fun(int n){
      if (n<1) return;
      else System.out.println("# "+n);
      fun(n-1);
    }
    static void meth2(){
        if (count==5) {
            System.out.print("factorial = ");
            return;
        }
        count++;
        meth2();
    }
    static void meth3(){
        meth4();
    }
    static void meth4(){
        meth3();
    }



   // 0 1 2 3 4 5 6  7  8  9  10.....
   // 0 1 1 2 3 5 8 13  21 34 55.....

    static int fibonacci(int n){
     if(n==1 || n==0) return n;
     else return fibonacci(n-1)+fibonacci(n-2);
    }
    static void fib(int n){
        
    }



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int []n =  new int[2];
        for(int i=0;i<n.length;i++) {
            System.out.println("enter a number ");
            n[i] = sc.nextInt();
            f(n[i]);
            print(n[i]);
        }
        fun(10);
        System.out.println(fibonacci(9));
    }
}
