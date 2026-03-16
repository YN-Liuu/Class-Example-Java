import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EXjianting {
    public static void main(String[] args) {
        new ButtonPress();
    }
}
class ButtonPress implements ActionListener{
    Frame frame = new Frame();
    Button button = new Button("按一下");
    public ButtonPress()
    {
        frame.setSize(300,200);
        frame.setBackground(Color.CYAN);
        frame.setLayout(new FlowLayout());
        frame.add(button);
        button.addActionListener(this);
        frame.setVisible(true);
    }    public void actionPerformed(ActionEvent e) {

    }
}