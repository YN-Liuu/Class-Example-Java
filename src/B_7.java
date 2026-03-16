import javax.imageio.ImageIO;
import javax.imageio.plugins.tiff.TIFFDirectory;
import javax.security.auth.login.FailedLoginException;
import javax.smartcardio.ATR;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.IDN;
import java.net.URL;
import java.net.UnknownServiceException;
import java.nio.Buffer;
import java.rmi.Naming;
import java.security.interfaces.RSAKey;
import java.sql.*;
import java.text.DecimalFormat;
import java.time.Year;
import java.util.Scanner;

//import javax.imageio.ImageIO;
//import javax.swing.*;
//import java.awt.*;
//import java.awt.image.BufferedImage;
//import java.io.IOException;
//
//public class tupian{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("图片插入");
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setSize(600,400);
//        w.setLocationRelativeTo(null);
//        tupiancharupanel tp = new tupiancharupanel();
//        w.add(tp);
//        w.setVisible(true);
//    }
//}
//class tupiancharupanel extends JPanel{
//    public void paint(Graphics g){
//        try {
//            BufferedImage buff = ImageIO.read(getClass().getResource("1024.png"));
//            g.drawImage(buff,0,0,600,400,this);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}
//public class tupian {
//    public static void main(String[] args) {
//        JFrame w = new JFrame("图片插入：");
//        w.setSize(600,400);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        imagePanel im = new imagePanel();
//        w.add(im);
//        w.setVisible(true);
//    }
//}
//class imagePanel extends JPanel{
//    public  void paint(Graphics g){
//        try {
//            BufferedImage image = ImageIO.read(getClass().getResource("1024.jpg"));
//            g.drawImage(image,0,0,600,400,this);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}
//public class bigdipper{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("dajssao:");
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        w.setSize(600,400);
//        dashaozi da = new dashaozi();
//        da.setBackground(Color.black);
//        w.add(da);
//        w.setVisible(true);
//    }
//}
//class dashaozi extends JPanel{
//    private String[] name = {"瑶光", "开阳", "玉衡", "天权", "天玑", "天璇", "天枢"};
//    private int[] ix = {75, 135, 165, 195, 195, 255, 285};
//    private int[] iy= {115, 145, 175, 205, 265, 295, 235};
//    private Color[] color = {Color.BLUE, Color.WHITE, Color.WHITE,
//            Color.WHITE, Color.WHITE, Color.WHITE, Color.RED};
//    public void paint(Graphics g){
//        super.paint(g);
//        for (int i = 0; i < name.length; i++) {
//            g.setColor(color[i]);
//            g.fillOval(ix[i],iy[i],10,10);
//            g.setColor(Color.white);
//            g.drawString(name[i],ix[i]-15,iy[i]-10);
//        }g.setColor(Color.white);
//        for (int i = 0; i < name.length-1; i++) {
//            int cx = ix[i]+5;
//            int cy = iy[i]+5;
//            int nx = ix[i+1]+5;
//            int ny = iy[i+1]+5;
//            g.drawLine(cx,cy,nx,ny);
//        }
//    }
//}
//public class bigdipper {
//    public static void main(String[] args) {
//        JFrame w = new JFrame("bigdipper");
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setSize(600,400);
//        w.setLocationRelativeTo(null);
//        dashaozipanel da = new dashaozipanel();
//        da.setBackground(Color.black);
//        w.add(da);
//        w.setVisible(true);
//    }
//}
//class dashaozipanel extends JPanel{
//    private String[] name = {"瑶光", "开阳", "玉衡", "天权", "天玑", "天璇", "天枢"};
//    private int[] ix = {75, 135, 165, 195, 195, 255, 285};
//    private int[] iy = {115, 145, 175, 205, 265, 295, 235};
//    private Color[] color = {Color.BLUE, Color.WHITE, Color.WHITE,
//            Color.WHITE, Color.WHITE, Color.WHITE, Color.RED};
//    public void paint(Graphics g){
//        super.paint(g);
//        for (int i = 0; i < name.length; i++) {
//            g.setColor(color[i]);
//            g.fillOval(ix[i],iy[i],10,10);
//            g.setColor(Color.white);
//            g.drawString(name[i],ix[i]-15,iy[i]-10);
//        }g.setColor(Color.white);
//        for (int i = 0; i < name.length-1; i++) {
//            int cx = ix[i]+5;
//            int cy = iy[i]+5;
//            int nx = ix[i+1]+5;
//            int ny = iy[i+1]+5;
//            g.drawLine(cx,cy,nx,ny);
//        }
//    }
//}

