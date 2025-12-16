class demo {
    public int add(int num[]) {
        int result = 0;
        for (int n : num) {
            result = result + n;
        }
        return result;
    }
}

public class anonymous {
    public static void main(String[] args) {
        demo obj = new demo();
        int result = obj.add(new int[] { 5, 4, 7, 8, 9, 10, 54, 1, 6, 69, 87 });
        System.out.println(result);
    }
}