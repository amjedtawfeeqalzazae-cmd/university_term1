import java.util.Scanner;

public class Meth {
    public static Scanner input = new Scanner(System.in);
    static int array[];
    static int array_search(int array[]){
        System.out.println("Enter elements that you want to search : ");
        int n=input.nextInt();
        int index=-1;
        for(int i=0;i<array.length;i++)
            if(array[i]==n){
                index=i;
                break;
            }
        return index;
    }
    static int[] input_array(int array[] ){
        System.out.println("Enter Elements of Array : ");
        for(int i=0;i<array.length;i++)
            array[i]=input.nextInt();
        return array;
    }
    static void printArray(int[] array){
        for(int i=0;i<array.length;i++)
            System.out.print(array[i]+"  ");
    }

     static void main(String[] args) {
        System.out.println("Enter size of Array : ");
        int size=input.nextInt();
        int[] arr=new int[size];

        arr=input_array(arr);
        printArray(arr);

        int search=array_search(arr);
        if(search==-1){
            System.out.println("Invalid Input");
        }
        else{
            System.out.println(" number is found : "+search);
        }
    }


    static int[][] array2D(){
        System.out.println("Enter size of Array : ");
        int size=input.nextInt();
        int[][] arr=new int[size][size];
        for(int i=0;i<size;i++)
            arr[i]=input_array(arr[i]);
        return arr;
    }



















}
