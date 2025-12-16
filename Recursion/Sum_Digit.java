public class Sum_Digit {
    public static int Sum_Digit(int nums) {

        if (nums == 0) {
            return 0;
        } else {

            return nums % 10 + Sum_Digit(nums / 10);

        }

    }

    public static void main(String[] args) {
        int nums = 12345;
        int result = Sum_Digit(nums);
        System.out.println("Sum of Digit is " + result);
    }
}