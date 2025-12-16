import java.io.*;

public class Launchprintwriter {
    public static void main(String[] args) throws IOException {
        File dir = new File("PW");
        File fi = new File(dir, "pw.txt");

        FileWriter fw = new FileWriter(fi);
        PrintWriter pw = new PrintWriter(fw);
        pw.print(100);
        pw.print("\n");
        pw.print("java");
        pw.print("\n");
        pw.print("Nishant");
        pw.print("\n");

        pw.close();

    }
}
