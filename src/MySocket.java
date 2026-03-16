import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class MySocket {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(8000);
            System.out.println("监听前：");
            Socket s = ss.accept();
//            System.out.println("监听后：");
//            System.out.println(s.getInputStream().read());
            InputStream is = s.getInputStream();
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader br = new BufferedReader(isr);
//            System.out.println(br.readLine());
            String name = br.readLine();
            System.out.println(name);

            OutputStream os = s.getOutputStream();
            OutputStreamWriter ow = new OutputStreamWriter(os);
            PrintWriter pw = new PrintWriter(ow,true);
            pw.println("欢迎"+name);
        }catch (IOException E){
            E.printStackTrace();
        }
    }
}
