import java.io.*;
public class ZuoyeKaoBeHangHao {
    public static void main(String[] args) {
        try {
            File ifi = new File("/Users/Zhuanz/Desktop/a.txt");
            File ofi = new File("/Users/Zhuanz/Desktop/b.txt");
            FileReader fr = new FileReader(ifi);
            BufferedReader br = new BufferedReader(fr);
            FileWriter fw = new FileWriter(ofi);
            PrintWriter pw = new PrintWriter(fw);
            int lineNum = 1;while (br.ready()) {
                pw.println(lineNum + " " + br.readLine());
                lineNum++;
            }
            pw.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}