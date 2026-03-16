package VolumeB;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

//1.创建标题为“图片导入”的窗体，窗体大小设置为600x400。
public class ImageInput {
    public static void main(String[] args) {
        JFrame w = new JFrame();
        w.setSize(600,400);
        w.setTitle("图片导入");
        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        w.setLocationRelativeTo(null);
        ImagePanel ip = new ImagePanel();
        w.add(ip);
        w.setVisible(true);
    }
}

class ImagePanel extends JPanel{
    public void paint(Graphics g){
        try {
            BufferedImage image = ImageIO.read(getClass().getResource("1024.jpg"));
            g.drawImage(image,0,0,600,400,this);
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