//public class BIM{
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter the weight:");
//        int weight = scanner.nextInt();
//        String level,result;
//        if (weight<18){
//            level = "";
//            result = "";
//        } else if (weight<24) {
//            level = "";
//            result = "";
//        }else if(weight<28){
//            level = "";
//            result = "";
//        }else if(weight<32){
//            level = "";
//            result = "";
//        }else{
//            level = "";
//            result = "";
//        }
//        System.out.println("zhuangtai"+level);
//        System.out.println("jianyi"+result);
//    }
//}
//public class ball{
//    public static void main(String[] args) {
//       JFrame w = new JFrame();
//       w.setSize(500,600);
//       w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//       w.setLocationRelativeTo(null);
//       ballpanel bp = new ballpanel();
//       Thread t = new Thread(bp);
//       t.start();
//       w.add(bp);
//       w.setVisible(true);
//    }
//}
//class ballpanel extends JPanel implements Runnable{
//    int x = 0,y =0;
//    public void paint(Graphics g){
//        super.paint(g);
//        g.setColor(Color.yellow);
//        g.fillOval(x,y,20,20);
//    }
//    public void run() {
//        while(true){
//            y++;
//            if (y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}
//public class ball {
//    public static void main(String[] args) {
//        JFrame w = new JFrame();
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        w.setSize(500, 600);
//        ballPanel ballPanel = new ballPanel();
//        Thread t = new Thread(ballPanel);
//        t.start();
//        w.add(ballPanel);
//        w.setVisible(true);
//    }
//}
//class ballPanel extends JPanel implements Runnable{
//    int x = 0;
//    int y = 0;
//public void paint(Graphics g){
//    super.paint(g);
//    g.setColor(Color.yellow);
//    g.fillOval(x,y,20,20);
//}
//    @Override
//    public void run() {
//    while (true){
//        y++;
//        if(y>540){
//            y = 0;
//        }
//        try {
//            Thread.sleep(10);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//        repaint();
//    }
//    }
//}
//public class ball{
//    public static void main(String[] args) {
//        JFrame w = new JFrame();
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        w.setSize(500,600);
//        ballPanel ballPanel = new ballPanel();
//        Thread t = new Thread(ballPanel);
//        t.start();
//        w.add(ballPanel);
//        w.setVisible(true);
//    }
//}
//class ballPanel extends JPanel implements Runnable{
//int x = 0;
//int y = 0;
//public void paint(Graphics g){
//    super.paint(g);
//    g.setColor(Color.yellow);
//    g.fillOval(x,y,10,10);
//}
//    @Override
//    public void run() {
//    while (true){
//        y++;
//        if (y>540){
//            y = 0;
//        }
//        try {
//            Thread.sleep(10);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//        repaint();
//    }
//    }
//}
//public class ball{
//    public static void main(String[] args) {
//        JFrame w = new JFrame();
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        w.setSize(500,600);
//        ballpanel bp = new ballpanel();
//        Thread thread = new Thread(bp);
//        thread.start();
//        w.add(bp);
//        w.setVisible(true);
//    }
//}
//class ballpanel extends JPanel implements Runnable{
//int x = 0,y = 0;
//public void paint(Graphics g){
//    super.paint(g);
//    g.setColor(Color.yellow);
//    g.fillOval(x,y,20,20);
//}
//    @Override
//    public void run() {
//        while (true){
//            y++;
//            if (y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}
//public class ball{
//    public static void main(String[] args) {
//        JFrame w = new JFrame();
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        w.setSize(500,600);
//        ballPanel ballPanel = new ballPanel();
//        Thread thread  = new Thread(ballPanel);
//        w.add(ballPanel);
//        thread.start();
//        w.setVisible(true);
//    }
//}
//class ballPanel extends JPanel implements Runnable{
//int x = 0,y = 0;
//public void paint(Graphics g){
//    g.setColor(Color.yellow);
//    g.fillOval(x,y,20,20);
//}
//    @Override
//    public void run() {
//        while (true){
//            y++;
//            if (y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}
//public class ball{
//    public static void main(String[] args) {
//        JFrame w = new JFrame();
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        w.setSize(500,600);
//        ballPanel bp = new ballPanel();
//        Thread thread = new Thread(bp);
//        w.add(bp);
//        thread.start();
//        w.setVisible(true);
//    }
//}
//class ballPanel extends JPanel implements  Runnable{
//int x = 0;
//int y = 0;
//public void paint(Graphics g){
//    super.paint(g);
//    g.setColor(Color.yellow);
//    g.fillOval(x,y,20,20);
//}
//    @Override
//    public void run() {
//        while (true){
//            y++;
//            if (y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}
//public class Addeext extends JFrame implements ActionListener {
//    JButton b1, b2, b3, b4, b5, b6, b7, b8, b9, b10, b11, b12;
//    JTextField textField = new JTextField();
//
//    public Addeext() {
//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setSize(300, 200);
//        b1 = new JButton("一月");
//        b2 = new JButton("二月");
//        b3 = new JButton("三月");
//        b4 = new JButton("四月");
//        b5 = new JButton("五月");
//        b6 = new JButton("六月");
//        b7 = new JButton("七月");
//        b8 = new JButton("八月");
//        b9 = new JButton("九月");
//        b10 = new JButton("十月");
//        b11 = new JButton("十一月");
//        b12 = new JButton("十二月");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//        JPanel panButton = new JPanel(new GridLayout(4, 3, 5, 5));
//        panButton.add(b1);
//        panButton.add(b2);
//        panButton.add(b3);
//        panButton.add(b4);
//        panButton.add(b5);
//        panButton.add(b6);
//        panButton.add(b7);
//        panButton.add(b8);
//        panButton.add(b9);
//        panButton.add(b10);
//        panButton.add(b11);
//        panButton.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(panButton, BorderLayout.CENTER);
//        this.add(textField, BorderLayout.SOUTH);
//
//    }
//
//    public static void main(String[] args) {
//        Addeext addeext = new Addeext();
//        addeext.setVisible(true);
//    }
//    @Override
//    public void actionPerformed (ActionEvent e){
//        String result = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(result+""+content);
//    }
//}
//public class Addtext extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//    public Addtext(){
//        this.setSize(300,200);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        b1 = new JButton("一月");
//        b2 = new JButton("二月");
//        b3 = new JButton("三月");
//        b4 = new JButton("四月");
//        b5 = new JButton("五月");
//        b6 = new JButton("六月");
//        b7 = new JButton("七月");
//        b8 = new JButton("八月");
//        b9 = new JButton("九月");
//        b10 = new JButton("十月");
//        b11 = new JButton("十一月");
//        b12 = new JButton("十二月");
//
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//
//        JPanel panbutton = new JPanel(new GridLayout(4,3,5,5));
//        panbutton.add(b1);
//        panbutton.add(b2);
//        panbutton.add(b3);
//        panbutton.add(b4);
//        panbutton.add(b5);
//        panbutton.add(b6);
//        panbutton.add(b7);
//        panbutton.add(b8);
//        panbutton.add(b9);
//        panbutton.add(b10);
//        panbutton.add(b11);
//        panbutton.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(panbutton,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//    }
//    public static void main(String[] args) {
//        Addtext addtext = new Addtext();
//        addtext.setVisible(true);
//    }
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+""+result);
//    }
//
//}
//public class Addtext extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//
//    public Addtext(){
//        this.setSize(300,200);
//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        b1 = new JButton("一月");
//        b2 = new JButton("一月");
//        b3 = new JButton("一月");
//        b4 = new JButton("一月");
//        b5 = new JButton("一月");
//        b6 = new JButton("一月");
//        b7 = new JButton("一月");
//        b8 = new JButton("一月");
//        b9 = new JButton("一月");
//        b10 = new JButton("一月");
//        b11 = new JButton("一月");
//        b12 = new JButton("一月");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//        JPanel panButton = new JPanel(new GridLayout(4,3,5,5));
//        panButton.add(b1);
//        panButton.add(b2);
//        panButton.add(b3);
//        panButton.add(b4);
//        panButton.add(b5);
//        panButton.add(b6);
//        panButton.add(b7);
//        panButton.add(b8);
//        panButton.add(b9);
//        panButton.add(b10);
//        panButton.add(b11);
//        panButton.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(panButton,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//    }
//    public static void main(String[] args) {
//        Addtext addtext  = new Addtext();
//        addtext.setVisible(true);
//    }
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result  = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content +" "+result);
//    }
//}
//public class bigdipper{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("北斗七星");
//        w.setLocationRelativeTo(null);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setSize(600,400);
//        bibdipperPanel bp = new bibdipperPanel();
//        bp.setBackground(Color.black);
//        w.add(bp);
//        w.setVisible(true);
//    }
//}
//class bibdipperPanel extends JPanel{
//    private String[] name = {"瑶光", "开阳", "玉衡", "天权", "天玑", "天璇", "天枢"};
//    private int[] ix = {75, 135, 165, 195, 195, 255, 285};
//    private int[] iy= {115, 145, 175, 205, 265, 295, 235};
//    private Color[] color = {Color.BLUE, Color.WHITE, Color.WHITE, Color.WHITE, Color.WHITE, Color.WHITE, Color.RED};
//    public void paint(Graphics g){
//        super.paint(g);
//        for (int i = 0; i < name.length; i++) {
//            g.setColor(color[i]);
//            g.fillOval(ix[i],iy[i],10,10);
//            g.setColor(Color.white);
//            g.drawString(name[i],ix[i]-15,iy[i]-10);
//        }g.setColor(Color.white);
//        for (int i = 0; i < name.length-1; i++) {
//            int cx =ix[i];
//            int cy  =iy[i];
//            int nx = ix[i+1]+5;
//            int ny = iy[i+1]+5;
//            g.drawLine(cx,cy,nx,ny);
//        }
//    }
//}
//public class bigdipper{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("bigdipper");
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        w.setSize(600,400);
//        bigdipperPanel bp = new bigdipperPanel();
//        bp.setBackground(Color.black);
//        w.add(bp);
//        w.setVisible(true);
//    }
//}
//class bigdipperPanel extends JPanel{
//        private String[] name = {"瑶光", "开阳", "玉衡", "天权", "天玑", "天璇", "天枢"};
//    private int[] ix = {75, 135, 165, 195, 195, 255, 285};
//    private int[] iy = {115, 145, 175, 205, 265, 295, 235};
//    private Color[] color = {Color.BLUE, Color.WHITE, Color.WHITE,
//            Color.WHITE, Color.WHITE, Color.WHITE, Color.RED};
//    public void paint(Graphics g){
//        super.paint(g);
//        for (int i = 0; i < name.length; i++) {
//            g.setColor(color[i]);
//            g.fillOval(ix[i],iy[i],10,10);
//            g.setColor(Color.WHITE);
//            g.drawString(name[i],ix[i]-15,iy[i]-10);
//        }g.setColor(Color.white);
//        for (int i = 0; i < name.length-1; i++) {
//            int cx = ix[i]+5;
//            int cy = iy[i]+5;
//            int nx = ix[i+1]+5;
//            int ny = iy[i+1]+5;
//            g.drawLine(cx,cy,nx,ny);
//        }
//    }
//}
//public class ball{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("ball");
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        w.setSize(600,400);
//        ballPanel ballPanel =  new ballPanel();
//        Thread thread = new Thread(ballPanel);
//        w.add(ballPanel);
//        thread.start();
//        w.setVisible(true);
//    }
//}
//class ballPanel extends JPanel implements Runnable{
//int x =0;
//int y = 0;
//public void paint(Graphics g){
//    g.setColor(Color.yellow);
//    g.fillOval(x,y,10,10);
//}
//
//    @Override
//    public void run() {
//        while (true){
//            y++;
//            if (y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//            repaint();
//        }
//    }
//}
//public class ball {
//    public static void main(String[] args) {
//        JFrame w = new JFrame("ball game");
//        w.setLocationRelativeTo(null);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setSize(600,400);
//        ballpanel bp = new ballpanel();
//        Thread thread = new Thread(bp);
//        w.add(bp);
//        thread.start();
//        w.setVisible(true);
//
//
//    }
//}
//class ballpanel extends JPanel implements Runnable{
//int x =0;
//int y = 0;
//public void paint(Graphics g){
//    g.setColor(Color.yellow);
//    g.fillOval(x,y,10,10);
//}
//
//    @Override
//    public void run() {
//        while (true) {
//            y++;
//            if (y > 540) {
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//}
//}
//public class BMI{
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("input your weight:");
//        int weight = scanner.nextInt();
//        String result,level;
//        if (weight<18){
//            level = "";
//            result = "";
//        }else if(weight<24){
//            level = "";
//            result = "";
//        }else if(weight <28){
//            level = "";
//            result = "";
//        }else if (weight<32){
//            level = "";
//            result = "";
//        }else{
//            level = "";
//            result = "";
//        }
//        System.out.println("zhuangtai:"+level);
//        System.out.println("jianyi:"+result);
//    }
//}
//public class imageinputt{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("tupiancjharu:");
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        w.setSize(600,400);
//        imageinttpanel imageinttpanel = new imageinttpanel();
//        w.add(imageinttpanel);
//        w.setVisible(true);
//    }
//}
//class imageinttpanel extends JPanel{
//    public void paint(Graphics g){
//        try {
//            BufferedImage image = ImageIO.read(getClass().getResource("1024.jpg"));
//            g.drawImage(image,0,0,600,400,this);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
////}
//public class imageinputt{
//    public static void main(String[] args) {
//        JFrame w = new JFrame();
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        w.setSize(600,400);
//        imagePanel im = new imagePanel();
//        w.add(im);
//        w.setVisible(true);
//    }
//}
//class imagePanel extends JPanel{
//    public void paint(Graphics g){
//        try {
//            BufferedImage image = ImageIO.read(getClass().getResource("1024.jpg"));
//            g.drawImage(image,0,0,600,400,this);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}
//public class ball{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("ball game");
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        w.setSize(600,400);
//        ballpanel bp= new ballpanel();
//        Thread thread = new Thread(bp);
//        thread.start();
//        w.add(bp);
//        w.setVisible(true);
//    }
//}
//class ballpanel extends JPanel implements Runnable{
//int x = 0;
//int y = 0;
//public void paint (Graphics g){
//    g.setColor(Color.yellow);
//    g.fillOval(x,y,10,10);
//}
//    @Override
//    public void run() {
//        while (true){
//            y++;
//            if (y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}
//public class addTText extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//    public addTText(){
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        this.setSize(300,200);
//        b1 = new JButton("一月");
//        b2 = new JButton("二月");
//        b3 = new JButton("一月");
//        b4 = new JButton("二月");
//        b5 = new JButton("一月");
//        b6 = new JButton("二月");
//        b7 = new JButton("一月");
//        b8 = new JButton("二月");
//        b9 = new JButton("一月");
//        b10 = new JButton("二月");
//        b11= new JButton("一月");
//        b12 = new JButton("二月");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//        JPanel panbutton  = new JPanel(new GridLayout(4,3,5,5));
//        panbutton.add(b1);
//        panbutton.add(b2);
//        panbutton.add(b3);
//        panbutton.add(b4);
//        panbutton.add(b5);
//        panbutton.add(b6);
//        panbutton.add(b7);
//        panbutton.add(b8);
//        panbutton.add(b9);
//        panbutton.add(b10);
//        panbutton.add(b11);
//        panbutton.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(panbutton,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//    }
//    public static void main(String[] args) {
//        addTText addTText = new addTText();
//        addTText.setVisible(true);
//    }
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result  = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+" "+result);
//    }
//}
//public class addttext extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//    public addttext(){
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setSize(300,200);
//        this.setLocationRelativeTo(null);
//        b1 =new JButton("yiyue");
//        b2 =new JButton("yiyue");
//        b3 =new JButton("yiyue");
//        b4 =new JButton("yiyue");
//        b5 =new JButton("yiyue");
//        b6 =new JButton("yiyue");
//        b7 =new JButton("yiyue");
//        b8 =new JButton("yiyue");
//        b9 =new JButton("yiyue");
//        b10 =new JButton("yiyue");
//        b11 =new JButton("yiyue");
//        b12 =new JButton("yiyue");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//        JPanel panbutton = new JPanel(new GridLayout(4,3,5,5));
//        panbutton.add(b1);
//        panbutton.add(b2);
//        panbutton.add(b3);
//        panbutton.add(b4);
//        panbutton.add(b5);
//        panbutton.add(b6);
//        panbutton.add(b7);
//        panbutton.add(b8);
//        panbutton.add(b9);
//        panbutton.add(b10);
//        panbutton.add(b11);
//        panbutton.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(panbutton,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//    }
//    public static void main(String[] args) {
//        addttext add = new addttext();
//        add.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+" "+result);
//    }
//};
//public class AAdtext extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//    public AAdtext(){
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        this.setSize(300,200);
//        b1 = new JButton("yiyue");
//        b2 = new JButton("yiyue");
//        b3 = new JButton("yiyue");
//        b4 = new JButton("yiyue");
//        b5 = new JButton("yiyue");
//        b6 = new JButton("yiyue");
//        b7 = new JButton("yiyue");
//        b8 = new JButton("yiyue");
//        b9 = new JButton("yiyue");
//        b10 = new JButton("yiyue");
//        b11 = new JButton("yiyue");
//        b12 = new JButton("yiyue");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//        JPanel panbutton  = new JPanel(new GridLayout(4,3,5,5,));
//        panbutton.add(b1);
//        panbutton.add(b2);
//        panbutton.add(b3);
//        panbutton.add(b4);
//        panbutton.add(b5);
//        panbutton.add(b6);
//        panbutton.add(b7);
//        panbutton.add(b8);
//        panbutton.add(b9);
//        panbutton.add(b10);
//        panbutton.add(b11);
//        panbutton.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(panbutton,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH)
//    }
//    public static void main(String[] args) {
//        AAdtext aa = new AAdtext();
//        aa.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result  =e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+" "+re);
//    }
//}
//public class addteet extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//
//    public addteet(){
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setSize(300,200);
//        this.setLocationRelativeTo(null);
//        b1 = new JButton("一月");
//        b2 = new JButton("二月");
//        b3 = new JButton("sanyue");
//        b4 = new JButton("一月");
//        b5 = new JButton("二月");
//        b6 = new JButton("sanyue");
//        b7 = new JButton("一月");
//        b8 = new JButton("二月");
//        b9 = new JButton("sanyue");
//        b10 = new JButton("一月");
//        b11 = new JButton("二月");
//        b12 = new JButton("sanyue");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//        JPanel panbutton = new JPanel(new GridLayout(4,3,5,5));
//        panbutton.add(b1);
//        panbutton.add(b2);
//        panbutton.add(b3);
//        panbutton.add(b4);
//        panbutton.add(b5);
//        panbutton.add(b6);
//        panbutton.add(b7);
//        panbutton.add(b8);
//        panbutton.add(b9);
//        panbutton.add(b10);
//        panbutton.add(b11);
//        panbutton.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(panbutton,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//
//    }
//    public static void main(String[] args) {
//        addteet at = new addteet();
//        at.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+" "+result);
//    }
//}
//public class addtxxt extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//    public addtxxt(){
//        this.setSize(300,200);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        b1 = new JButton("yiyue");
//        b2 = new JButton("eryue");
//        b3 = new JButton("sanyue");
//        b4,b5,b6,b12;
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b12;
//        JPanel panbutton = new JPanel(new GridLayout(4,3,5,5));
//        panbutton.add(b1);
//        panbutton.add(b2);
//        panbutton.add(b3);
//        panbutton.add(b4);
//        panbutton.add(b5);
//        panbutton.add(b6);
//        b12;
//        this.setLayout(new BorderLayout());
//        this.add(panbutton, BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//    }
//    public static void main(String[] args) {
//        addtxxt addtxxt = new addtxxt();
//        addtxxt.setVisible(true);
//    }
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(result+" "+content);
//    }
//}
//public class Cal extends JFrame implements ActionListener{
//    JTextField textField1 = new JTextField();
//    JTextField textField2 = new JTextField();
//    JTextField textField3 = new JTextField();
//    JButton button  =new JButton("xaingjia;");
//    JButton exit = new JButton("tuichu:");
//public Cal(){
//    this.setSize(200,200);
//    this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//    this.setLocationRelativeTo(null);
//    button.addActionListener(this);
//    exit.addActionListener(this);
//    JPanel panCal = new JPanel(new GridLayout(3,2));
//
//    }
//    public static void main(String[] args) {
//
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//
//    }
//}

