public class prac {
    public static void main(String[] args) {
        String st = "PWSkills";
        String str = st.concat("course Java and dsa");
        System.out.println(st);
        System.out.println(str);
        String s2 = new String("PWSkills");
        System.out.println(st == s2);
        System.out.println(st.equals(s2));
        System.out.println(st.toUpperCase());
        System.out.println(st.toLowerCase());
        System.out.println(st.substring(2));
        System.out.println(st.trim());
        System.out.println(st.charAt(5));
        System.out.println(st.indexOf(st));
        System.out.println(st.indexOf("W"));
        int pos = st.indexOf("Skills");
        System.out.println(pos);
    }
}
