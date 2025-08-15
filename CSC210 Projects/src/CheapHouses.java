/**
 * Chris Peña 02/09/23
 * Project #2 CheapHouses
 */


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;
public class CheapHouses {
    public static HashMap<String, ArrayList<Double>> housePrices = new HashMap<>();
    public static ArrayList<Double[]> points = new ArrayList<>();

    public static void main(String[] args) throws java.io.IOException {
        createAndShowGUI();
    }

    /**
     * This method creates all the necessary GUI pieces like a main panel, widget panel,
     * file and price labels along with the action listener method for a button and
     * a graphics panel which will then set visible the GUI.
     */
    public static void createAndShowGUI() {
        JFrame mainFrame = new JFrame("Home Price Distribution");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(400, 400);
        // the above initializes the main panel and sets the close operation and size

        JPanel mainPanel = new JPanel();
        mainPanel.setLocation(0, 300);
        mainPanel.setSize(400, 100);
        // above initializes panel the sets location and size of it

        JLabel filelabel = new JLabel("File:");
        mainPanel.add(filelabel);
        // above initializes file label then adds it to the GUI

        JTextField filefield = new JTextField("houses.csv");
        mainPanel.add(filefield);
        // above initalizes and adds a file field along with string in the text field

        JLabel pricelabel = new JLabel("Price:");
        mainPanel.add(pricelabel);
        // above initializes price label and addss it to the main panel

        JTextField pricefield = new JTextField("");
        mainPanel.add(pricefield);
        pricefield.setColumns(10);
        // above initializes the pricefield  and adds it to the main panel while
        // setting the columns to 10

        JPanel graphicsPanel = new GPanel();
        graphicsPanel.setSize(400, 300);
        graphicsPanel.setLocation(0, 0);
        graphicsPanel.setBorder(BorderFactory.createLineBorder(Color.black));
        // above initializes to the graphics panel while setting its size, location and border

        JButton plotButton = new JButton("Plot");
        mainPanel.add(plotButton);
        // above initializes button then adds it to the main panel then adds an action
        // listener which will try and catch certain exceptions

        plotButton.addActionListener(new ActionListener() {
            /**
             * actionPerformed makes sure to try and catch if the file field or money field
             * is empty or if the number format is has a number format exception!
             *
             * @param e the event to be processed
             */
            public void actionPerformed(ActionEvent e) {
                String file = filefield.getText();
                String money = pricefield.getText();
                if (!file.isEmpty() && !money.isEmpty()) {
                    try {
                        getHouses(file, Double.valueOf(money));
                        // the above method is triggered by the try catch!
                        graphicsPanel.repaint(); // re rendering component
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
        // above creates widgets panel and sets its size

        // finally the widgets panel, graphics panel will be added and set visible
        mainPanel.add(widgetsPanel);
        mainFrame.getContentPane().add(BorderLayout.SOUTH, mainPanel);
        mainFrame.add(graphicsPanel);
        mainFrame.setVisible(true);
    }

    /**
     * This method will make sure to perform two try and catch's which will create a scanner and read
     * the "fn" file line by line while being split and "put" into the housePrices map and secondly
     * will "try" and create an output file in which lat and long will be added to ArrayList along with an
     * outputfile. In both casess the outputFile will be closed and a catch will be executed if an
     * IOException occurs
     *
     * @param fn This parameter is the file name which will be used throughout the method
     * @param price this parameter is the price which will be used as a Double which will be used in the method
     */
    public static void getHouses(String fn, Double price) {
        try {
            Scanner epicfile = new Scanner(new File(fn));
            epicfile.nextLine();
            points.clear(); // makes sure to clear for each consecutive search
            while (epicfile.hasNextLine()) {
                String[] splitfile = epicfile.nextLine().split(",");
                housePrices.put(splitfile[0], new ArrayList<>());
                crucialinfo(splitfile); // the method crucial info is used here to add data into housePrices
            }
            epicfile.close();
        } catch (java.io.IOException ex) {
            System.out.println("File not found. Try Again");
        }
        try {
            PrintWriter outputFile = new PrintWriter("cheaphouses.txt");
            for (String address : housePrices.keySet()) {
                if (housePrices.get(address).get(0) < price) {
                    Double[] latlng = new Double[2]; // latlng is the latitute and longitude key-pair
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

    /**
     * This method holds the loop which gets data from housePrices in use in "getHouses"
     *
     * @param data this parameter is the data which will be looped 3 times to get the needed data
     *             which will be used in "getHouses"
     */
    public static void crucialinfo(String[] data) {
        for (int spot = 0; spot < 3; spot++) {
            housePrices.get(data[0]).add(Double.valueOf(data[spot + 9]));
        }
    }

    private static class GPanel extends JPanel {

        /**
         * This parameter involves all the important paint components which will be used in the
         * graphics panel. It will create a width and height and set the color of the GPanel to
         * white. Then the method will initialize a minimum and maximum for latitude and longitude.
         * A for loop will then create a min and max of both based off of the data found in "points".
         * Then the method set the color of the points to black and a loop will create the longitude
         * and latitude using a formula. Finally, the method will fill the oval with the required
         * size and color.
         *
         * @param g the <code>Graphics</code> object to protect
         */
        public void paintComponent(Graphics g) {
            int width = getSize().width;
            int height = getSize().height;
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, width, height);
            Double maxlat = -999999.0;
            Double maxlong = -999999.0;
            Double minlat = 999999.0;
            Double minlong = 999999.0;
            for (Double[] maxmin: points){ // will gather the max and min based off data in points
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