//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//public class call extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 =new JTextField();
//    JButton add = new JButton(),exit = new JButton();
//    public call(){
//        this.setTitle("fudianjisuan");
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        this.setSize(200,200);
//        JPanel pancall = new JPanel(new GridLayout(4,2));
//        pancall.add(new Label("shuzi:"));
//        pancall.add(t1);
//        pancall.add(new Label("shuzi:"));
//        pancall.add(t2);
//        pancall.add(new Label("jieguo:"));
//        pancall.add(t3);
//        pancall.add(add);
//        pancall.add(exit);
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(pancall);
//    }
//    public static void main(String[] args) {
//        call call  = new call();
//        call.setVisible(true);
//    }
//    @Override
//    public void actionPerformed(ActionEvent e) {
//          if (e.getSource() == add){
//              String s1 = t1.getText();
//              String s2 = t2.getText();
//              if(s1.isEmpty()||s2.isEmpty()){
//                  JOptionPane.showMessageDialog(this,"Content dont't empty");
//              }else {
//                  t3.setText(String.valueOf(Double.parseDouble((s1)+Double.parseDouble(s2))));
//              }
//          }else if(e.getSource() == exit){
//              System.exit(0);
//          }
//    }
//}
//public class caal extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 = new JTextField();
//    JButton add = new JButton("相加"),exit = new JButton("退出");
//    public caal(){
//        this.setTitle("cal float:");
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        this.setSize(200,200);
//
//        JPanel pancal = new JPanel(new GridLayout(4,2));
//        pancal.add(new JLabel("shuzi:"));
//        pancal.add(t1);
//        pancal.add(new JLabel("shuzi:"));
//        pancal.add(t2);
//        pancal.add(new JLabel("shuzi:"));
//        pancal.add(t3);
//        pancal.add(add);
//        pancal.add(exit);
//
//        add.addActionListener(this);
//        exit.addActionListener(this);
//
//        add(pancal);
//    }
//    public static void main(String[] args) {
//        caal cal =new caal();
//        cal.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if ((e.getSource() ==add)){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if (s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"bukong:");
//            }else{
//                t3.setText(String.valueOf(Double.parseDouble(s1)+Double.parseDouble(s2)));
//            }
//        }else if(e.getSource() ==exit){
//            System.exit(0);
//        }
//    }
//}
//public class call extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3= new JTextField();
//    JButton add = new JButton("add"),exit = new JButton("exit");
//
//    public call(){
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        this.setSize(200,200);
//        this.setTitle("float cal");
//        JPanel calpan = new JPanel(new GridLayout(4,2));
//        calpan.add(new JLabel("1:"));
//        calpan.add(t1);
//        calpan.add(new JLabel("2:"));
//        calpan.add(t2);
//        calpan.add(new JLabel("3:"));
//        calpan.add(t3);
//        calpan.add(add);
//        calpan.add(exit);
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(calpan);
//    }
//    public static void main(String[] args) {
//        call ca = new call();
//        ca.setVisible(true);
//    }
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if(e.getSource()==add){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if(s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"bunengweikong");
//            }else{
//                t3.setText(String.valueOf(Double.parseDouble(s1)+Double.parseDouble(s2)));
//            }
//        }else if(e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}
//public class call extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 = new JTextField();
//    JButton add = new JButton("add:"),exit = new JButton("exit:");
//    public call(){
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setSize(200,200);
//        this.setLocationRelativeTo(null);
//        this.setTitle("float cal:");
//        JPanel capan = new JPanel(new GridLayout(4,2));
//        capan.add(new JLabel("1:"));
//        capan.add(t1);
//        capan.add(new JLabel("2:"));
//        capan.add(t2);
//        capan.add(new JLabel("3:"));
//        capan.add(t3);
//        capan.add(add);
//        capan.add(exit);
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(capan);
//    }
//    public static void main(String[] args) {
//        call c = new call();
//        c.setVisible(true);
//    }
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if(e.getSource()==add){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if(s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"cuowu!");
//            }else {
//                t3.setText(String.valueOf(Double.parseDouble(s1)+Double.parseDouble(s2)));
//            }
//        }else if(e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}
//public class calll extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 = new JTextField();
//    JButton add = new JButton("add:"),exit = new JButton("exit:");
//
//    public calll(){
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setSize(200,200);
//        this.setLocationRelativeTo(null);
//        this.setTitle("浮点型计算");
//        JPanel calpan = new JPanel(new GridLayout(4,2));
//        calpan.add(new JLabel("第一个数："));
//        calpan.add(t1);
//        calpan.add(new JLabel("第二个数："));
//        calpan.add(t2);
//        calpan.add(new JLabel("结果："));
//        calpan.add(t3);
//        calpan.add(add);
//        calpan.add(exit);
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(calpan);
//    }
//    public static void main(String[] args) {
//        calll ca = new calll();
//        ca.setVisible(true);
//    }
//
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if(s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"内容不能为空！");
//            }else {
//                DecimalFormat decimalFormat = new DecimalFormat("#.00");
////                DecimalFormat df = new DecimalFormat("#.00");
//                t3.setText(String.valueOf(Double.parseDouble(s1)+Double.parseDouble(s2)));
//            }
//        }else if(e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//import java.text.DecimalFormat;
//
//public class Cal extends JFrame implements ActionListener {
//    JTextField txt1 = new JTextField();
//    JTextField txt2 = new JTextField();
//    JTextField txt3 = new JTextField();
//    JButton button = new JButton("相加");
//    JButton exit = new JButton("退出");
//    public Cal(){
//        this.setSize(200,200);
//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        button.addActionListener(this);
//        exit.addActionListener(this);
//        JPanel panCal = new JPanel(new GridLayout(3,2));
//        panCal.add(new JLabel("第一个数:"));
//        panCal.add(txt1);
//        panCal.add(new JLabel("第二个数:"));
//        panCal.add(txt2);
//        panCal.add(new JLabel("结果:"));
//        panCal.add(txt3);
//        JPanel panButton = new JPanel();
//        panButton.add(button);
//        panButton.add(exit);
//        this.setLayout(new BorderLayout());
//        this.add(panButton,BorderLayout.SOUTH);
//        this.add(panCal,BorderLayout.CENTER);
//    }
//    public static void main(String[] args) {
//        Cal cal = new Cal();
//        cal.setVisible(true);
//    }
//    public void actionPerformed(ActionEvent e) {
//        String t1 = txt1.getText();
//        String t2 = txt2.getText();
//        if(e.getActionCommand().equals("相加")){
//            if(t1.isEmpty()||t2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"内容不能为空");
//            }else{
//                double d1 = Double.parseDouble(t1);
//                double d2 = Double.parseDouble(t2);
//                DecimalFormat df = new DecimalFormat("#.00");
//                String t3 = df.format(d1+d2);
//                txt3.setText(t3);
//            }
//        }
//        if (e.getActionCommand().equals("退出")){
//            System.exit(0);
//        }
//    }
//}
//public class calll extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 = new JTextField();
//    JButton add = new JButton("add:"),exit = new JButton("exit;");
//    public calll(){
//        this.setSize(200,200);
//        this.setTitle("float cal:");
//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        JPanel pancal = new JPanel(new GridLayout(4,2));
//        pancal.add(new JLabel("1:"));
//        pancal.add(t1);
//        pancal.add(new JLabel("2:"));
//        pancal.add(t2);
//        pancal.add(new JLabel("3:"));
//        pancal.add(t3);
//        pancal.add(add);
//        pancal.add(exit);
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(pancal);
//    }
//    public static void main(String[] args) {
//        calll ca = new calll();
//        ca.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if(s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"Please enter all the data");
//            }else {
//                t3.setText(String.valueOf(Double.parseDouble(s1)+Double.parseDouble(s2)));
//                DecimalFormat df = new DecimalFormat("#.00");
//            }
//        }else if(e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}
//public class addtext extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//    public addtext(){
//        this.setTitle("Add Text");
//        this.setSize(300,200);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        b1 = new JButton("1");
//        b2 =new JButton("2");
//        b3 = new JButton("3");
//        b4 = new JButton("4");
//        b5 = new JButton("5");
//        b6 = new JButton("6");
//        b7 = new JButton("1");
//        b8 =new JButton("2");
//        b9 = new JButton("3");
//        b10 = new JButton("4");
//        b11= new JButton("5");
//        b12 = new JButton("6");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//        JPanel panadd = new JPanel(new GridLayout(4,3,5,5));
//        panadd.add(b1);
//        panadd.add(b2);
//        panadd.add(b3);
//        panadd.add(b4);
//        panadd.add(b5);
//        panadd.add(b6);
//        panadd.add(b7);
//        panadd.add(b8);
//        panadd.add(b9);
//        panadd.add(b10);
//        panadd.add(b11);
//        panadd.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(panadd,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//    }
//    public static void main(String[] args) {
//        addtext ad = new addtext();
//        ad.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+" "+result);
//    }
//}
//public class addtext extends JFrame implements ActionListener {
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//
//    public addtext(){
//        this.setTitle("add text");
//        this.setSize(300,200);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        b1=new JButton("1:");
//        b2 = new JButton("2:");
//        b3 = new JButton("3:");
//        b4 = new JButton("4:");
//        b5 = new JButton("5:");
//        b6 = new JButton("6:");
//        b7 = new JButton("7:");
//        b8 = new JButton("8:");
//        b9 = new JButton("9:");
//        b10 = new JButton("10:");
//        b11 = new JButton("11:");
//        b12 = new JButton("12:");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//        JPanel addtpan  = new JPanel(new GridLayout(4,3,5,5));
//        addtpan.add(b1);
//        addtpan.add(b2);
//        addtpan.add(b3);
//        addtpan.add(b4);
//        addtpan.add(b5);
//        addtpan.add(b6);
//        addtpan.add(b7);
//        addtpan.add(b8);
//        addtpan.add(b9);
//        addtpan.add(b10);
//        addtpan.add(b11);
//        addtpan.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(addtpan,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//    }
//    public static void main(String[] args) {
//        addtext ad = new addtext();
//        ad.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+" "+result);
//    }
//}
//public class addtext extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField =  new JTextField();
//    public addtext(){
//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setTitle("add text");
//        this.setSize(300,200);
//        b1 = new JButton("1");
//        b2 = new JButton("2");
//        b3 = new JButton("3");
//        b4 = new JButton("4");
//        b5 = new JButton("5");
//        b6 = new JButton("6");
//        b7 = new JButton("7");
//        b8 = new JButton("8");
//        b9 = new JButton("9");
//        b10 = new JButton("10");
//        b11 = new JButton("11");
//        b12 = new JButton("12");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//        JPanel addtpan  = new JPanel(new GridLayout(4,3,5,5));
//        addtpan.add(b1);
//        addtpan.add(b2);
//        addtpan.add(b3);
//        addtpan.add(b4);
//        addtpan.add(b5);
//        addtpan.add(b6);
//        addtpan.add(b7);
//        addtpan.add(b8);
//        addtpan.add(b9);
//        addtpan.add(b10);
//        addtpan.add(b11);
//        addtpan.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(addtpan,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//
//    }
//    public static void main(String[] args) {
//        addtext at = new addtext();
//        at.setVisible(true);
//    }
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String reault  = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+" "+reault);
//    }
//}
//public class cal extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3  = new JTextField();
//    JButton add = new JButton("add:"),exit  = new JButton("exit:");
//    public cal(){
//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setSize(300,200);
//        this.setTitle("Float cal");
//        JPanel pancal = new JPanel(new GridLayout(4,2));
//        pancal.add( new JLabel("1:"));
//        pancal.add(t1);
//        pancal.add(new JLabel("2:"));
//        pancal.add(t2);
//        pancal.add(new JLabel("3:"));
//        pancal.add(t3);
//        pancal.add(add);
//        pancal.add(exit);
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(pancal);
//    }
//    public static void main(String[] args) {
//        cal ac = new cal();
//        ac.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if(e.getSource() ==add){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if (s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"Please fill all the fields");
//            }else{
//                t3.setText(String.valueOf(Double.parseDouble(s1)+Double.parseDouble(s2)));
//                DecimalFormat decimalFormat = new DecimalFormat("#.00");
//            }else if(e.getSource()==exit){
//                System.exit(0);
//            }
//        }
//    }
//}
//public class cal extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 = new JTextField();
//    JButton add = new JButton("add:"),exit= new JButton("exit:");
//    public cal(){
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        this.setTitle("cal float");
//        this.setSize(300,200);
//        JPanel calpan = new JPanel(new GridLayout(4,2));
//        calpan.add(new JLabel("1:"));
//        calpan.add(t1);
//        calpan.add(new JLabel("2:"));
//        calpan.add(t2);
//        calpan.add(new JLabel("3:"));
//        calpan.add(t3);
//        calpan.add(add);
//        calpan.add(exit);
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(calpan);
//    }
//    public static void main(String[] args) {
//        cal ca = new cal();
//        ca.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if(e.getSource()==add){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if (s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"jieifhie");
//            }else {
//                t3.setText(String.valueOf(Double.parseDouble(s1)+Double.parseDouble(s2)));
//                DecimalFormat df  = new DecimalFormat("#.00");
//            }
//        }else if(e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//import java.sql.*;
//

/// / 学生信息管理（仅保留查询+新增核心功能）
//public class SQLSelect extends JFrame implements ActionListener {
//    // 简化文本框变量名（易记）
//    JTextField tfId = new JTextField();
//    JTextField tfName = new JTextField();
//    JTextField tfMajor = new JTextField();
//    JTextField tfBirth = new JTextField();
//
//    // 数据库配置（核心参数，记死）
//    private final String URL = "jdbc:mysql://localhost:3306/exam";
//    private final String USER = "root";
//    private final String PWD = "QWERT12345";
//
//    public SQLSelect() {
//        // 窗体基础配置（精简）
//        setSize(300, 200);
//        setTitle("学生信息管理");
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        // 按钮（仅保留实现的新增/查询，删未实现的修改/删除）
//        JButton btnAdd = new JButton("新增");
//        JButton btnQuery = new JButton("查询");
//        btnAdd.addActionListener(this);
//        btnQuery.addActionListener(this);
//
//        // 输入面板（精简布局代码）
//        JPanel pInput = new JPanel(new GridLayout(4,2));
//        pInput.add(new JLabel("学号："));pInput.add(tfId);
//        pInput.add(new JLabel("姓名："));pInput.add(tfName);
//        pInput.add(new JLabel("专业："));pInput.add(tfMajor);
//        pInput.add(new JLabel("生日："));pInput.add(tfBirth);
//
//        // 按钮面板
//        JPanel pBtn = new JPanel();
//        pBtn.add(btnAdd);
//        pBtn.add(btnQuery);
//
//        // 组装窗体
//        setLayout(new BorderLayout());
//        add(pInput, BorderLayout.CENTER);
//        add(pBtn, BorderLayout.SOUTH);
//    }
//
//    // 主方法（精简）
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            new SQLSelect().setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    // 事件处理（核心逻辑保留，冗余删减）
//    public void actionPerformed(ActionEvent e) {
//        // 查询逻辑
//        if ("查询".equals(e.getActionCommand())) {
//            String id = tfId.getText().trim();
//            try (Connection conn = DriverManager.getConnection(URL, USER, PWD);
//                 PreparedStatement ps = conn.prepareStatement("select * from student where id=?")) {
//                ps.setString(1, id);
//                ResultSet rs = ps.executeQuery();
//                if (rs.next()) {
//                    tfName.setText(rs.getString(2));
//                    tfMajor.setText(rs.getString(3));
//                    tfBirth.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//
//        // 新增逻辑
//        if ("新增".equals(e.getActionCommand())) {
//            // 取值+非空校验
//            String id = tfId.getText().trim();
//            String name = tfName.getText().trim();
//            String major = tfMajor.getText().trim();
//            String birth = tfBirth.getText().trim();
//            if (id.isEmpty() || name.isEmpty() || major.isEmpty() || birth.isEmpty()) {
//                JOptionPane.showMessageDialog(this, "内容不能为空");
//                return;
//            }
//
//            // 执行新增
//            try (Connection conn = DriverManager.getConnection(URL, USER, PWD);
//                 PreparedStatement ps = conn.prepareStatement("insert into student values(?,?,?,?)")) {
//                ps.setString(1, id);
//                ps.setString(2, name);
//                ps.setString(3, major);
//                ps.setString(4, birth);
//                int res = ps.executeUpdate();
//                // 提示+清空
//                JOptionPane.showMessageDialog(this, res > 0 ? "添加成功" : "添加失败");
//                if (res > 0) {
//                    tfId.setText("");tfName.setText("");tfMajor.setText("");tfBirth.setText("");
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//    }
//}
//public class addtext extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//    public addtext(){
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//        setSize(300,200);
//        setTitle("add text");
//        b1 = new JButton("1:");
//        b2 = new JButton("2:");
//        b3 = new JButton("3:");
//        b4 = new JButton("4:");
//        b5 = new JButton("5:");
//        b6 = new JButton("6:");
//        b7 = new JButton("7:");
//        b8 = new JButton("8:");
//        b9 = new JButton("9:");
//        b10 = new JButton("10:");
//        b11 = new JButton("11:");
//        b12 = new JButton("12:");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//        JPanel panadd = new JPanel(new GridLayout(4,3,5,5));
//        panadd.add(b1);
//        panadd.add(b2);
//        panadd.add(b3);
//        panadd.add(b4);
//        panadd.add(b5);
//        panadd.add(b6);
//        panadd.add(b7);
//        panadd.add(b8);
//        panadd.add(b9);
//        panadd.add(b10);
//        panadd.add(b11);
//        panadd.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(panadd,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//    }
//    public static void main(String[] args) {
//        addtext ad = new addtext();
//        ad.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+" "+result);
//    }
//}

//public class sql extends JFrame implements ActionListener {
//    JTextField id = n
//    public sql(){
//
//    }
//    public static void main(String[] args) {
//
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//
//    }
//}
//public class sql extends JFrame implements ActionListener {
//    TextField id = new TextField(), name = new TextField(), major = new TextField(), date = new TextField();
//    private final String URL = "jdbc:mysql://localhost:3306/exam", USER = "root",
//            PASS = "";
//
//    public sql() {
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setSize(300, 300);
//        this.setLocationRelativeTo(null);
//        this.setTitle("学生信息管理系统");
//
//        JButton binsert = new JButton("insert");
//        JButton bdelete = new JButton("delete");
//        JButton bupdate = new JButton("update");
//        JButton bselect = new JButton("select");
//        bselect.addActionListener(this);
//        binsert.addActionListener(this);
//        bdelete.addActionListener(this);
//        bupdate.addActionListener(this);
//
//        JPanel paninput = new JPanel(new GridLayout(4, 2));
//        paninput.add(new JLabel("xuehao:"));
//        paninput.add(id);
//        paninput.add(new JLabel("name:"));
//        paninput.add(name);
//        paninput.add(new JLabel("major:"));
//        paninput.add(major);
//        paninput.add(new JLabel("date:"));
//        paninput.add(date);
//
//        JPanel panbuton = new JPanel();
//        panbuton.add(binsert);
//        panbuton.add(bdelete);
//        panbuton.add(bupdate);
//        panbuton.add(bselect);
//
//        this.setLayout(new BorderLayout());
//        this.add(paninput, BorderLayout.CENTER);
//        this.add(panbuton, BorderLayout.SOUTH);
//    }
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            sql sq = new sql();
//            sq.setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getActionCommand().equals("查询：")){
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps = cn.prepareStatement("select *from student where id=?");
//                ps.setString(1,ID);
//                ResultSet rs = ps.executeQuery();
//                if(rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//        if (e.getActionCommand().equals("查询：")){
//            String ID = id.getText();
//            Connection cn = DriverManager.getConnection(URL,USER,PASS);
//            PreparedStatement ps = cn.prepareStatement("select *from student where id = ?");
//            ps.setString(1,ID);
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()){
//                name.setText(rs.getString(2));
//                major.setText(rs.getString(3));
//                date.setText(rs.getString(4));
//            }
//        }
//        if (e.getActionCommand().equals("查询:")){
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps = cn.prepareStatement("select *from where id=?");
//                ps.setString(1,ID);
//                ResultSet rs = ps.executeQuery();
//                if (rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//
//        }
//    }
//        if (e.getActionCommand().equals("查询：")) {
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL, USER, PASS);
//                PreparedStatement ps = cn.prepareStatement("select *from student where id=?");
//                ps.setString(1, ID);
//                ResultSet rs = ps.executeQuery();
//                if (rs.next()) {
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//        if (e.getActionCommand().equals("新增：")) {
//            String ID = id.getText(), NAME = name.getText(),
//                    MAJOR = major.getText(), DATE = date.getText();
//            if (ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"内容不能为空");
//            }else{
//                try {
//                    Connection cn = DriverManager.getConnection(URL, USER, PASS);
//                    PreparedStatement ps = cn.prepareStatement("insert into student values(?,?,?,?)");
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(4,DATE);
//
//                    int i = ps.executeUpdate();
//                    if (i>0){
//                        JOptionPane.showConfirmDialog(this,"信息添加成功");
//                        id.setText("");
//                        name.setText("");
//                        major.setText("");
//                        date.setText("");
//                    }else {
//                        JOptionPane.showConfirmDialog(this,"信息添加失败");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//    }
//}
//        if (e.getActionCommand().equals("查询：")){
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps = cn.prepareStatement("select *from student where id=?");
//                ps.setString(1,ID);
//                ResultSet rs = ps.executeQuery();
//                if (rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//        if (e.getActionCommand().equals("增加：")){
//            String ID = id.getText();
//            String NAME = name.getText();
//            String MAJOR = major.getText();
//            String DATE = date.getText();
//            if (ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"内容不能为空");
//            }else {
//                try {
//                    Connection cn  = DriverManager.getConnection(URL,USER,PASS);
//                    PreparedStatement ps = cn.prepareStatement("insert into students values(?,?,?,?)");
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(4,DATE);
//                    int i = ps.executeUpdate();
//                    if(i>0){
//                        JOptionPane.showConfirmDialog(this,"Success!");
//                        id.setText("");
//                        name.setText("");
//                        major.setText("");
//                        date.setText("");
//                }else {
//                        JOptionPane.showConfirmDialog(this,"Fail");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//        if (e.getActionCommand().equals("增添：")){
//            String ID = id.getText();
//            String NAME = name.getText();
//            String MAJOR = major.getText();
//            String DATE = date.getText();
//            if (ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"content is not empty");
//            }else {
//                try {
//                    Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                    PreparedStatement ps = cn.prepareStatement("insert into student values(?,?,?,?)");
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(4,DATE);
//                    int i = ps.executeUpdate();
//                    if(i>0){
//                        JOptionPane.showConfirmDialog(this,"Success");
//                        id.setText(ID);
//                        name.setText(NAME);
//                        major.setText(MAJOR);
//                        date.setText(DATE);
//                    }else{
//                        JOptionPane.showConfirmDialog(this, "Fail!");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//    }
//}


