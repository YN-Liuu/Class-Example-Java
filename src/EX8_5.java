import java.io.IOException;

public class EX8_5 {
    public static void main(String[] args) {
        int b;
        System.out.println("请输入字符:");
        try {
            while((b = System.in.read())!= -1){
                System.out.print(""+(char)b);
            }
        }catch (IOException e){
            System.out.println("输出错误");
        }
    }
}
