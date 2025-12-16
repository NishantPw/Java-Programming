import java.util.Scanner;

public class Linear {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of element in array");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enetr the element in array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

        }
        System.out.println("Enter the target elemnt in arra");
        int x = sc.nextInt();

        int idx = -1;
        for (int i = 0; i < n; i++)

        {
            if (arr[i] == x) {
                idx = i;
                break;
            }
        }
        if (idx == -1) {
            System.out.println("Search element is not present in array");
        } else {
            System.out.println("Element preseent in array at position " + idx);
        }
    }
}
