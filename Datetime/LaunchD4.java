import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class LaunchD4 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(22, 33, 43, 44);

        Stream<Integer> st = list.stream();

        st.forEach(i -> System.out.println(i));

    }
}