//
//public class sql extends JFrame implements ActionListener{
//    JTextField name = new JTextField(),id = new JTextField(),
//    major = new JTextField(),date = new JTextField();
//    private final String URL = "jdbc:mysql://localhost:3306/exam",
//    USER = "root",PASS = "";
//    public sql(){
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//        setSize(300,300);
//        setTitle("学生信息管理系统");
//
//        JButton binsert = new JButton("indert");
//        JButton bdelete = new JButton("delete");
//        JButton bupdate = new JButton("update");
//        JButton bselect = new JButton("select");
//        bselect.addActionListener(this);
//        bdelete.addActionListener(this);
//        bupdate.addActionListener(this);
//        binsert.addActionListener(this);
//
//        JPanel paninput = new JPanel(new GridLayout(4,2));
//        paninput.add(new JLabel("name:"));
//        paninput.add(name);
//        paninput.add(new JLabel("id:"));
//        paninput.add(id);
//        paninput.add(new JLabel("major:"));
//        paninput.add(major);
//        paninput.add(new JLabel("date:"));
//        paninput.add(date);
//
//        JPanel panbutton = new JPanel();
//        panbutton.add(binsert);
//        panbutton.add(bdelete);
//        panbutton.add(bupdate);
//        panbutton.add(bselect);
//
//        this.setLayout(new BorderLayout());
//        this.add(paninput,BorderLayout.CENTER);
//        this.add(panbutton,BorderLayout.SOUTH);
//    }
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            sql  sl = new sql();
//            sl.setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public void actionPerformed(ActionEvent e) {
//        if (e.getActionCommand().equals("查询：")){
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps = cn.prepareStatement("select *from student where id = ?");
//                ps.setString(1,ID);
//                ResultSet rs = ps.executeQuery();
//                if (rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//        if (e.getActionCommand().equals("增加：")){
//            String ID = id.getText();
//            String NAME = name.getText();
//            String MAJOR = major.getText();
//            String DATE = date.getText();
//            if(ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"不能为空！");
//            }else{
//                try {
//                    Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                    PreparedStatement ps = cn.prepareStatement("insert into student values(?,?,?,?)");
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(4,DATE);
//                    int i =ps.executeUpdate();
//                    if (i>0){
//                        JOptionPane.showConfirmDialog(this,"成功");
//                        id.setText("");
//                        name.setText("");
//                        major.setText("");
//                        date.setText("");
//                    }else {
//                        JOptionPane.showConfirmDialog(this,"失败！");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//    }
//}
//public class sql extends JFrame implements ActionListener{
//    JTextField id = new JTextField(),name =new JTextField(),
//    major = new JTextField(),date = new JTextField();
//    private final String URL = "jdbc:mysql://localhost:3306/exam",
//    USER = "root",PASS = "";
//
//    public sql(){
//        setTitle("学生信息管理系统");
//        setSize(300,300);
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        JButton binsert = new JButton("zengtian");
//        JButton bdelete = new JButton("delete");
//        JButton bupdate = new JButton("update");
//        JButton bselect = new JButton("select");
//        binsert.addActionListener(this);
//        bdelete.addActionListener(this);
//        bupdate.addActionListener(this);
//        bselect.addActionListener(this);
//
//        JPanel panInput  = new JPanel(new GridLayout(4,2));
//        panInput.add(new JLabel("学号："));
//        panInput.add(id);
//        panInput.add(new JLabel("名字："));
//        panInput.add(name);
//        panInput.add(new JLabel("专业；"));
//        panInput.add(major);
//        panInput.add(new JLabel("出生日期："));
//        panInput.add(date);
//
//        JPanel panbutton = new JPanel();
//        panbutton.add(binsert);
//        panbutton.add(bdelete);
//        panbutton.add(bupdate);
//        panbutton.add(bselect);
//
//        this.setLayout(new BorderLayout());
//        this.add(panInput,BorderLayout.CENTER);
//        this.add(panbutton,BorderLayout.SOUTH);
//        }
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            sql sl = new sql();
//            sl.setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getActionCommand().equals("cahxun")){
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps = cn.prepareStatement("select * from student where id = ?;");
//                ps.setString(1,ID);
//                ResultSet rs = ps.executeQuery();
//                if(rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//        if (e.getActionCommand().equals("znegtian")){
//            String ID = id.getText();
//            String NAME = name.getText();
//            String MAJOR = major.getText();
//            String DATE = date.getText();
//            if(ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"内容不能为空！");
//            }else{
//                try {
//                    Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                    PreparedStatement ps = cn.prepareStatement("insert into student values(?,?,?,?)");
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(3,DATE);
//                    int i  =ps.executeUpdate();
//                    if(i>0){
//                        JOptionPane.showConfirmDialog(this,"成功！");
//                        id.setText("");
//                        name.setText("");
//                        major.setText("");
//                        date.setText("");
//                    }else {
//                        JOptionPane.showConfirmDialog(this,"shibai!");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//    }
//}
//public class sql extends JFrame implements ActionListener{
//    JTextField id = new JTextField(),name = new JTextField(),major = new JTextField(),date = new JTextField();
//    private final String URL = "jdbc:mysql://localhost:3306/exam",
//    USER = "root",
//    PASS = "";
//
//    public sql(){
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//        setTitle("学生信息管理系统");
//        setSize(300,300);
//
//        JButton binsert  = new JButton("新增：");
//        JButton bdelete  = new JButton("删除：");
//        JButton bupdate  = new JButton("修改");
//        JButton bselect  = new JButton("查询");
//        binsert.addActionListener(this);
//        bdelete.addActionListener(this);
//        bupdate.addActionListener(this);
//        bselect.addActionListener(this);
//
//        JPanel panInput = new JPanel(new GridLayout(4,2));
//        panInput.add(new JLabel("学号："));
//        panInput.add(id);
//        panInput.add(new JLabel("姓名："));
//        panInput.add(name);
//        panInput.add(new JLabel("专业"));
//        panInput.add(major);
//        panInput.add(new JLabel("出生日期："));
//        panInput.add(date);
//
//        JPanel panbutton = new JPanel();
//        panbutton.add(bdelete);
//        panbutton.add(binsert);
//        panbutton.add(bupdate);
//        panbutton.add(bselect);
//
//        this.setLayout(new BorderLayout());
//        this.add(panInput,BorderLayout.CENTER);
//        this.add(panbutton,BorderLayout.SOUTH);
//
//    }
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            sql sq = new sql();
//            sq.setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//    public void actionPerformed(ActionEvent e) {
//        if (e.getActionCommand().equals("查询")){
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL, USER,PASS);
//                PreparedStatement ps = cn.prepareStatement("select *from student where id = ?");
//                ps.setString(1,ID);
//                ResultSet rs = ps.executeQuery();
//                if (rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//        if (e.getActionCommand().equals("新增")){
//            String ID = id.getText();
//            String NAME = name.getText();
//            String MAJOR = major.getText();
//            String DATE = date.getText();
//            if(ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"不能为空！");
//            }else{
//                try {
//                    Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                    PreparedStatement ps = cn.prepareStatement("insert into student values(?,?,?,?)");
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(4,DATE);
//                    int i = ps.executeUpdate();
//                    if (i>0){
//                        JOptionPane.showConfirmDialog(this,"chenggong!");
//                        id.setText("");
//                        name.setText("");
//                        major.setText("");
//                        date.setText("");
//                    }else {
//                        JOptionPane.showConfirmDialog(this,"failure!");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//    }
//}
//public class imageInput{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("图片导入");
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setSize(600,400);
//        w.setLocationRelativeTo(null);
//        imagePanel ip = new imagePanel();
//        w.add(ip);
//        w.setVisible(true);
//    }
//}
//class imagePanel extends JPanel{
//    public void paint(Graphics g){
//        super.paint(g);
//        try {
//            BufferedImage image = ImageIO.read(getClass().getResource("1024.jpg"));
//            g.drawImage(image,0,0,600,400,this);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}
//public class B_2{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("北斗七星");
//        w.setSize(600,400);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        ballPanel wp  = new ballPanel();
//        wp.setBackground(Color.black);
//        w.add(wp);
//        w.setVisible(true);
//    }
//}
//class ballPanel extends JPanel{
//    private String[] name = {"瑶光", "开阳", "玉衡", "天权", "天玑", "天璇", "天枢"};
//    private int[] ix = {75, 135, 165, 195, 195, 255, 285};
//    private int[] iy = {115, 145, 175, 205, 265, 295, 235};
//    private Color[] color = {Color.BLUE, Color.WHITE, Color.WHITE,
//            Color.WHITE, Color.WHITE, Color.WHITE, Color.RED};
//    public void paint(Graphics g){
//        super.paint(g);
//        for (int i = 0; i < name.length; i++) {
//            g.setColor(color[i]);
//            g.fillOval(ix[i],iy[i],10,10);
//            g.setColor(Color.white);
//            g.drawString(name[i],ix[i]-15,iy[i]-10);
//        }g.setColor(Color.white);
//        for (int i = 0; i < name.length-1; i++) {
//            int cx = ix[i]+5;
//            int cy = iy[i]+5;
//            int nx = ix[i+1]+5;
//            int ny = iy[i+1]+5;
//            g.drawLine(cx,cy,nx,ny);
//        }
//    }
//}
//public class B_3{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter your weight:");
//        int weight = sc.nextInt();
//        String level,result;
//        if(weight<18){
//            level = "";
//            result = "";
//        }else if (weight<24){
//            level = "";
//            result = "";
//        }else if(weight<28){
//            level = "";
//            result = "";
//        }else if (weight<32){
//            level = "";
//            result  ="";
//        }else {
//            level = "";
//            result = "";
//        }
//        System.out.println("zhuangtai"+level);
//        System.out.println("jianyi"+result);
//    }
//}
//public class B_4{
//    public static void main(String[] args) {
//        JFrame w=  new JFrame("ball Game");
//        w.setSize(600,500);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        ballpanel bp = new ballpanel();
//        Thread thread = new Thread(bp);
//        thread.start();
//        w.add(bp);
//        w.setVisible(true);
//    }
//}
//class ballpanel extends JPanel implements Runnable{
//    int x = 0;
//    int y = 0;
//    public void paint(Graphics g){
//        super.paint(g);
//        g.setColor(Color.yellow);
//        g.fillOval(x,y,10,10);
//    }
//    @Override
//    public void run() {
//        while (true) {
//            y++;
//            if(y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}
//public class B_5 extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//
//    public B_5(){
//        setSize(300,200);
//        setTitle("月份按钮输出");
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//        b1 = new JButton("一月");
//        b2 = new JButton("二月");
//        b3 = new JButton("三月");
//        b4 = new JButton("四月");
//        b5 = new JButton("五月");
//        b6 = new JButton("六月");
//        b7 = new JButton("七月");
//        b8 = new JButton("八月");
//        b9 = new JButton("九月");
//        b10 = new JButton("十月");
//        b11 = new JButton("十一月");
//        b12= new JButton("十二月");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//
//        JPanel panadd = new JPanel(new GridLayout(4,3,5,5));
//        panadd.add(b1);
//        panadd.add(b2);
//        panadd.add(b3);
//        panadd.add(b4);
//        panadd.add(b5);
//        panadd.add(b6);
//        panadd.add(b7);
//        panadd.add(b8);
//        panadd.add(b9);
//        panadd.add(b10);
//        panadd.add(b11);
//        panadd.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(panadd,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//    }
//    public static void main(String[] args) {
//        B_5 addtext = new B_5();
//        addtext.setVisible(true);
//    }
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String level = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+" "+level);
//    }
//}
//public class B_5 extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//    public B_5(){
//        this.setSize(300,200);
//        this.setTitle("Add Text");
//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//
//        b1 = new JButton("1");
//        b2 = new JButton("2");
//        b3 = new JButton("3");
//        b4 = new JButton("4");
//        b5 = new JButton("5");
//        b6 = new JButton("6");
//        b7 = new JButton("7");
//        b8 = new JButton("8");
//        b9 = new JButton("9");
//        b10 = new JButton("10");
//        b11 = new JButton("11");
//        b12 = new JButton("12");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//
//        JPanel panadd = new JPanel(new GridLayout(4,3,5,5));
//        panadd.add(b1);
//        panadd.add(b2);
//        panadd.add(b3);
//        panadd.add(b4);
//        panadd.add(b5);
//        panadd.add(b6);
//        panadd.add(b7);
//        panadd.add(b8);
//        panadd.add(b9);
//        panadd.add(b10);
//        panadd.add(b11);
//        panadd.add(b12);
//        this.setLayout(new BorderLayout());
//        this.add(panadd,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//
//    }
//    public static void main(String[] args) {
//        B_5 b = new B_5();
//        b.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result  = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+" "+result);
//    }
//}
//public class B_6 extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 = new JTextField();
//    JButton add = new JButton("相加"),exit = new JButton("退出");
//    public  B_6(){
//        this.setSize(300,200);
//        this.setTitle("浮点型计算");
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//
//        JPanel pancal = new JPanel(new GridLayout(4,2));
//        pancal.add(new JLabel("第一个数："));
//        pancal.add(t1);
//        pancal.add(new JLabel("第二个数："));
//        pancal.add(t2);
//        pancal.add(new JLabel("结果："));
//        pancal.add(t3);
//
//        pancal.add(add);
//        pancal.add(exit);
//
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(pancal);
//    }
//
//    public static void main(String[] args) {
//        B_6 b = new B_6();
//        b.setVisible(true);
//    }
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1= t1.getText();
//            String s2 = t2.getText();
//            if(s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"不能为空");
//            }else{
//                double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
//                DecimalFormat df  =new DecimalFormat("#.00");
//                t3.setText(df.format(sum));
//            }
//        }else if(e.getSource()==exit){
//            System.exit(0);
//        }
//    }
////}
//public class B_6 extends JFrame implements ActionListener{
//    TextField t1= new TextField(),t2 = new TextField(),t3=new TextField();
//    JButton add = new JButton("相加"),exit = new JButton("离开");
//
//    public B_6(){
//        setTitle("浮点型计算");
//        setSize(300,200);
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        JPanel pancal = new JPanel(new GridLayout(4,2));
//        pancal.add(new JLabel("第一个数："));
//        pancal.add(t1);
//        pancal.add(new JLabel("第二个数："));
//        pancal.add(t2);
//        pancal.add(new JLabel("结果："));
//        pancal.add(t3);
//
//        pancal.add(add);
//        pancal.add(exit);
//
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(pancal);
//    }
//
//    public static void main(String[] args) {
//        B_6 b = new B_6();
//        b.setVisible(true);
//    }
//
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText();
//            String s2  = t2.getText();
//            if (s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"bukong");
//            }else {
//                Double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
//                DecimalFormat df = new DecimalFormat("0.00");
//                t3.setText(df.format(sum));
//            }
//        }else if(e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}

