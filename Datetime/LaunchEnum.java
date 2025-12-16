enum Week {
    MON, TUE, WED, THRU, FRI, SAT, SUN;
}

public class LaunchEnum {
    enum Result {
        PASS, FAIL, NORESULT;
    }

    public static void main(String[] args) {
        Week w = Week.MON;
        System.out.println(w + "  " + w.ordinal());
        Week index[] = Week.values();
        for (Week wr : index) {
            System.out.println(wr + " " + wr.ordinal());
        }
        Result re = Result.PASS;
        System.out.println(re);

    }
}
