import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class EX8_7 {
    public static void main(String[] args) {
        byte b[] = new byte[512];
        System.out.println("输入一行字符，按回车键结束：");
        try {
            System.in.read(b);
            File f = new File("/Users/Zhuanz/Desktop/firsttest/javaa/src","b.txt");
            FileOutputStream out  = new FileOutputStream(f);
            out.write(b);
        }catch (IOException e){
            System.out.println("异常");
        }
    }
}