//public class B_6 extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3  =new JTextField();
//    JButton add = new JButton("xaingjia"),exit = new JButton("tuichu");
//    DecimalFormat decimalFormat = new DecimalFormat("#.00");
//    public B_6(){
//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setSize(300,200);
//        this.setTitle("浮点型计算");
//
//        JPanel pancal = new JPanel(new GridLayout(4,2));
//        pancal.add(new JLabel("第一个数："));
//        pancal.add(t1);
//        pancal.add(new JLabel("第二个数："));
//        pancal.add(t2);
//        pancal.add(new JLabel("结果："));
//        pancal.add(t3);
//
//        pancal.add(add);
//        pancal.add(exit);
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(pancal);
//
//    }
//    public static void main(String[] args) {
//        B_6 b = new B_6();
//        b.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText();
//            String s2 = t2.getText();
//            if (s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"kong!");
//            }else {
//                Double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
//                t3.setText(decimalFormat.format(sum));
//            }
//        }else if(e.getSource() ==exit){
//            System.exit(0);
//        }
//    }
//}
//public class B_6 extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 =new JTextField(),t3 = new JTextField();
//    JButton add =new JButton("add"),
//    exit = new JButton("exit");
//
//    public B_6(){
//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setTitle("浮点型计算");
//        this.setSize(300,200);
//
//        JPanel pancal = new JPanel(new GridLayout(4,2));
//        pancal.add(new JLabel("第一个数："));
//        pancal.add(t1);
//        pancal.add(new JLabel("第二个数："));
//        pancal.add(t2);
//        pancal.add(new JLabel("jieguo："));
//        pancal.add(t3);
//
//        pancal.add(add);
//        pancal.add(exit);
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(pancal);
//
//    }
//    public static void main(String[] args) {
//        B_6 b = new B_6();
//        b.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText(),
//                    s2 = t2.getText();
//            if(s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"kongbuxing!");
//            }else {
//                Double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
//                DecimalFormat decimalFormat = new DecimalFormat("#.00");
//                t3.setText(decimalFormat.format(sum));
//            }
//        }else if(e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}
//public class B_7 extends JFrame implements ActionListener{
//    JTextField id = new JTextField();
//    JTextField name= new JTextField();
//    JTextField major = new JTextField();
//    JTextField date = new JTextField();
//    private final String URL= "jdbc:mysql://localhost:3306/exam",
//    USER = "root",PASS = "";
//
//    public B_7(){
//        this.setSize(300,300);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setTitle("学生信息管理系统");
//        this.setLocationRelativeTo(null);
//        JButton binsert  =new JButton("insert");
//        JButton bdelete  =new JButton("delete");
//        JButton bupdate  =new JButton("update");
//        JButton bselect  =new JButton("select");
//        binsert.addActionListener(this);
//        bdelete.addActionListener(this);
//        bupdate.addActionListener(this);
//        bselect.addActionListener(this);
//
//        JPanel pansql = new JPanel(new GridLayout(4,2));
//        pansql.add(new JLabel("学号："));
//        pansql.add(id);
//        pansql.add(new JLabel("姓名："));
//        pansql.add(name);
//        pansql.add(new JLabel("专业："));
//        pansql.add(major);
//        pansql.add(new JLabel("出生日期："));
//        pansql.add(date);
//
//        JPanel panbutton = new JPanel();
//        panbutton.add(binsert);
//        panbutton.add(bdelete);
//        panbutton.add(bupdate);
//        panbutton.add(bselect);
//
//        this.setLayout(new BorderLayout());
//        this.add(pansql,BorderLayout.CENTER);
//        this.add(panbutton,BorderLayout.SOUTH);
//
//
//    }
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            B_7 b = new B_7();
//            b.setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource().equals("查询：")){
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps = cn.prepareStatement("select *from student where id =?");
//                ps.setString(1,ID);
//                ResultSet rs = ps.executeQuery();
//                if (rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }if(e.getSource().equals("xinzeng:")){
//            String ID = id.getText();
//            String NAME = name.getText();
//            String MAJOR = major.getText();
//            String DATE = date.getText();
//
//            if (ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"bukong");
//            }else {
//                try {
//                    Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                    PreparedStatement ps   = cn.prepareStatement("insert into student values(?,?,?,?)");
//
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(4,DATE);
//                    int i = ps.executeUpdate();
//
//                    if (i>0){
//                        JOptionPane.showConfirmDialog(this,"success");
//                        id.setText("");
//                        name.setText("");
//                        major.setText("");
//                        date.setText("");
//                    }else {
//                        JOptionPane.showConfirmDialog(this,"shibai");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//        }
//    }
//public class ball {
//    public static void main(String[] args) {
//        JFrame w = new JFrame("BAll Game");
//        w.setSize(600,400);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        ballpanel bp = new ballpanel();
//        Thread t = new Thread(bp);
//        t.start();
//        w.add(bp);
//        w.setVisible(true);
//    }
//}
//class ballpanel extends JPanel implements Runnable{
//    int x = 0;
//    int y = 0;
//    public void paint(Graphics g){
//        super.paint(g);
//        g.setColor(Color.yellow);
//        g.fillOval(x,y,10,10);
//    }
//    @Override
//    public void run() {
//        while (true) {
//            y++;
//            if (y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}
//public class addtext extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//
//    public addtext(){
//        this.setTitle("add text:");
//        this.setSize(300,200);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//
//        JButton b1 = new JButton("1");
//        JButton b2 = new JButton("1");
//        JButton b3 = new JButton("1");
//        JButton b4 = new JButton("1");
//        JButton b5 = new JButton("1");
//        JButton b6 = new JButton("1");
//        JButton b7 = new JButton("1");
//        JButton b8 = new JButton("1");
//        JButton b9 = new JButton("1");
//        JButton b10 = new JButton("1");
//        JButton b11 = new JButton("1");
//        JButton b12 = new JButton("1");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//
//        JPanel panadd = new JPanel(new GridLayout(4,3,5,5));
//        panadd.add(b1);
//        panadd.add(b2);
//        panadd.add(b3);
//        panadd.add(b4);
//        panadd.add(b5);
//        panadd.add(b6);
//        panadd.add(b7);
//        panadd.add(b8);
//        panadd.add(b9);
//        panadd.add(b10);
//        panadd.add(b11);
//        panadd.add(b12);
//
//        this.setLayout(new BorderLayout());
//        this.add(panadd,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//
//    }
//
//    public static void main(String[] args) {
//        addtext addtext = new addtext();
//        addtext.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result = e.getActionCommand();
//        String content =  textField.getText();
//        textField.setText(content+" "+result);
//    }
//}

