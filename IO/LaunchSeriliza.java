
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Cricket implements Serializable {
    private String name;
    private int age;
    private int runs;

    public Cricket(String name, int age, int runs) {
        this.name = name;
        this.age = age;
        this.runs = runs;

    }
}

public class LaunchSeriliza {
    public static void main(String[] args) throws IOException {
        Cricket cr = new Cricket("Chetan", 22, 50);
        FileOutputStream fr = new FileOutputStream("pw.txt");
        BufferedOutputStream bos = new BufferedOutputStream(fr);
        ObjectOutputStream oob = new ObjectOutputStream(bos);
        oob.writeObject(cr);
        oob.flush();
        oob.close();
    }

}
