class Gen<T> {
    T obj;

    public Gen(T obj) {
        this.obj = obj;
    }

    void disp() {
        System.out.println("The type of data is:" + obj.getClass().getName());
    }

    public T getobj() {
        return obj;
    }
}

public class Gen2 {
    public static void main(String[] args) {
        Gen<Integer> g = new Gen<Integer>(10);

        g.disp();
        System.out.println(g.getobj());

        System.out.println(
                " ***********************************************************************************************************************************************");
        Gen<String> g2 = new Gen<String>("Om");
        g2.disp();
        System.out.println(g2.getobj());

        System.out.println(
                " ***********************************************************************************************************************************************");
        Gen<Double> g3 = new Gen<Double>(8.9);
        g3.disp();
        System.out.println(g3.getobj());
        System.out.println(
                " ***********************************************************************************************************************************************");

    }
}
