public class launchem {
    public static void main(String[] args) {
        enum week {
            mon, tue, wed;
        }
        week w = week.mon;
        System.out.println(w);
        int index = week.wed.ordinal();
        System.out.println(index);
        week[] wr = week.values();
        for (week w1 : wr) {
            System.out.println(w1 + " : " + w1.ordinal());
        }
    }

}
