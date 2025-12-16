class animal {

    int age;

    void disp() {
        System.out.println("This is base class");
        age = 21;
        System.out.println(age);
    }
}

class Tiger extends animal {
    void demo() {

    }

}

class monkey extends animal {

}

class donkey extends monkey {

}

public class inheri1 {
    public static void main(String[] args) {

        Tiger t = new Tiger();

        t.disp();
        monkey m = new monkey();
        m.disp();
        donkey d = new donkey();
        d.disp();
    }

}