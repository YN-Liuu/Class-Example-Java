import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class EX8_6 {
    public static void main(String[] args) {
        byte b[] = new byte[1024];
        try {
            File f = new File("/Users/Zhuanz/Desktop/firsttest/javaa/src","EX8_6.java");
            FileInputStream in = new FileInputStream(f);
            int n = 0;
            while ((n = in.read(b))!=-1){
                System.out.println(new String(b));
            }
            in.read();
        }catch (IOException e){
            System.out.println("错误");
        }
    }
}