//public class cal extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3  =new JTextField();
//    JButton add = new JButton("add");
//    JButton exit  =new JButton("exit");
//
//    public cal(){
//        setSize(300,200);
//        setTitle("浮点型计算");
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        JPanel paninput = new JPanel(new GridLayout(4,2));
//        paninput.add(new JLabel("1:"));
//        paninput.add(t1);
//        paninput.add(new JLabel("2:"));
//        paninput.add(t2);
//        paninput.add(new JLabel("3:"));
//        paninput.add(t3);
//
//        paninput.add(add);
//        paninput.add(exit);
//
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(paninput);
//
//    }
//    public static void main(String[] args) {
//        cal c = new cal();
//        c.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText();
//            String s2 = t2.getText();
//            if(s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"不能为空！");
//            }else {
//                Double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
//                DecimalFormat decimalFormat = new DecimalFormat("#.00");
//                t3.setText(decimalFormat.format(sum));
//            }
//        }else if (e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}
//public class cal extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 = new JTextField();
//    JButton add= new JButton("add"),exit = new JButton("exit");
//
//    public cal(){
//        setSize(300,200);
//        setLocationRelativeTo(null);
//        setLocationRelativeTo(null);
//        setTitle("浮点型计算");
//
//        JPanel pancal = new JPanel(new GridLayout(4,2));
//        pancal.add(new JLabel("1:"));
//        pancal.add(t1);
//        pancal.add(new JLabel("1:"));
//        pancal.add(t2);
//        pancal.add(new JLabel("1:"));
//        pancal.add(t3);
//
//        pancal.add(add);
//        pancal.add(exit);
//
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(pancal);
//
//    }
//    public static void main(String[] args) {
//        cal c = new cal();
//        c.setVisible(true);
//
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText();
//            String s2 = t2.getText();
//            if(s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"bunengweikong!");
//            }else{
//                Double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
//                DecimalFormat decimalFormat = new DecimalFormat("#.00");
//                t3.setText(decimalFormat.format(sum));
//            }
//        }else if(e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}
//public class  sql extends JFrame implements ActionListener{
//    JButton id = new JButton(),name = new JButton(),major = new JButton(),date = new JButton();
//    private final String URL = "jdbc:mysql://localhost:3306/exam",USER = "root",PASS = "";
//
//    public sql(){
//        setTitle("学生信息管理系统");
//        setSize(300,200);
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        JButton binsert = new JButton("insert");
//        JButton bdelete = new JButton("delete");
//        JButton bupdate = new JButton("update");
//        JButton bselect = new JButton("select");
//        binsert.addActionListener(this);
//        bdelete.addActionListener(this);
//        bupdate.addActionListener(this);
//        bselect.addActionListener(this);
//
//        JPanel panadd = new JPanel(new GridLayout(4,2));
//        panadd.add(new JLabel("学号"));
//        panadd.add(id);
//        panadd.add(new JLabel("姓名"));
//        panadd.add(name);
//        panadd.add(new JLabel("专业"));
//        panadd.add(major);
//        panadd.add(new JLabel("出生日期"));
//        panadd.add(date);
//
//        JPanel panbutton = new JPanel();
//        panbutton.add(binsert);
//        panbutton.add(bdelete);
//        panbutton.add(bupdate);
//        panbutton.add(bselect);
//
//        this.setLayout(new BorderLayout());
//        this.add(panadd,BorderLayout.CENTER);
//        this.add(panbutton,BorderLayout.SOUTH);
//    }
//
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            sql s = new sql();
//            s.setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getActionCommand().equals("cahxun:")){
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps  =cn.prepareStatement("select *from student where id  =?");
//                ps.setString(1,ID);
//                ResultSet rs  =ps.executeQuery();
//                if (rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }else if (e.getActionCommand().equals("xinzeng:")){
//            String ID = id.getText();
//            String NAME = name.getText();
//            String MAJOR = major.getText();
//            String DATE = date.getText();
//            if (NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()||ID.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"不能为空");
//            }else {
//                try {
//                    Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                    PreparedStatement ps = cn.prepareStatement("insert into student values (?,?,?,?)");
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(4,DATE);
//                    int i = ps.executeUpdate();
//                    if(i>0){
//                        JOptionPane.showConfirmDialog(this,"success！");
//                    }else {
//                        JOptionPane.showConfirmDialog(this,"fail!");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//    }
//}
//public class sql extends JFrame implements ActionListener{
//    JTextField id = new JTextField();
//    JTextField name = new JTextField();
//    JTextField major = new JTextField();
//    JTextField date = new JTextField();
//    private final String URL = "jdbc:mysql://localhost:3306/exam",
//    USER  = "root",PASS  ="";
//
//    public sql(){
//        setTitle("学生信息管理系统");
//        setSize(300,200);
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        JButton binsert = new JButton("insert");
//        JButton bdelete = new JButton("delete");
//        JButton bupdate = new JButton("update");
//        JButton bselect = new JButton("select");
//        binsert.addActionListener(this);
//        bdelete.addActionListener(this);
//        bupdate.addActionListener(this);
//        bselect.addActionListener(this);
//
//        JPanel panadd  = new JPanel(new GridLayout(4,2));
//        panadd.add(new JLabel("学号："));
//        panadd.add(id);
//        panadd.add(new JLabel("姓名："));
//        panadd.add(name);
//        panadd.add(new JLabel("专业："));
//        panadd.add(major);
//        panadd.add(new JLabel("生日："));
//        panadd.add(date);
//
//        JPanel panbutton = new JPanel();
//        panbutton.add(binsert);
//        panbutton.add(bdelete);
//        panbutton.add(bupdate);
//        panbutton.add(bselect);
//
//        this.setLayout(new BorderLayout());
//        this.add(panadd,BorderLayout.CENTER);
//        this.add(panbutton,BorderLayout.SOUTH);
//    }
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            sql s = new sql();
//            s.setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getActionCommand().equals("查询：")){
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps = cn.prepareStatement("select *from student where id = ?");
//                ps.setString(1,ID);
//                ResultSet rs  =ps.executeQuery();
//                if (rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }if (e.getActionCommand().equals("增添：")){
//            String ID = id.getText();
//            String NAME = name.getText();
//            String MAJOR = name.getText();
//            String DATE = name.getText();
//            if (ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"bunengweikong!");
//            }else {
//                try {
//                    Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                    PreparedStatement ps = cn.prepareStatement("insert into student values (?,?,?,?)");
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(4,DATE);
//                    int i  = ps.executeUpdate();
//                    if (i>0){
//                        JOptionPane.showConfirmDialog(this,"Success!");
//                        id.setText("");
//                        name.setText("");
//                        major.setText("");
//                        date.setText("");
//                    }else{
//                        JOptionPane.showConfirmDialog(this,"failure");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//    }
//}
//public class BMI{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("nhifsi");
//        int weight = sc.nextInt();
//        String level,result;
//        if (weight<18){
//            level = "";
//            result = "";
//        }else if(weight<24){
//            level = "";
//            result = "";
//        }else if(weight<28){
//            level = "";
//            result = "";
//        }else if(weight<32){
//            level = "";
//            result = "";
//        }else{
//            level = "";
//            result = "";
//        }
//        System.out.println("zhaungtai"+level);
//        System.out.println("jianyi"+result);
//    }
//}
//public class bigdipper{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("Ball Game");
//        w.setSize(600,400);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        dspanel ds = new dspanel();
//        ds.setBackground(Color.black);
//        w.add(ds);
//        w.setVisible(true);
//    }
//}
//class dspanel extends JPanel{
//    private String[] name = {"瑶光", "开阳", "玉衡", "天权", "天玑", "天璇", "天枢"};
//    private int[] ix = {75, 135, 165, 195, 195, 255, 285};
//    private int[] iy = {115, 145, 175, 205, 265, 295, 235};
//      private Color[] color = {Color.blue,Color.white, Color.white, Color.white, Color.white, Color.white, Color.red};
//      public void paint(Graphics g){
//          super.paint(g);
//          for (int i = 0; i < name.length; i++) {
//              g.setColor(color[i]);
//              g.fillOval(ix[i],iy[i],10,10);
//              g.setColor(Color.white);
//              g.drawString(name[i],ix[i]-15,iy[i]-10);
//          }g.setColor(Color.white);
//          for (int i = 0; i < name.length-1; i++) {
//              int cx  = ix[i]+5;
//              int cy  = iy[i]+5;
//              int nx = ix[i+1]+5;
//              int ny = iy[i+1]+5;
//              g.drawLine(cx,cy,nx,ny);
//          }
//      }
//}
//public class imageinput{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("图片插入");
//        w.setSize(600,400);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        imagepanel img = new imagepanel();
//        w.add(img);
//        w.setVisible(true);
//    }
//}
//class imagepanel extends JPanel{
//    public void paint(Graphics g){
//        super.paint(g);
//        try {
//            BufferedImage image = ImageIO.read(getClass().getResource("1024.jpg"));
//            g.drawImage(image,0,0,600,400,this);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}
//public class ball{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("BalL Game");
//        w.setSize(600,400);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        ballpanel bp = new ballpanel();
//        Thread t = new Thread(bp);
//        t.start();
//        w.add(bp);
//        w.setVisible(true);
//    }
//}
//class ballpanel extends JPanel implements Runnable{
//    int x = 0;
//    int y = 0;
//    public void paint(Graphics g){
//        super.paint(g);
//        g.setColor(Color.yellow);
//        g.fillOval(x,y,10,10);
//    }
//    @Override
//    public void run() {
//        while (true){
//            y++;
//            if (y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}
//public class Cal extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2= new JTextField(),t3= new JTextField();
//    JButton add = new JButton("add"),exit = new JButton("exit");
//
//    public Cal(){
//        setSize(300,200);
//        setTitle("浮点型计算");
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        JPanel panInput = new JPanel(new GridLayout(4,2));
//        panInput.add(new JLabel("1:"));
//        panInput.add(t1);
//        panInput.add(new JLabel("1:"));
//        panInput.add(t2);
//        panInput.add(new JLabel("1:"));
//        panInput.add(t3);
//
//        panInput.add(add);
//        panInput.add(exit);
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(panInput);
//    }
//    public static void main(String[] args) {
//        Cal c = new Cal();
//        c.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if (s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"bunengweikong!");
//            }else{
//                DecimalFormat decimalFormat = new DecimalFormat("#.00");
//                Double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
//                t3.setText(decimalFormat.format(sum));
//            }
//        }else if (e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}
//public class Cal extends JFrame implements ActionListener {
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 = new JTextField();
//    JButton add = new JButton("add"),exit = new JButton("exit");
//    public Cal(){
//        setLocationRelativeTo(null);
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setTitle("浮点型计算");
//        setSize(300,200);
//
//        JPanel panadd = new JPanel(new GridLayout(4,2));
//        panadd.add(new JLabel("1:"));
//        panadd.add(t1);
//        panadd.add(new JLabel("2:"));
//        panadd.add(t2);
//        panadd.add(new JLabel("result:"));
//        panadd.add(t3);
//
//        panadd.add(add);
//        panadd.add(exit);
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(panadd);
//    }
//    public static void main(String[] args) {
//        Cal c = new Cal();
//        c.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if (s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"bunengweikong!");
//            }else {
//                DecimalFormat df = new DecimalFormat("#.00");
//                Double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
//                t3.setText(df.format(sum));
//            }
//        }else if(e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}
//public class sql extends JFrame implements ActionListener{
//    JTextField id = new JTextField(),name = new JTextField(),major = new JTextField(),date = new JTextField();
//    private final String URL = "jdbc:mysql://localhost:3306/exam",USER = "root",PASS = "";
//
//    public sql(){
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//        setTitle("学生信息管理系统");
//        setSize(300,200);
//
//        JButton binsert = new JButton("insert");
//        JButton bdelete = new JButton("delete");
//        JButton bupdate = new JButton("update");
//        JButton bselect = new JButton("select");
//        binsert.addActionListener(this);
//        bdelete.addActionListener(this);
//        bupdate.addActionListener(this);
//        bselect.addActionListener(this);
//
//        JPanel paninput = new JPanel(new GridLayout(4,2));
//        paninput.add(new JLabel("学号"));
//        paninput.add(id);
//        paninput.add(new JLabel("姓名"));
//        paninput.add(name);
//        paninput.add(new JLabel("专业"));
//        paninput.add(major);
//        paninput.add(new JLabel("生日"));
//        paninput.add(date);
//
//        JPanel panbutton = new JPanel();
//        panbutton.add(binsert);
//        panbutton.add(bdelete);
//        panbutton.add(bupdate);
//        panbutton.add(bselect);
//
//        this.setLayout(new BorderLayout());
//        this.add(paninput,BorderLayout.CENTER);
//        this.add(panbutton,BorderLayout.SOUTH);
//    }
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            sql s = new sql();
//            s.setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getActionCommand().equals("查询:")){
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps = cn.prepareStatement("select * from student where id = ?");
//                ps.setString(1,ID);
//                ResultSet rs = ps.executeQuery();
//                if (rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(2));
//                    date.setText(rs.getString(2));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }else if(e.getActionCommand().equals("新增：")){
//            String ID = id.getText();
//            String NAME = id.getText();
//            String MAJOR = id.getText();
//            String DATE = id.getText();
//            if (ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"bunrnweikong");
//            }else {
//                try {
//                    Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                    PreparedStatement ps = cn.prepareStatement("insert into student values(?,?,?,?)");
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(4,DATE);
//                    int i = ps.executeUpdate();
//                    if (i>0){
//                        JOptionPane.showConfirmDialog(this,"success");
//                        id.setText("");
//                        name.setText("");
//                        major.setText("");
//                        date.setText("");
//                    }else {
//                        JOptionPane.showConfirmDialog(this,"cuowu");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//    }
//}
//public class imageinput{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("图片插入");
//        w.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        w.setSize(600,400);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        imagePanel im = new imagePanel();
//        w.add(im);
//        w.setVisible(true);
//    }
//
//}
//class imagePanel extends JPanel{
//    public void paint(Graphics g){
//        super.paint(g);
//        try {
//            BufferedImage image = ImageIO.read(getClass().getResource("1024.jpg"));
//            g.drawImage(image,0,0,600,400,this);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}
//public class bigdipper{
//    public static void main(String[] args) {
//        JFrame w  =new JFrame("北斗七星");
//        w.setSize(600,400);
//        w.setLocationRelativeTo(null);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        bigpanel b = new bigpanel();
//        b.setBackground(Color.BLACK);
//        w.add(b);
//        w.setVisible(true);
//    }
//}
//class bigpanel extends JPanel{
//    private String[] name = {"瑶光", "开阳", "玉衡", "天权", "天玑", "天璇", "天枢"};
//    private int[] ix = {75, 135, 165, 195, 195, 255, 285};
//    private int[] iy = {115, 145, 175, 205, 265, 295, 235};
//    private Color[] color = {Color.BLUE, Color.WHITE, Color.WHITE,
//            Color.WHITE, Color.WHITE, Color.WHITE, Color.RED};
//    public void paint(Graphics g){
//        super.paint(g);
//        for (int i = 0; i < name.length; i++) {
//            g.setColor(color[i]);
//            g.fillOval(ix[i],iy[i],10,10);
//            g.setColor(Color.white);
//            g.drawString(name[i],ix[i]-15,iy[i]-10);
//        }g.setColor(Color.white);
//        for (int i = 0; i < name.length-1; i++) {
//            int cx = ix[i]+5;
//            int cy = iy[i]+5;
//            int nx = ix[i+1]+5;
//            int ny = iy[i+1]+5;
//            g.drawLine(cx,cy,nx,ny);
//        }
//    }
//
//}

