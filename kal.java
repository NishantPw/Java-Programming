class calc {
    public int add(int num[]) {
        int result = 0;
        for (int n : num) {
            result = result + n;
        }
        return result;
    }
}

public class kal {
    public static void main(String[] args) {
        calc obj = new calc();
        int result = obj.add(new int[] { 5, 4, 7, 8, 9, 10, 54, 16 });
        System.out.println(result);
    }
}