import java.util.Scanner;
import java.util.Arrays;

public class SecondLargest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array :");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("The array is :"+ Arrays.toString(arr));

        // second largest -
        // 2 var - largest,secondLargest
        // one loop - wrt the current value we are comparing
        // rule 1 - if current value a[i] is greater than largest ---> a[i] is the new largest: a[i] = largest
        // rule 2 - if current value --> less than largest and greater than secondLargest ---> secondLargest = a[i]
        int largest = arr[0];   // initialise
        int secondLargest = arr[0];

        for(int i=0; i<n; i++){
            if(arr[i]>largest){
                largest = arr[i];    // keeping our largest current value in 'largest' variable
            }
            else if(arr[i]<largest && arr[i]>secondLargest){
                secondLargest = arr[i];
            }
            else{
                System.out.println("No change");
            }
        }
        System.out.println("The largest element is :" + largest);
        System.out.println("The second largest element is :" + secondLargest);
    }
}
