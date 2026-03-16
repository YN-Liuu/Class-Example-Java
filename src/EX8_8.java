import java.io.*;

public class EX8_8 {
    public static void main(String[] args) {
        try {
            File infile= new File("/Users/Zhuanz/Desktop/firsttest/javaa/src/b.txt");
            File oufile = new File("/Users/Zhuanz/Desktop/firsttest/javaa/src/copy.txt");
            FileInputStream fis = new FileInputStream(infile);
            FileOutputStream fos = new FileOutputStream(oufile);
            int length = fis.available();
            for (int i = 0; i < length; i++) {
                fos.write(fis.read());
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
