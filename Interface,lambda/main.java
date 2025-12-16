
interface Labtop {
    void BuildApp();

}

interface Desktop {
    void BuildAppfast();

}

class Developer implements Labtop, Desktop {
    public void BuildApp() {
        System.out.println("Developer carry a laptop");
    }

    public void BuildAppfast() {
        System.out.println(
                "Developer carry a Desktop and It is fast than laptop but its required a large space and can not carrying desktopo to other place it is carry only on desk");
    }
}

public class main {

    public static void main(String[] args) {
        Developer use = new Developer();
        use.BuildApp();
        use.BuildAppfast();

    }

}
