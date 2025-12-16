
abstract class Aeroplane {
    abstract public void takeof();

    abstract public void fly();

}

class corgoplane extends Aeroplane {
    public void fly() {
        System.out.println("Aeroplane files at a lower height");
    }

    public void takeof() {
        System.out.println("Cargoplane carry good");

    }

}

class passengerplane extends Aeroplane {
    public void fly() {
        System.out.println("Aeroplane files at medium height");

    }

    public void takeof() {
        System.out.println("passengerplane carry passenger");

    }

}

public class LaunchAbs {

    public static void main(String[] args) {
        Aeroplane ref = new corgoplane();
        ref.takeof();
        ref.fly();
        Aeroplane rerf = new passengerplane();
        rerf.takeof();
        rerf.fly();

    }

}
