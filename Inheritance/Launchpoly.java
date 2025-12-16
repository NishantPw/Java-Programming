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

public class Launchpoly {

    public static void main(String[] args) {
        corgoplane cp = new corgoplane();
        passengerplane pp = new passengerplane();

        cp.fly();
        cp.carryhgood();
        pp.carrypassenger();
        Aeroplane ref = new Aeroplane();
        ref = cp;
        ref.takeof();
        ref.fly();
        ref = pp;
        ref.takeof();
        ref.fly();
    }

}
