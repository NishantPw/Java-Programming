
import java.io.*;

public class Launch3 {
    public static void main(String[] args) throws IOException {

        File file = new File("pn");
        File fi = new File(file, "Notes");

        FileWriter fw = new FileWriter(fi);
        fw.write("complete DSA in 1 month");
        fw.write("\n");
        fw.write("complete deve;lopment in 2 month with making project");
        fw.write("\n");
        fw.write("upload code file on github");
        fw.write("\n");
        fw.write("making strong resume with ats store above 75%");
        fw.write("\n");
        System.out.println(fw);

        System.out.println("Open file to see the result");
        fw.close();
    }

}
