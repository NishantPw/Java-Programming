
import java.time.*;

public class LaunchD2 {
    public static void main(String[] args) {

        LocalDate date = LocalDate.now();
        System.out.println(date);
        int day = date.getDayOfMonth();
        int month = date.getMonthValue();
        int year = date.getDayOfYear();
        System.out.println(day + "/" + month + "/" + year);

        LocalTime time = LocalTime.now();
        System.out.println(time);
    }
}
