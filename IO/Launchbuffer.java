import java.io.*;

public class Launchbuffer {
    public static void main(String[] args) throws Exception {
        File dir = new File("PW");
        File file = new File(dir, "pw.txt");
        FileWriter fw = new FileWriter(file);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write("Hello");
        bw.newLine();
        bw.write(76);
        bw.newLine();
        char ch[] = { 'j', 'a', 'v', 'a' };

        bw.write(ch);
        bw.close();

    }
}
