import java.io.IOException;

public class EX8_4 {
    public static void main(String[] args) {
        char c ;
        System.out.println("输入一个字符");
        try {
            c = (char) System.in.read();
            System.out.println("您输入的字符是："+c);
        }catch (IOException e){
            System.out.println("异常");
        }
    }
}
