import java.util.Scanner;
import java.util.Arrays;

public class LargestElement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array :");
        int n = sc.nextInt();

        int[] arr = new int[n];   // n = length of the array
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();  // integer value will be stored in the index
        }

        System.out.println("The array is :"+ Arrays.toString(arr));

        // Finding the largest value - without sorting
        int largest = arr[0];
        for(int i=0;i<n;i++){
            if(largest < arr[i]){
                largest = arr[i];
            }
        }
        System.out.println("The largest element is :"+ largest);
    }
}