//public class b_3{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("输入你体重：");
//        int weight = sc.nextInt();
//        String level,result;
//        if (weight<18){
//            level = "";
//            result = "";
//        }else if(weight<24){
//            level = "";
//            result = "";
//        }else if(weight<28){
//            level = "";
//            result = "";
//        }else if (weight<32){
//            level = "";
//            result = "";
//        }else{
//            level = "";
//            result = "";
//        }
//        System.out.println("zhuangtai:"+level);
//        System.out.println("jiankyi;"+result);
//    }
//}

//public class B_4{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("Ball Game");
//        w.setLocationRelativeTo(null);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setSize(600,400);
//        ballpanel bp = new ballpanel();
//        w.add(bp);
//        Thread thread = new Thread(bp);
//        thread.start();
//        w.setVisible(true);
//    }
//}
//class ballpanel extends JPanel implements Runnable{
//int x = 0;
//int y = 0;
//public void paint(Graphics g){
//    super.paint(g);
//    g.setColor(Color.yellow);
//    g.fillOval(x,y,10,10);
//}
//    @Override
//    public void run() {
//        while (true){
//            y++;
//            if (y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}

//public class B_5 extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//    public B_5(){
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        this.setTitle("月份按钮");
//        this.setSize(300,200);
//
//        JButton b1 = new JButton("yiyue:");
//        JButton b2 = new JButton("yiyue:");
//        JButton b3 = new JButton("yiyue:");
//        JButton b4 = new JButton("yiyue:");
//        JButton b5 = new JButton("yiyue:");
//        JButton b6 = new JButton("yiyue:");
//        JButton b7 = new JButton("yiyue:");
//        JButton b8 = new JButton("yiyue:");
//        JButton b9 = new JButton("yiyue:");
//        JButton b10 = new JButton("yiyue:");
//        JButton b11 = new JButton("yiyue:");
//        JButton b12 = new JButton("yiyue:");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//
//        JPanel panadd = new JPanel(new GridLayout(4,3,5,5));
//        panadd.add(b1);
//        panadd.add(b2);
//        panadd.add(b3);
//        panadd.add(b4);
//        panadd.add(b5);
//        panadd.add(b6);
//        panadd.add(b7);
//        panadd.add(b8);
//        panadd.add(b9);
//        panadd.add(b10);
//        panadd.add(b11);
//        panadd.add(b12);
//
//        this.setLayout(new BorderLayout());
//        this.add(panadd,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//
//    }
//    public static void main(String[] args) {
//        B_5 b = new B_5();
//        b.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(result+" "+content);
//    }
//}
//public class B_6 extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 = new JTextField();
//    JButton add = new JButton("相加"),exit = new JButton("likai:");
//
//    public B_6(){
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        this.setTitle("付定型计算：");
//        this.setSize(300,200);
//
//        JPanel pancal = new JPanel(new GridLayout(4,2));
//        pancal.add(new JLabel("1:"));
//        pancal.add(t1);
//        pancal.add(new JLabel("2:"));
//        pancal.add(t2);
//        pancal.add(new JLabel("3:"));
//        pancal.add(t3);
//
//        pancal.add(add);
//        pancal.add(exit);
//
//        add.addActionListener(this);
//        exit.addActionListener(this);
//
//        add(pancal);
//    }
//
//    public static void main(String[] args) {
//        B_6 b = new B_6();
//        b.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if (s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"bunengweikong");
//            }else {
//                DecimalFormat df = new DecimalFormat("#.00");
//                Double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
//                t3.setText(df.format(sum));
//            }
//        }else if(e.getSource() ==exit){
//            System.exit(0);
//        }
//    }
//

//public class B_7 extends JFrame implements ActionListener{
//    JTextField id = new JTextField();
//    JTextField name = new JTextField();
//    JTextField major = new JTextField();
//    JTextField date= new JTextField();
//    private final String URL = "jdbc:mysql://localhost:3306/exam",USER = "root",PASS = "";
//    public B_7(){
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        this.setTitle("学生信息管理系统");
//        this.setSize(300,200);
//
//        JButton binsert =new JButton("insert");
//        JButton bdelete =new JButton("insert");
//        JButton bupdate =new JButton("insert");
//        JButton bselect =new JButton("insert");
//        binsert.addActionListener(this);
//        bdelete.addActionListener(this);
//        bupdate.addActionListener(this);
//        bselect.addActionListener(this);
//
//        JPanel paninput = new JPanel(new GridLayout(4,2));
//        paninput.add(new JLabel("id:"));
//        paninput.add(id);
//        paninput.add(new JLabel("name:"));
//        paninput.add(name);
//        paninput.add(new JLabel("major:"));
//        paninput.add(major);
//        paninput.add(new JLabel("date:"));
//        paninput.add(date);
//
//        JPanel panbutton = new JPanel();
//        panbutton.add(binsert);
//        panbutton.add(bdelete);
//        panbutton.add(bupdate);
//        panbutton.add(bselect);
//
//        this.setLayout(new BorderLayout());
//        this.add(paninput,BorderLayout.CENTER);
//        this.add(panbutton,BorderLayout.SOUTH);
//    }
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            B_7 b = new B_7();
//            b.setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getActionCommand().equals("查询")){
//            String ID = id.getText();
//            try {
//                Connection cn =DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps =cn.prepareStatement("select * from student where id = ?");
//                ps.setString(1,ID);
//                ResultSet rs = ps.executeQuery();
//                if (rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(2));
//                    date.setText(rs.getString(2));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }else if (e.getActionCommand().equals("增加")){
//            String ID = id.getText();
//            String NAME = name.getText();
//            String MAJOR = major.getText();
//            String DATE = date.getText();
//
//            if (ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"buweiong");
//            }else {
//                try {
//                    Connection cn  =DriverManager.getConnection(URL,USER,PASS);
//                    PreparedStatement ps = cn.prepareStatement("insert into students values (?,?,?,?)");
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(4,DATE);
//                    int i = ps.executeUpdate();
//                    if (i>0){
//                        JOptionPane.showConfirmDialog(this,"chenggog!");
//                        id.setText("");
//                        name.setText("");
//                        major.setText("");
//                        date.setText("");
//                    }else {
//                        JOptionPane.showConfirmDialog(this,"shibao");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//    }
//}

//addtext ：b1-b12,1个textfiled
//Cal :3个jtextfiled，2个按钮add exit
//sql Jtextfield id,name,major,date,  private final string URL USER PASS
//mysql:jdbc://localhost:3306/exam
//com.mysql.jdbc.Driver
//public class B_4{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("Ball Game");
//        w.setSize(600,500);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        ballpan bp = new ballpan();
////        bp.setBackground(Color.black);
//        Thread t = new Thread(bp);
//        w.add(bp);
//        t.start();
//        w.setVisible(true);
//    }
//}
//class ballpan extends JPanel implements Runnable{
//int x =0;
//int y = 0;
//public void paint(Graphics g){
//    super.paint(g);
//    g.setColor(Color.yellow);
//    g.fillOval(x,y,10,10);
//}
//    @Override
//    public void run() {
//        while (true){
//            y++;
//            if (y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}
//public class B_7 extends JFrame implements ActionListener{
//    JTextField id = new JTextField(),name = new JTextField(),major = new JTextField(),date = new JTextField();
//    private final String URL = "jdbc:mysql://localhost:3306/exam",USER = "root",PASS = "";
//    public B_7(){
//        this.setSize(300,200);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//        this.setTitle("学生信息管理系统");
//
//        JButton binsert = new JButton("insert");
//        JButton bupdate = new JButton("insert");
//        JButton bdelete = new JButton("insert");
//        JButton bselect = new JButton("insert");
//        binsert.addActionListener(this);
//        bdelete.addActionListener(this);
//        bupdate.addActionListener(this);
//        bselect.addActionListener(this);
//
//        JPanel paninput= new JPanel(new GridLayout(4,2));
//        paninput.add(new JLabel("学号："));
//        paninput.add(id);
//        paninput.add(new JLabel("2："));
//        paninput.add(name);
//        paninput.add(new JLabel("3："));
//        paninput.add(major);
//        paninput.add(new JLabel("4："));
//        paninput.add(date);
//
//        JButton panbutton = new JButton();
//        panbutton.add(bdelete);
//        panbutton.add(binsert);
//        panbutton.add(bupdate);
//        panbutton.add(bselect);
//
//        this.setLayout(new BorderLayout());
//        this.add(paninput,BorderLayout.CENTER);
//        this.add(panbutton,BorderLayout.SOUTH);
//
//    }
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            B_7 b = new B_7();
//            b.setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getActionCommand().equals("查询：")){
//            String ID = id.getText();
//            try {
//                Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps = cn.prepareStatement("select *from student where id= ?");
//                ps.setString(1,ID);
//                ResultSet rs  =ps.executeQuery();
//                if (rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }else if (e.getActionCommand().equals("增加")){
//            String ID = id.getText();
//            String NAME = name.getText();
//            String MAJOR = major.getText();
//            String DATE = date.getText();
//
//            if (ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"bunengong");
//            }
//            try {
//                Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps =  cn.prepareStatement("insert into student values (?,?,?,?)");
//                ps.setString(1,ID);
//                ps.setString(2,NAME);
//                ps.setString(3,MAJOR);
//                ps.setString(4,DATE);
//                int i = ps.executeUpdate();
//                if (i>0){
//                    JOptionPane.showConfirmDialog(this,"success");
//                    id.setText("");
//                    name.setText("");
//                    major.setText("");
//                    date.setText("");
//                }else{
//                    JOptionPane.showConfirmDialog(this,"fail");
//                }
//            } catch (SQLException ex) {
//                ex.printStackTrace();
//            }
//        }
//    }
//}
//public class B_1{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("图片导入");
//        w.setSize(600,400);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        imagepane im = new imagepane();
//        w.add(im);
//        w.setVisible(true);
//
//    }
//}
//class imagepane extends JPanel{
//public void paint(Graphics g){
//    super.paint(g);
//    try {
//        BufferedImage image = ImageIO.read(getClass().getResource("1024.jpg"));
//        g.drawImage(image,0,0,600,400,this);
//    } catch (IOException e) {
//        e.printStackTrace();
//    }
//}
//}

//public class B_2{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("Big Dipper");
//        w.setSize(600,400);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        panbig panb  = new panbig();
//        panb.setBackground(Color.black);
//        w.add(panb);
//        w.setVisible(true);
//
//
//    }
//}
//class panbig extends JPanel{
//    private String[] name = {"瑶光", "开阳", "玉衡", "天权", "天玑", "天璇", "天枢"};
//    private int[] ix = {75, 135, 165, 195, 195, 255, 285};
//    private int[] iy = {115, 145, 175, 205, 265, 295, 235};
//    private Color[] color = {Color.BLUE, Color.WHITE, Color.WHITE,
//            Color.WHITE, Color.WHITE, Color.WHITE, Color.RED};
//    public void paint(Graphics g){
//        super.paint(g);
//        for (int i = 0; i < name.length; i++) {
//            g.setColor(color[i]);
//            g.fillOval(ix[i],iy[i],10,10);
//            g.setColor(Color.white);
//            g.drawString(name[i],ix[i]-15,iy[i]-10);
//        }g.setColor(Color.white);
//        for (int i = 0; i < name.length - 1; i++) {
//            int cx = ix[i]+5;
//            int cy = iy[i]+5;
//            int nx = ix[i+1]+5;
//            int ny = iy[i+1]+5;
//            g.drawLine(cx,cy,nx,ny);
//        }
//    }
//}

