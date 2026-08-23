import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class LinearSearch {

    static List<Integer> search(int arr[], int x, int i, int n) {
        List<Integer> indices = new ArrayList<>();
        
        // Base Case
        if (i == n) {
            return indices;
        }
        
        // Check current element
        if (x == arr[i]) {
            indices.add(i);
        }
        
        // Recursive call (passing i + 1 directly) and combining results
        indices.addAll(search(arr, x, i + 1, n));
        return indices;
    }

    public static void main(String[] args) {
        int arr[] = new int[30];
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the value of n : ");
        int n = sc.nextInt();
        
        System.out.println("Enter the array elements : ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        System.out.println("Enter the value to search :");
        int x = sc.nextInt();
        List<Integer> results = search(arr, x, 0, n);
        if (results.isEmpty()) {
            System.out.println("Element is not present in the array.");
        } else { 
               System.out.print("Element is present at indices: ");
		results.forEach(ind -> System.out.print(ind + " "));
		System.out.println();
        }
        sc.close();
    }
}
