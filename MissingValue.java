import java.util.Scanner;
import java.util.Arrays;

public class MissingValue {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array :");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("The array is :"+ Arrays.toString(arr));
        // array has been created

        // missing value detect -
        // step-1 Expected sum : sum of all elements within that element range
        // sum of n natural numbers -
        int N = n+1;
        int expected = (N*(N+1))/2;   // n is the array length and N is the total number of elements that should have been present.
        System.out.println(expected);
        // not using for loop, using mathematical formula instead to reduce the time complexity


        // step-2 Actual sum : sum of the existing elements in the array only
        // eg: [4,1,5,2] ---> sum1 = 0, then 0+4 =4 ---> sum1+arr[i]
        int actual = 0;
        for(int i=0;i<n;i++){
            actual = actual+arr[i];
            System.out.println(actual);
        }
        System.out.println(actual); // actual was declared outside the loop, so now, it can be accessed outside the block as well


        // Now, finding the missing value = EXPECTED - ACTUAL (print this)
        if(expected == actual){
            System.out.println("No missing value");
        }
        else {
            int missing_val = expected - actual;
            System.out.println(missing_val);
        }
    }
}
