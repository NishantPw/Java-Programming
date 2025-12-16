import java.util.HashMap;
import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of element in an array");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter element in an array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter a target element");
        int x = sc.nextInt();
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(arr[i], i);

        }
        int result[] = new int[2];
        // Current elemnt is equal to target
        for (int i = 0; i < n; i++) {
            if (arr[i] == x && map.containsKey(0)) {
                result[0] = i;
                result[1] = map.get(0);
                break;
            } else if (map.containsKey(x - arr[i])) {
                result[0] = i;
                result[1] = map.get(x - arr[i]);
                break;
            } else {
                result[0] = -1;
                result[1] = -1;
                break;
            }
        }
        System.out.println("The index of two sum elment are  " + result[0] + " " + result[1]);
    }
}
