
interface car {
    void drive(int age, String name);
}

public class lambda {

    public static void main(String[] args) {
        car obj = (age, name) -> {

            System.out
                    .println(
                            " Driving......." + " " + "age of driver that drive a car;" + age + "name of driver" + "  :"
                                    + name);
        };

        obj.drive(19, "rahul");
    }

}
