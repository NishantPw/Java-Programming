
interface a {
    void show();

}

public class Annoy {
    public static void main(String[] args) {
        a obj = new a() {
            public void show() {
                System.out.println(
                        "In that code we cant create obj but use annoymous class to crete method in interface");
            }
        };
        obj.show();
    }
}
