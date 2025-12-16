import java.io.*;

public class Launchrd {
    public static void main(String[] args) throws Exception {
        File dir = new File("PW");
        File file = new File(dir, "pw.txt");
        FileReader fr = new FileReader(file);
        int i = fr.read();
        while (i != -1) {
            System.out.println(i + "---------->");
            System.out.println((char) i);
            i = fr.read();
        }

    }
}
