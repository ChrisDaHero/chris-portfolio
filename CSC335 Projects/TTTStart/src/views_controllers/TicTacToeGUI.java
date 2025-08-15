package views_controllers;

/**
 * Play TicTacToe the computer that can have different AIs to beat you. 
 * Select the Options menus to begin a new game, switch strategies for 
 * the computer player (BOT or AI), and to switch between the two views.
 * 
 * This class represents an event-driven program with a graphical user 
 * interface as a controller between the view and the model. It has 
 * event handlers to mediate between the view and the model.
 * 
 * This controller employs the Observer design pattern that updates two 
 * views every time the state of the Tic Tac Toe game changes:
 * 
 *  1) whenever you make a move by clicking a button or an area of either view
 *  2) whenever the computer AI makes a move
 *  3) whenever there is a win or a tie
 *    
 * You can also select two different strategies to play against from the menus
 * 
 * @author Rick Mercer and Chris Pena
 */
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import model.IntermediateAI;
import model.OurObserver;
import model.RandomAI;
import model.TicTacToeGame;

public class TicTacToeGUI extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	private TicTacToeGame theGame;
	EventHandler<ActionEvent> menuHandler = new menuHandler();
	private OurObserver currentView;
	private OurObserver textAreaView;
	private OurObserver buttonView;
	private OurObserver drawingView;
	private MenuBar menuBar = new MenuBar();

	private BorderPane window;
	public static final int width = 254;
	public static final int height = 360;

	public void start(Stage stage) {
		stage.setTitle("Tic Tac Toe");
		window = new BorderPane();
		Scene scene = new Scene(window, width, height);
		initializeGameForTheFirstTime();

		textAreaView = new TextAreaView(theGame);
		buttonView = new ButtonView(theGame);
		drawingView = new DrawingView(theGame);
		theGame.addObserver(drawingView);
		theGame.addObserver(buttonView);
		theGame.addObserver(textAreaView);

		setViewTo(textAreaView);
		stage.setScene(scene);
		menu();
		stage.show();
	}

	/**
	 * Set the game to the default of an empty board and the random AI.
	 */
	public void initializeGameForTheFirstTime() {
		theGame = new TicTacToeGame();
		// This event driven program will always have
		// a computer player who takes the second turn
		theGame.setComputerPlayerStrategy(new RandomAI());
	}

	public void menu() {
		MenuItem textView = new MenuItem("textView");
		MenuItem buttonView = new MenuItem("buttonView");
		MenuItem drawingView = new MenuItem("drawingView");
		Menu allViews = new Menu("Views");
		allViews.getItems().addAll(textView, buttonView, drawingView);
		textView.setOnAction(menuHandler);
		buttonView.setOnAction(menuHandler);
		drawingView.setOnAction(menuHandler);

		MenuItem RandomAI = new MenuItem("RandomAI");
		MenuItem IntermediateAI = new MenuItem("IntermediateAI");
		Menu Strategies = new Menu("Strategies");
		Strategies.getItems().addAll(RandomAI, IntermediateAI);
		RandomAI.setOnAction(menuHandler);
		IntermediateAI.setOnAction(menuHandler);

		MenuItem newGame = new MenuItem("New Game");
		newGame.setOnAction(menuHandler);

		Menu options = new Menu("Options");

		options.getItems().addAll(newGame, Strategies, allViews);
		menuBar.getMenus().addAll(options);
		window.setTop(menuBar);

	}

	private void setViewTo(OurObserver newView) {
		window.setCenter(null);
		currentView = newView;
		window.setCenter((Node) currentView);
	}

	private class menuHandler implements EventHandler<ActionEvent> {

		@Override
		public void handle(ActionEvent menuaction) {
			String coolOption = ((MenuItem) menuaction.getSource()).getText();
			if (coolOption == "New Game") {
				theGame.startNewGame();

			}

			else if (coolOption == "RandomAI") {
				theGame.setComputerPlayerStrategy(new RandomAI());
				theGame.startNewGame();

			}

			else if (coolOption == "IntermediateAI") {
				theGame.setComputerPlayerStrategy(new IntermediateAI());
				theGame.startNewGame();

			}

			else if (coolOption == "textView") {
				setViewTo(textAreaView);

			}

			else if (coolOption == "buttonView") {
				setViewTo(buttonView);
			}

			else if (coolOption == "drawingView") {
				setViewTo(drawingView);
			}

		}

	}

}