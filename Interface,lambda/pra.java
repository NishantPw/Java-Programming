interface computer {
    void compilecode();

}

class laptop implements computer {
    public void compilecode() {
        System.out.println("you got error");
    }
}

class Desktop implements computer {
    public void compilecode() {
        System.out.println("you got error but it is faster");
    }
}

class Developer {
    void buildApp(computer obj) {
        System.out.println("It is building app");
        obj.compilecode();
    }
}

public class pra {
    public static void main(String args[]) {
        computer obj = new laptop();
        Developer dev = new Developer();
        dev.buildApp(obj);
    }
}