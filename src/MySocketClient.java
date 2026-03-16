import java.io.*;
import java.net.Socket;

public class MySocketClient {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("127.0.0.1",8000);
            OutputStream os = s.getOutputStream();
            OutputStreamWriter ow = new OutputStreamWriter(os);
            PrintWriter pw = new PrintWriter(ow,true);
            pw.println("张晓峰");

            InputStream is = s.getInputStream();
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader br = new BufferedReader(isr);
            String message = br.readLine();
            System.out.println(message);
        }catch (IOException arg0){
            arg0.printStackTrace();
        }
    }
}
