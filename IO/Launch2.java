
import java.io.*;

public class Launch2 {
    // Source code is decompiled from a .class file using FernFlower decompiler

    public static void main(String[] args) throws Exception {
        File file = new File("nishu.txt");
        System.out.println(file.exists());
        file.createNewFile();
        System.out.println(file.exists());

        File dir = new File("pn");
        System.out.println(dir.exists());
        dir.mkdir();
        System.out.println(dir.exists());

    }
}