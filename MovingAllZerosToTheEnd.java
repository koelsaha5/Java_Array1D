import java.util.Scanner;
import java.util.Arrays;

public class MovingAllZerosToTheEnd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of array :");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("The array is : "+ Arrays.toString(arr));


        // Moving all zeros to the end -
        // outer loop ---a. array traversal
        for(int i= 0; i<n; i++){      // accessing till the last ele so, i<n
            for(int j=0;j<n-1; j++){
                if((arr[j] == 0) && (arr[j+1]!=0)){
                // first ele = 0 and second ele is non-zero ---> SWAP
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;   // sorted
                }

            }

        }
        System.out.println("The sorted array is :" + Arrays.toString(arr));

    }
}
