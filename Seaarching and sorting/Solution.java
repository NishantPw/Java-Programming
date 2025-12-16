class Solution {
    public void studentGrade(int marks) {
        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 70) {
            System.out.println("Grade B");
        } else if (marks >= 50) {
            System.out.println("Grade c");
        } else if (marks >= 30) {
            System.out.println("Grade D");
        } else {
            System.out.println("fail");
        }
    }

    public static void main(String args[]) {
        Solution sol = new Solution();
        sol.studentGrade(90);
    }
}
