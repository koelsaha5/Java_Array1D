import java.util.Scanner;  // Scanner class - to read the array size first
import java.util.Arrays;   // Arrays class - provides methods to perform operations on arrays

public class Create1D {
    public static void main(String[] args){
        // 1. array size - read
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array :");

        int a = sc.nextInt();
        System.out.println(a);

        // 2. Declare and Allocate memory for the 1D array -
        // int[] arr_name = new int(array_size);
        int[] arr = new int[a];   // a is the array length

        // 3. read elements from the user - Use a loop
        for(int i=0;i<a;i++){
            arr[i] = sc.nextInt();    // take a number from the user and store it at the current index of the array
            // sc.nextInt() = takes an integer entered by the user
            // arr[i] = array position whose index is currently stored in i
        }

        // 4. print
        System.out.println("Array:"+ Arrays.toString(arr));   // Arrays.toString(array_name)
        sc.close();
    }
}

// o/p : Array:[7, 3, 8, 2, 9]
