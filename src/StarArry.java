import java.awt.*;
class StarArryPanel extends Panel{
    int[] arrayx = new int[300];
    int[]arrayy = new int[300];
    StarArryPanel(){
        for (int i = 0; i < 300; i++) {
            arrayx[i]= (int)(Math.random()*1440);
            arrayy[i] = (int) (Math.random()*900);
        }
    }
    public void paint(Graphics g){
        for (int i = 0; i < 300; i++) {
            g.setColor(Color.white);
            g.drawString("*",arrayx[i],arrayy[i]);
        }
    }
}
public class StarArry {
    public static void main(String[] args) {
        Frame frame = new Frame();
        frame.setSize(1440,900);
        frame.setBackground(Color.black);
        StarArryPanel sap = new StarArryPanel();
        frame.add(sap);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
