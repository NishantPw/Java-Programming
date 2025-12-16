class Aeroplane {
    public void takeof() {
        System.out.println("Aeroplane is taking off");
    }

    public void fly() {
        System.out.println("Aeroplane is flying");

    }

}

class corgoplane extends Aeroplane {
    public void fly() {
        System.out.println("Aeroplane files at a lower height");
    }

    public void carryhgood() {
        System.out.println("Cargoplane carry good");

    }

}

class passengerplane extends Aeroplane {
    public void fly() {
        System.out.println("Aeroplane files at medium height");

    }

    public void carrypassenger() {
        System.out.println("passengerplane carry passenger");

    }

}

public class inheritance2 {

    public static void main(String[] args) {
        corgoplane cp = new corgoplane();
        cp.takeof();
        cp.fly();
        passengerplane pp = new passengerplane();
        pp.takeof();
        pp.fly();
        cp.fly();
        cp.carryhgood();
        pp.carrypassenger();
    }

}
