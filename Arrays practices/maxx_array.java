import java.util.Arrays;

public class maxx_array {

    public static void main(String[] args) {
        int arr[] = { 33310, 337, -5, 8, 9, 0, -4 };

        int max = Arrays.stream(arr)
                .max()
                .getAsInt();
        System.out.println("The max element is :" + max);

    }
}