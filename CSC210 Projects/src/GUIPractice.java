import javax.swing.*;
import java.awt.*;

public class GUIPractice
{
    private static void createAndShowGui() {
        JFrame mainFrame = new JFrame("Swing Example");
        mainFrame.setLayout(new GridLayout(3, 3));
        mainFrame.setSize(400, 100);

        JLabel headerLabel = new JLabel("", JLabel.CENTER);
        headerLabel.setText("Hello Swing World");
        mainFrame.add(headerLabel); // got to .add
        JButton okButton = new JButton("OK haha");
        mainFrame.add(okButton);
        JButton newhahabuttone = new JButton("New haha");
        mainFrame.add(newhahabuttone);
        mainFrame.setVisible(true); // gotta set visible aghhhh
    }

    public static void main(String[] args){
    createAndShowGui();
    }
}

