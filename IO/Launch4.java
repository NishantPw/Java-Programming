
import java.io.*;

public class Launch4 {
    public static void main(String[] args) throws IOException {

        int count = 0;
        File f = new File("D:\\Java Programming");
        String str[] = f.list();
        if (str != null) {
            for (String name : str) {
                count++;
                System.out.println("No of file are " + count + " =" + name);
            }
        } else {
            System.out.println("Directory IO does not exists in diretory");
        }
    }

}
