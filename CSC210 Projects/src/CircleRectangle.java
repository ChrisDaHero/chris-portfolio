import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;
public class CircleRectangle {
    public static HashMap<String, ArrayList<Double>> housePrices = new HashMap<>();
    public static ArrayList<Double[]> points = new ArrayList<>();

    public static void main(String[] args) throws java.io.IOException {
        createAndShowGUI();
    }

    public static void createAndShowGUI() {
        JFrame mainFrame = new JFrame("Home Price Distribution");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(400, 400);

        JPanel mainPanel = new JPanel();
        mainPanel.setLocation(0, 300);
        mainPanel.setSize(400, 100);

        JLabel filelabel = new JLabel("File:");
        mainPanel.add(filelabel);

        JTextField filefield = new JTextField("houses.csv");
        mainPanel.add(filefield);

        JLabel pricelabel = new JLabel("Price:");
        mainPanel.add(pricelabel);

        JTextField pricefield = new JTextField("");
        mainPanel.add(pricefield);

        pricefield.setColumns(10);

        JPanel graphicsPanel = new GPanel();
        graphicsPanel.setSize(400, 300);
        graphicsPanel.setLocation(0, 0);
        graphicsPanel.setBorder(BorderFactory.createLineBorder(Color.black));

        JButton plotButton = new JButton("Plot");
        mainPanel.add(plotButton);
        plotButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String file = filefield.getText();
                String money = pricefield.getText();
                if (!file.isEmpty() && !money.isEmpty()) {
                    try {
                        getHouses(file, Double.valueOf(money));
                        graphicsPanel.repaint();
                    } catch (NumberFormatException ex) {
                        System.out.println("A number format exception occured");
                    }
                }
                else {
                    System.out.println("Empty field detected!");
                }
            }
        });

        JPanel widgetsPanel = new JPanel();
        widgetsPanel.setSize(200, 200);

        mainPanel.add(widgetsPanel);
        mainFrame.getContentPane().add(BorderLayout.SOUTH, mainPanel);
        mainFrame.add(graphicsPanel);
        mainFrame.setVisible(true);
    }

    public static void getHouses(String fn, Double price) {
        try {
            Scanner epicfile = new Scanner(new File(fn));
            epicfile.nextLine();
            points.clear();
            while (epicfile.hasNextLine()) {
                String[] splitfile = epicfile.nextLine().split(",");
                housePrices.put(splitfile[0], new ArrayList<>());
                crucialinfo(splitfile);
            }
            epicfile.close();
        } catch (java.io.IOException ex) {
            System.out.println("File not found. Try Again");
        }
        try {
            PrintWriter outputFile = new PrintWriter("cheaphouses.txt");
            for (String address : housePrices.keySet()) {
                if (housePrices.get(address).get(0) < price) {
                    Double[] latlng = new Double[2];
                    latlng[0] = housePrices.get(address).get(1); // this is the latitude
                    latlng[1] = housePrices.get(address).get(2); // this is the longitude
                    points.add(latlng);
                    outputFile.print(address + "," + housePrices.get(address).get(0));
                }
                outputFile.close();
            }
        } catch (java.io.IOException ex) {
            System.out.println("Error occured please try again...");
        }
    }

    public static void crucialinfo(String[] data) {
        for (int spot = 0; spot < 3; spot++) {
            housePrices.get(data[0]).add(Double.valueOf(data[spot + 9]));
        }
    }

    private static class GPanel extends JPanel {

        public void paintComponent(Graphics g) {
            int width = getSize().width;
            int height = getSize().height;
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, width, height);
            Double maxlat = -999999.0;
            Double maxlong = -999999.0;
            Double minlat = 999999.0;
            Double minlong = 999999.0;
            for (Double[] maxmin: points){
                if (maxlat < maxmin[0]){
                    maxlat = maxmin[0];
                }
                if (minlat > maxmin[0]){
                    minlat = maxmin[0];
                }
                if (maxlong < maxmin[1]){
                    maxlong = maxmin[1];
                }
                if (minlong > maxmin[1]){
                    minlong = maxmin[1];
                }
            }
            g.setColor(Color.black);
            for (Double[] point : points) {
                double thelong = ((point[1] - minlong) / (maxlong - minlong)) * 300;
                double thelat = ((point[0] - maxlat) / (minlat - maxlat)) * 280;
                int xval = Math.abs((int) Math.round(thelong));
                int yval = (int) Math.round(thelat);
                g.setColor(Color.BLACK);
                g.fillOval(xval, yval, 5, 5);

            }
        }
    }
}

