import java.io.File;

public class EX8_1 {
    public static void main(String[] args) {
        File file = new File("/Users/Zhuanz/Desktop/firsttest/javaa/src","EX8_1.java");
        System.out.println("文件名："+file.getName());
        System.out.println("文件路径："+file.getPath());
        System.out.println("是否存在:"+file.exists());
    }
}
