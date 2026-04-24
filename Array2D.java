import java.util.Scanner;
public class Array2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of rows ");
        int rows1 = input.nextInt();
        System.out.println("Enter the number of columns ");
        int columns1 = input.nextInt();
        System.out.println("Enter the number of rows ");
        int rows2 = input.nextInt();
        System.out.println("Enter the number of columns ");
        int columns2 = input.nextInt();
        int[][] array1 = new int[rows1][columns1];//array1
        int[][] array2 = new int[rows2][columns2];//array2
        int[][] array3 = new int[rows1][columns2];//array3 to store elements of multiple array1 * array2
        System.out.println("Enter the elements of the array1: ");
        for(int i = 0; i< rows1; i++)
            for(int j = 0; j< columns1; j++)
                array1[i][j]=input.nextInt();
        System.out.println("Enter the elements of the array2: ");
        for(int i = 0; i< rows2; i++)
            for(int j = 0; j< columns2; j++)
                array2[i][j] = input.nextInt();
        if (columns1==rows2) {
                for (int i = 0; i < rows1; i++)
                        for (int h = 0; h < columns2; h++) {
                            int sum = 0;
                            for (int j = 0; j < rows2; j++) {
                                sum += array1[i][j] * array2[j][h];
                            }
                            array3[i][h] = sum;
                        }
                for (int i = 0; i < rows1; i++) {
                    for (int j = 0; j < columns2; j++)
                        System.out.print(array3[i][j] + " ");

                    System.out.println();
                }
        }
        else
            System.out.println("we cannot make arrays of different length");
    }
}
                //  r3[0][0]                                                        r3[0][1]
     // r1[0][0]*r2[0][0]+r1[0][1]*r2[1][0]+r1[0][2]*r2[2][0]       r1[0][0]*r2[0][1]+r1[0][1]*r2[1][1]+r1[0][2]*r2[2][1]
     // r1[1][0]*r2[0][0]+r1[1][1]*r2[1][0]+r1[1][2]*r2[2][0]       r1[1][0]*r2[0][1]+r1[1][1]*r2[1][1]+r1[1][2]*r2[2][1]
         //        r3[1][0]                                                         r3[1][1]
//           int[][] array3=new int[rows1][columns2];
//            for(int i = 0; i< rows1; i++){
//                for(int j = 0; j< columns2; j++){
//                    array3[i][j]=array1[i][j]*array2[i][j];
//                }
//            }
//            for(int i = 0; i< rows1; i++){
//                for(int j = 0; j< columns2; j++){
//                    System.out.print(array3[i][j]+" ");
//                }
//            }
//        }
//        else
//            System.out.println("we can't multiply the two arrays!");



