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

class fighterplane extends Aeroplane {
    public void fly() {
        System.out.println("fighter plane fly at medium size");
    }

    public void takeof() {
        System.out.println("fighter plane is taking off");
    }
}

class Airport {
    public void poly(Aeroplane ref) {
        ref.takeof();
        ref.fly();

        System.out.println("-----------------------------------------------------------");
    }
}

public class Launchpoly1 {

    public static void main(String[] args) {
        corgoplane cp = new corgoplane();
        passengerplane pp = new passengerplane();
        fighterplane fp = new fighterplane();

        Airport a = new Airport();
        a.poly(cp);
        a.poly(pp);
        a.poly(fp);

    }

}
