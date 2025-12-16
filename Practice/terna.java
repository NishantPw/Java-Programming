public class terna {
    public static void main(String[] args) {
        int nishu = 20;
        int chetan = 25;
        int age = (nishu < chetan) ? nishu : chetan;
        System.out.println(age);
        String resu = (nishu < chetan) ? "chetan is elder" : "nishu is younger";
        System.out.println(resu);

    }
}
