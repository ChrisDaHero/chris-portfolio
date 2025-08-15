package views_controllers;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import model.OurObserver;
import model.TicTacToeGame;

/**
 * This is the drawing view of Tic Tac Toe!
 * 
 * @author Chris Pena
 */

public class DrawingView extends BorderPane implements OurObserver {

    private TicTacToeGame theGame;
    private Canvas canvas;
    private GraphicsContext gc;
    private Label statusBar;
    private Image xImage;
    private Image oImage;
    

    public DrawingView(TicTacToeGame theModel) {
        theGame = theModel;
        initializePanel();
        theGame.addObserver(this); 
    }

    private void initializePanel() {
    	
    	statusBar = new Label("          Click a square to make a move");
        statusBar.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        statusBar.setTextAlignment(TextAlignment.CENTER);
    	
        canvas = new Canvas(300, 300);
        gc = canvas.getGraphicsContext2D();

        xImage = loadImage("file:images/x.png"); 
        oImage = loadImage("file:images/o.png"); 

        VBox vbox = new VBox();
        vbox.getChildren().addAll(canvas, statusBar);
        vbox.setSpacing(10);

        setCenter(vbox);

        canvas.setOnMousePressed(event -> handleMousePress(event));
        drawBoard(gc);
    }
    
    private Image loadImage(String thePath)
    {
    	try {
    		Image image = new Image(thePath);
    		return image;
    	}
    	catch (Exception e)
    	{
    		System.err.println("Error loading image: " + thePath);
    		e.printStackTrace();
    		return null;
    	}
    	
    }

    private void handleMousePress(MouseEvent event) {
        if (theGame.stillRunning()) {
            double mouseX = event.getSceneX();
            double mouseY = event.getSceneY();

            int row = (int) (mouseY / 100); 
            int col = (int) (mouseX / 100); 

            if (theGame.available(row, col)) {  // if spot is available make the move
                theGame.humanMove(row, col, false); 
            }
            
        }
    }

    @Override
    public void update(Object theObserved) {
        drawBoard(gc); // redraw the board
        
        char[][] board = theGame.getTicTacToeBoard();
        for (int coolrow = 0; coolrow < board.length; coolrow++) {
            for (int coolcol = 0; coolcol < board[coolrow].length; coolcol++) {
                double xPos = coolcol * 5 + 25; 
                double yPos = coolrow * 5 + 25; 
               

                if (board[coolrow][coolcol] == 'X') {
                	gc.drawImage(xImage, xPos, yPos); // draw the image!
              
                } else if (board[coolrow][coolcol] == 'O') {
                	gc.drawImage(oImage, xPos, yPos); // draw the image!
               
                }
            }
        }

        if (theGame.stillRunning()) {
            statusBar.setText("          Click a square to make a move");
        } else if (theGame.didWin('X')) {
            statusBar.setText("                              X wins!");
        } else if (theGame.didWin('O')) {
            statusBar.setText("                              O wins!");
        } else {
            statusBar.setText("                              It's a tie!");
        }
    }

    private void drawBoard(GraphicsContext gc) {
        gc.clearRect(0, 0, canvas.getWidth() - 1, canvas.getHeight() - 1); // clears old drawing

        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);
        
        
   
        double gridWidth = (canvas.getWidth() - 2 * 5) / 3; // creates a width to more or less fit on screen
        double gridHeight = (canvas.getHeight() - 2 * 5) / 3; // creates a height to more or less fit on screen
        
        
        
        gc.strokeLine(5 + gridWidth, 5, 5 + gridWidth, canvas.getHeight() - 5); 
        gc.strokeLine(5 + 2 * gridWidth, 5, 5 + 2 * gridWidth, canvas.getHeight() - 5);

        
        gc.strokeLine(5, 5 + gridHeight, canvas.getWidth() - 5, 5 + gridHeight);
        gc.strokeLine(5, 5 + 2 * gridHeight, canvas.getWidth() - 5, 5 + 2 * gridHeight);

        
        gc.strokeRect(5, 5, canvas.getWidth() - 2 * 5, canvas.getHeight() - 2 * 5);
    }
}
		
   
    
  
