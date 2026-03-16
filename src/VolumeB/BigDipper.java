package VolumeB;

import javax.swing.*;
import java.awt.*;

public class BigDipper {
    public static void main(String[] args) {
        JFrame w = new JFrame("北斗七星");
        w.setSize(600, 400);
        w.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        BigDipperPanel bdp = new BigDipperPanel();
        bdp.setBackground(Color.BLACK);
        w.add(bdp);
        w.setVisible(true);
    }
}
class BigDipperPanel extends JPanel {
    private String[] Names = {"瑶光", "开阳", "玉衡", "天权", "天玑", "天璇", "天枢"};
    private int[] iX = {75, 135, 165, 195, 195, 255, 285};
    private int[] iY = {115, 145, 175, 205, 265, 295, 235};
    private Color[] starColors = {Color.BLUE, Color.WHITE, Color.WHITE,
            Color.WHITE, Color.WHITE, Color.WHITE, Color.RED};
    public void paint(Graphics g) {
        super.paint(g);
        for (int i = 0; i < Names.length; i++) {
            g.setColor(starColors[i]);
            g.fillOval(iX[i], iY[i], 10, 10);
            g.setColor(Color.WHITE);
            g.drawString(Names[i], iX[i] - 15, iY[i] - 10);
        }
        g.setColor(Color.WHITE);
        for (int i = 0; i < Names.length - 1; i++) {
            int cX = iX[i] + 5;
            int cY = iY[i] + 5;
            int nX = iX[i+1] + 5;
            int nY = iY[i+1] + 5;
            g.drawLine(cX, cY, nX, nY);
        }
    }
}