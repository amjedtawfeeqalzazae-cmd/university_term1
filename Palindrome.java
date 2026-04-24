import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter size of array");
        int size = in.nextInt();
        int []arr = new int[size];
        System.out.println("enter elements of array");
        for (int i = 0; i < size; i++) {
            arr[i] = in.nextInt();}
        int a=size;//a=5
        for(int i = 0; i < size; i++){
            if(arr[i] == arr[size-i-1]) //
                a--;}
        if (a==0) System.out.println("array is palindrome");
        else System.out.println("array is not palindrome");
    }
}//1 2 3 2 1