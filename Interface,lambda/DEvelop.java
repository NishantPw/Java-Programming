interface computer {
    void compilecode();

}

class laptop implements computer {
    public void compilecode() {
        System.out.println("you got 5 errors");
    }

}

class desktop implements computer {
    public void compilecode() {
        System.out.println("you got 5 errors,it is faster");
    }

}

class developer {

    public void buildapp(computer obj) {
        System.out.println("Building app");

        obj.compilecode();
    }

}

public class DEvelop {
    public static void main(String[] args) {
        developer dev = new developer();
        computer obj = new desktop();
        computer lap = new laptop();

        dev.buildapp(obj);

    }

}
