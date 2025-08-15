import javax.swing.*;
import java.awt.GridLayout;
import java.awt.event.*;

public class SecondSwingApp {
    public static void createAAandShowGUI(){
        JFrame mainFrame = new JFrame("Swing Example");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(400, 400);
        mainFrame.setLayout(new GridLayout(2, 1));

        JLabel toplabel = new JLabel("", JLabel.CENTER);
        toplabel.setText("Hello Swing World!");
        mainFrame.add(toplabel);

        JButton okButton = new JButton("OK");
        okButton.addActionListener(new ButtonClickListener());
        mainFrame.add(okButton);

        mainFrame.setVisible(true);
    }
    private static class ButtonClickListener implements ActionListener{
        public void actionPerformed(ActionEvent e){
            System.out.println("Ok button clicked haha");
        }
    }
    public static void main(String[] args){
        createAAandShowGUI();
    }
}