//public class B_3 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("input your weight:");
//        int weight = sc.nextInt();
//        String level,result;
//
//        if (weight<18){
//            level = "";
//            result = "";
//        } else if (weight<24) {
//            level = "";
//            result = "";
//        } else if (weight<28) {
//            level = "";
//            result = "";
//        } else if (weight<32) {
//            level = "";
//            result = "";
//        }else {
//            level = "";
//            result = "";
//        }
//        System.out.println("zhaungtai:"+level);
//        System.out.println("jianyi:"+result);
//    }
//}
//public class B_4{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("BALL GAME");
//        w.setSize(600,500);
//        w.setLocationRelativeTo(null);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        ballpane bp  = new ballpane();
//        w.add(bp);
//        Thread t  = new Thread(bp);
//        t.start();
//        w.setVisible(true);
//    }
//}
//class ballpane extends JPanel implements Runnable{
//    int x = 0;
//    int y = 0;
//    public void paint(Graphics g){
//        super.paint(g);
//        g.setColor(Color.yellow);
//        g.fillOval(x,y,10,10);
//    }
//    @Override
//    public void run() {
//        while (true){
//            y++;
//            if(y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}

//public class B_5 extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField  = new JTextField();
//    public B_5(){
//        setTitle("add text");
//        setSize(300,200);
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        b1 = new JButton("1");
//        b2 = new JButton("1");
//        b3 = new JButton("1");
//        b4 = new JButton("1");
//        b5 = new JButton("1");
//        b6 = new JButton("1");
//        b7 = new JButton("1");
//        b8 = new JButton("1");
//        b9 = new JButton("1");
//        b10 = new JButton("1");
//        b11 = new JButton("1");
//        b12= new JButton("1");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//
//        JPanel panadd = new JPanel(new GridLayout(4,3,5,5));
//        panadd.add(b1);
//        panadd.add(b2);
//        panadd.add(b3);
//        panadd.add(b4);
//        panadd.add(b5);
//        panadd.add(b6);
//        panadd.add(b7);
//        panadd.add(b8);
//        panadd.add(b9);
//        panadd.add(b10);
//        panadd.add(b11);
//        panadd.add(b12);
//
//        this.setLayout(new BorderLayout());
//        this.add(panadd,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//    }
//    public static void main(String[] args) {
//        B_5 ad = new B_5();
//        ad.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result= e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(result+" "+content);
//    }
//}

//public class B_6 extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 = new JTextField();
//    JButton add = new JButton("add"),exit = new JButton("exit");
//
//    public B_6(){
//        setTitle("浮点型计算");
//        setSize(300,200);
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        JPanel panCal = new JPanel(new GridLayout(4,2));
//        panCal.add(new JLabel("第一个数："));
//        panCal.add(t1);
//        panCal.add(new JLabel("第二个数："));
//        panCal.add(t2);
//        panCal.add(new JLabel("相加结果："));
//        panCal.add(t3);
//
//        panCal.add(add);
//        panCal.add(exit);
//
//        add.addActionListener(this);
//        exit.addActionListener(this);
//        add(panCal);
//    }
//
//    public static void main(String[] args) {
//        B_6 b = new B_6();
//        b.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if (s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"cuowu");
//            }else {
//                Double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
//                DecimalFormat df = new DecimalFormat("#.00");
//                t3.setText(df.format(sum));
//            }
//        }else if (e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}

//public class B_7 extends JFrame implements ActionListener{
//    JTextField id = new JTextField(),name = new JTextField(),major = new JTextField(),date = new JTextField();
//    private final String
//            URL = "jdbc:mysql://localhost:3306/exam",
//            USER = "root",
//            PASS = "";
//
//    public B_7(){
//        setTitle("学生信息管理系统");
//        setSize(300,200);
//        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        JButton binsert = new JButton("zenjia:");
//        JButton bdelete = new JButton("zenjia:");
//        JButton bupdate = new JButton("zenjia:");
//        JButton bselect = new JButton("zenjia:");
//        binsert.addActionListener(this);
//        bdelete.addActionListener(this);
//        bupdate.addActionListener(this);
//        bselect.addActionListener(this);
//
//
//        JPanel paninput = new JPanel(new GridLayout(4,2));
//        paninput.add(new JLabel("id:"));
//        paninput.add(id);
//        paninput.add(new JLabel("name:"));
//        paninput.add(name);
//        paninput.add(new JLabel("major:"));
//        paninput.add(major);
//        paninput.add(new JLabel("dete:"));
//        paninput.add(date);
//
//        JPanel panbutton = new JPanel();
//        panbutton.add(binsert);
//        panbutton.add(bdelete);
//        panbutton.add(bupdate);
//        panbutton.add(bselect);
//
//        this.setLayout(new BorderLayout());
//        this.add(paninput,BorderLayout.CENTER);
//        this.add(panbutton,BorderLayout.SOUTH);
//    }
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            B_7 b = new B_7();
//            b.setVisible(true);
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getActionCommand().equals("查询：")){
//            String ID  = id.getText();
//            try {
//                Connection cn =DriverManager.getConnection(URL,USER,PASS);
//                PreparedStatement ps = cn.prepareStatement("select *from student where id = ?");
//                ps.setString(1,ID);
//                ResultSet rs  =ps.executeQuery();
//                if (rs.next()){
//                    name.setText(rs.getString(2));
//                    major.setText(rs.getString(3));
//                    date.setText(rs.getString(4));
//                }
//            } catch (SQLException ex) {
//                throw new RuntimeException(ex);
//            }
//        }else if (e.getActionCommand().equals("新增：")){
//            String ID = id.getText();
//            String NAME = id.getText();
//            String MAJOR= id.getText();
//            String DATE = id.getText();
//            if (NAME.isEmpty()||ID.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
//                JOptionPane.showConfirmDialog(this,"不能为空");
//            }else {
//                try {
//                    Connection cn = DriverManager.getConnection(URL,USER,PASS);
//                    PreparedStatement ps =cn.prepareStatement("select into student values(?,?,?,?)");
//                    ps.setString(1,ID);
//                    ps.setString(2,NAME);
//                    ps.setString(3,MAJOR);
//                    ps.setString(4,DATE);
//
//                    int i = ps.executeUpdate();
//                    if (i>0){
//                        JOptionPane.showMessageDialog(this,"success");
//                        id.setText("");
//                        name.setText("");
//                        major.setText("");
//                        date.setText("");
//                    }else {
//                        JOptionPane.showMessageDialog(this,"失败");
//                    }
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//        }
//    }
//}


//public class B_4{
//    public static void main(String[] args) {
//        JFrame w = new JFrame("BALL GAME");
//        w.setSize(600,500);
//        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        w.setLocationRelativeTo(null);
//        ballpan bp = new ballpan();
//        w.add(bp);
//        Thread t = new Thread(bp);
//        t.start();
//        w.setVisible(true);
//    }
//}
//class ballpan extends JPanel implements Runnable{
//int x = 0,y = 0;
//public void paint(Graphics g){
//    super.paint(g);
//    g.setColor(Color.yellow);
//    g.fillOval(x,y,10,10);
//}
//
//    @Override
//    public void run() {
//        while (true){
//            y++;
//            if (y>540){
//                y = 0;
//            }
//            try {
//                Thread.sleep(10);
//            } catch (InterruptedException ex) {
//                ex.printStackTrace();
//            }
//            repaint();
//        }
//    }
//}

//public class B_5 extends JFrame implements ActionListener{
//    JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;
//    JTextField textField = new JTextField();
//    public B_5(){
//        this.setTitle("yuefenanniu");
//        this.setSize(300,200);
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//
//        JButton b1 = new JButton("1");
//        JButton b2 = new JButton("2");
//        JButton b3 = new JButton("3");
//        JButton b4 = new JButton("4");
//        JButton b5 = new JButton("5");
//        JButton b6 = new JButton("6");
//        JButton b7 = new JButton("7");
//        JButton b8 = new JButton("8");
//        JButton b9 = new JButton("1");
//        JButton b10 = new JButton("1");
//        JButton b11 = new JButton("1");
//        JButton b12 = new JButton("1");
//        b1.addActionListener(this);
//        b2.addActionListener(this);
//        b3.addActionListener(this);
//        b4.addActionListener(this);
//        b5.addActionListener(this);
//        b6.addActionListener(this);
//        b7.addActionListener(this);
//        b8.addActionListener(this);
//        b9.addActionListener(this);
//        b10.addActionListener(this);
//        b11.addActionListener(this);
//        b12.addActionListener(this);
//
//
//        JPanel panadd = new JPanel(new GridLayout(4,3,5,5));
//        panadd.add(b1);
//        panadd.add(b2);
//        panadd.add(b3);
//        panadd.add(b4);
//        panadd.add(b5);
//        panadd.add(b6);
//        panadd.add(b7);
//        panadd.add(b8);
//        panadd.add(b9);
//        panadd.add(b10);
//        panadd.add(b11);
//        panadd.add(b12);
//
//        this.setLayout(new BorderLayout());
//        this.add(panadd,BorderLayout.CENTER);
//        this.add(textField,BorderLayout.SOUTH);
//
//    }
//
//    public static void main(String[] args) {
//        B_5 b = new B_5();
//        b.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String result = e.getActionCommand();
//        String content = textField.getText();
//        textField.setText(content+" "+result);
//    }
//}

//public class B_6 extends JFrame implements ActionListener{
//    JTextField t1 = new JTextField(),t2 = new JTextField(),t3 = new JTextField();
//    JButton add  =new JButton("add"),exit= new JButton("exit");
//    public B_6(){
//        this.setSize(300,200);
//        this.setTitle("浮点型计算");
//        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        this.setLocationRelativeTo(null);
//
//        JPanel pancal  = new JPanel(new GridLayout(4,2));
//        pancal.add(new JLabel("第一个数:"));
//        pancal.add(t1);
//        pancal.add(new JLabel("第er个数:"));
//        pancal.add(t2);
//        pancal.add(new JLabel("result:"));
//        pancal.add(t3);
//
//        pancal.add(add);
//        pancal.add(exit);
//
//        add.addActionListener(this);
//        exit.addActionListener(this);
//
//        add(pancal);
//    }
//
//    public static void main(String[] args) {
//        B_6 b =new B_6();
//        b.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource()==add){
//            String s1 = t1.getText(),s2 = t2.getText();
//            if (s1.isEmpty()||s2.isEmpty()){
//                JOptionPane.showMessageDialog(this,"不为空");
//            }else {
//                DecimalFormat df = new DecimalFormat("#.00");
//                Double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
//                t3.setText(df.format(sum));
//            }
//        }else if (e.getSource()==exit){
//            System.exit(0);
//        }
//    }
//}
public class B_7 extends JFrame implements ActionListener{
    JTextField id = new JTextField(),name = new JTextField(),major = new JTextField(),date = new JTextField();
    private  final String URL= "jdbc:mysql://localhost:3306/exam",USER = "root",PASS = "";

    public B_7(){
        this.setTitle("学生信息管理系统");
        this.setSize(300,200);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        JButton binsert = new JButton("");
        JButton bdelete = new JButton("");
        JButton bupdate = new JButton("");
        JButton bselect = new JButton("");
        binsert.addActionListener(this);
        bdelete.addActionListener(this);
        bupdate.addActionListener(this);
        bselect.addActionListener(this);

        JPanel paninput =  new JPanel(new GridLayout(4,2));
        paninput.add(new JLabel("id:"));
        paninput.add(id);
        paninput.add(new JLabel("name:"));
        paninput.add(name);
        paninput.add(new JLabel("major:"));
        paninput.add(major);
        paninput.add(new JLabel("date:"));
        paninput.add(date);

        JPanel panbutoon = new JPanel();
        panbutoon.add(binsert);
        panbutoon.add(bdelete);
        panbutoon.add(bupdate);
        panbutoon.add(bselect);

        this.setLayout(new BorderLayout());
        this.add(paninput,BorderLayout.CENTER);
        this.add(panbutoon,BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            B_7 b = new B_7();
            b.setVisible(true);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("查询：")){
            String ID =id.getText();
            try {
                Connection cn   =DriverManager.getConnection(URL,USER,PASS);
                PreparedStatement ps = cn.prepareStatement("select *from student where id = ?");
                ps.setString(1,ID);
                ResultSet rs  =ps.executeQuery();
                if (rs.next()){
                    name.setText(rs.getString(2));
                    major.setText(rs.getString(2));
                    date.setText(rs.getString(2));
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }if (e.getActionCommand().equals("新增：")){
            String ID = id.getText();
            String NAME = name.getText();
            String MAJOR = major.getText();
            String DATE = date.getText();
            if (ID.isEmpty()||NAME.isEmpty()||MAJOR.isEmpty()||DATE.isEmpty()){
                JOptionPane.showConfirmDialog(this,"buweikohn");
            }else {
                try {
                    Connection cn = DriverManager.getConnection(URL,USER,PASS);
                    PreparedStatement ps = cn.prepareStatement("insert into student values(?,?,?,?)");
                    ps.setString(1,ID);
                    ps.setString(2,NAME);
                    ps.setString(3,MAJOR);
                    ps.setString(4,DATE);
                    int i = ps.executeUpdate();
                    if (i>0){
                        JOptionPane.showConfirmDialog(this,"Success");
                        id.setText("");
                        name.setText("");
                        major.setText("");
                        date.setText("");
                    }else {
                        JOptionPane.showConfirmDialog(this,"fail");
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }
}
