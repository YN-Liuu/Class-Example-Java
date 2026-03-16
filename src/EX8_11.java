import java.io.*;

public class EX8_11 {
    public static void main(String[] args) {
        try {
            File ifi = new File("/Users/Zhuanz/Desktop/firsttest/javaa/src/b.txt");
            File ofi = new File("/Users/Zhuanz/Desktop/firsttest/javaa/src/c.txt");
            FileReader fr = new FileReader(ifi);
            BufferedReader br = new BufferedReader(fr);
            FileWriter fw = new FileWriter(ofi);
            PrintWriter pw = new PrintWriter(fw);
            while (br.ready()){
                pw.println(br.readLine());
            }
            pw.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
