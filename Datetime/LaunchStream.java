import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class LaunchStream {
    public static void main(String[] args) {
        List<Integer> li = Arrays.asList(2, 4, 1, 3, 5, 8, 6, 7, 9, 22, 12);

        Stream<Integer> Streamdata = li.stream();
        Stream<Integer> fi = Streamdata.filter(n -> n % 2 == 0)
                .sorted()
                .map(n -> n * 2);

        fi.forEach(i -> System.out.println(i));
    }
}
