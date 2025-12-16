import java.util.Arrays;
import java.util.List;

public class LaunchD3 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 3, 4);
        System.out.println(list);

        list.forEach(i -> System.out.print(i + ","));

    }
}
