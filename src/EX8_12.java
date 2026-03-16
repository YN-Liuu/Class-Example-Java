//import java.io.*;
//
//public class EX8_12 {
//    public static void main(String[] args) {
//        File outfile = new File("/Users/Zhuanz/Desktop/firsttest/javaa/src/cuipan.txt");
//        BufferedReader br = null;
//        PrintWriter pw = null;
//        try {
//            br = new BufferedReader(new InputStreamReader(System.in));
//            System.out.println("请输入文字，空行结束：");
//            FileWriter fw = new FileWriter(outfile);
//            pw = new PrintWriter(fw,true);
//            String line;
//            while (line = br.readLine()!=null){
////                if (line.trim().isEmpty()) break;
//                pw.println(line);
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        } finally {
//            try {
//                if (pw!=null){
//                    pw.close();
//                }if (br!=null){
//                    br.close();
//                }
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//
//    }
//}
import java.io.*;

public class EX8_12 {
    public static void main(String[] args) {
        File outfile = new File("/Users/Zhuanz/Desktop/firsttest/javaa/src/cuipan.txt");
        BufferedReader br = null;
        PrintWriter pw = null;
        try {
            br = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("请输入文字，command+D结束：");
            // 创建打印写入器写入文件
            FileWriter fw = new FileWriter(outfile);
            // 第二个参数true表示启用自动刷新
            pw = new PrintWriter(fw, true);

            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    break;
                }
                pw.println(line);
            }
            System.out.println("内容已成功写入文件");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (pw != null) {
                    pw.close();
                }
                if (br != null) {
                    br.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
