import java.util.Scanner;
import java.util.Arrays;

public class SumNAvg {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("The array is : "+ Arrays.toString(arr));

        // Total sum and Average -
        int total_sum = 0; // initialize
        for(int i=0;i<n;i++){
            total_sum = total_sum + arr[i];    // 0 + 100  when a[1] = 100
        }
        System.out.println("The total sum is :"+ total_sum);

        double average = (double)total_sum/n;
        // double average = total_sum/n;          // 18.0
        //double average = (double) total_sum/n; // 18.75   --- TYPE CASTING
        // double because the average can contain decimal values, whereas int can only store whole numbers


        // Using println() — concatenation:
        System.out.println("The average is: " + average);
        // Using printf() — formatting:
        System.out.printf("The average is: %.2f", average);  // upto 2 decimal places

    }
}
