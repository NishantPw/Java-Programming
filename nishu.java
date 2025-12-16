/*class nishu {
    public static void main(String[] args) {
        int num[] = { 14, 19, 3, 65, 43, 4, 0 };
        for (int i = 0; i < 6; i++) {
            System.out.println(num[i]);
        }
        System.out.println(num[6]);

    }

}*/
class nishu {
    public int add(int num[]) {
        int result = 0;
        for (int n : num) {
            result = result + n;
        }
        return result;
    }
}

public class demo {
    public static void main(String[] args) {
        nishu obj = new nishu();
        int result = obj.add(new int[] { 5, 4, 7, 8, 9, 10, 54, 16 });
        System.out.println(result);
    }
}
