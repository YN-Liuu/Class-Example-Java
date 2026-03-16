import java.io.*;

public class Ex8_10 {
    public static void main(String[] args) {
        try {
            File fil = new File("/Users/Zhuanz/Desktop/firsttest/javaa/src/b.txt");
            FileReader fr = new FileReader(fil);
            BufferedReader br = new BufferedReader(fr);
            while (br.ready()){
                System.out.println(br.readLine());
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}