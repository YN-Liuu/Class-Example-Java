import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class ChatFace extends JFrame implements ActionListener {
    private  String username;
    public void setUsername(String username){
        this.username = username;
    }
    JTextField tmess = new JTextField();
    JTextArea tcontent = new JTextArea();
    public void intChat(){
        loadMessage();
        tmess.requestFocusInWindow();
    }
    public void loadMessage(){
        if (username==null||username.trim().isEmpty()) return;
        tcontent.setText("");
        File f = new File("/Users/Zhuanz/Desktop/firsttest/javaa/src/"+username+".txt");
        if (!f.exists()) return;
        try {
            BufferedReader br = new BufferedReader(new FileReader(f));
            String line ;
            while ((line=br.readLine())!=null){
                tcontent.append(line+"\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public ChatFace(){
        this.setSize(300,400);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        JPanel panbig = new JPanel();
        JPanel pansmall = new JPanel();

        JButton bsend = new JButton("发送");
        bsend.addActionListener(this);
        JComboBox clist = new JComboBox<>();
        clist.addItem("视频聊天");
        clist.addItem("音频聊天");
        clist.addItem("转账");
        JScrollPane ssend = new JScrollPane(tcontent);
        pansmall.setLayout(new GridLayout(1,2));
        pansmall.add(clist);
        pansmall.add(bsend);
        panbig.setLayout(new GridLayout(2,1));
        panbig.add(tmess);
        panbig.add(pansmall);
        this.setLayout(new BorderLayout());
        this.add("Center",ssend);
        this.add("South",panbig);
        getRootPane().setDefaultButton(bsend);

    }
//    public static void main(String[] args) {
//        ChatFace C= new ChatFace();
//        C.setVisible(true);
//    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String str = username+"："+tmess.getText();
        tcontent.append(str+"\n");
        tmess.setText("");
        try {
            File f = new File("/Users/Zhuanz/Desktop/firsttest/javaa/src/"+username+".txt");
            FileWriter fw = new FileWriter(f,true);
            PrintWriter pw = new PrintWriter(fw);
            pw.println(str);
            pw.close();
            fw.close();
        }catch (IOException arg0){
            arg0.printStackTrace();
        }
    }
}
