package controller_view;

import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.BlackJackGame;
import model.Card;
import model.Player;
import model.Rank;
import model.Suit;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import ArtificialIntelligence.AI;
import ArtificialIntelligence.EasyAI;
import ArtificialIntelligence.HardAI;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BlackJackGUI extends Application {
	public static void main(String[] args) {
		launch(args);
	}

	BorderPane coolPane = new BorderPane(); // pane for the whole thing
	Label nameLabel = new Label(); // label for the player name
	Label cashMoney = new Label(); // just the cash label
	Button betButton = new Button(); // just the button for bets
	TextField betField = new TextField(); // just the textfield for bets
	Button hitButton = new Button(); // just the button for bets
	Button stayButton = new Button();
	Button splitButton = new Button(); // just the button for splitting and stuff
	Button doubleButton = new Button();
	Button continueButton = new Button();
	Button insuranceButton = new Button(); // just the insurance button
	TextField insuranceField = new TextField(); // just the textfield for the insurance mechanic
	String currentGamblingAddict; // the string which represents the palyers name
	Label dealerVoice = new Label(); // a label that represents all the text for the dealer
	private Double trueBalance = 10000.0; // cool balance for player
	VBox dealerStuff = new VBox(); // vbox for stuff that goes in the dealer
	HBox dealerImageBox = new HBox(); // place for dealer images
	HBox playerStuff = new HBox(10); // place for player stuff to appear
	HBox playerImageBox = new HBox(); // player images go here
	Double betamount;
	String currentSong;
	MediaPlayer mediaPlayer;
	private Boolean splitHand = false;
	private Boolean insurance = false;

	private int numOfPlayers;
	private int numOfAIs;
	private String difficulty;

	private static final Map<String, String> cardImageMap = new HashMap<>();

	@Override
	public void start(Stage primaryStage) throws Exception {
		collectInfo();
		populateCardImageMap();
		System.out.println(currentSong);
		coolBackgroundMusic(currentSong);
		layoutGUI();
		BlackJackGame currGame = new BlackJackGame();
		currGame.getDealer().setNumOfPlayers(numOfPlayers);
		currGame.getDealer().setNumOfAIs(numOfAIs);
		currGame.getDealer().setDifficulty(difficulty);

		currGame.getDealer().initialize();
		currGame.init();
		startOfGame(currGame);
		Scene scene = new Scene(coolPane, 1000, 600);
		primaryStage.setTitle("BlackJack");
		primaryStage.setScene(scene);

		primaryStage.setOnCloseRequest(event -> {
			event.consume();
			beforeLeave(primaryStage);
		});

		primaryStage.show();
	}

	private void coolBackgroundMusic(String musicTaste) {
		String musicFile = null;

		switch (musicTaste.toLowerCase()) {
		case "funky":
			musicFile = "/coolSongs/songs/funky.mp3";
			break;
		case "jazzy":
			musicFile = "/coolSongs/songs/jazzy.mp3";
			break;
		case "retro":
			musicFile = "/coolSongs/songs/retro.mp3";
			break;
		case "i love crank dat 4eva":
			musicFile = "/coolSongs/songs/CrankDat.mp3";
			break;
		}

		if (musicFile != null) {
			try {
				Media media = new Media(getClass().getResource(musicFile).toExternalForm());
				mediaPlayer = new MediaPlayer(media);
				mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
				mediaPlayer.play();
			} catch (Exception e) {
				System.out.println("Error loading media: " + e.getMessage());
				e.printStackTrace();
			}
		}
	}

	public void collectInfo() {
		// collect info works pretty well no changes needed :)
		Alert nameAlert = new Alert(AlertType.CONFIRMATION);
		nameAlert.setHeaderText("Time to play some BlackJack.....");

		GridPane alertPane = new GridPane();
		alertPane.setHgap(10);
		alertPane.setVgap(10);

		TextField nameField = new TextField();
		alertPane.add(new Label("What's your name gambler????"), 0, 0);
		alertPane.add(nameField, 1, 0);

		TextField musicField = new TextField();
		alertPane.add(new Label("What kinda music you wanna listen to? Funky, Jazzy Or Retro???"), 0, 1);
		alertPane.add(musicField, 1, 1);

		TextField playerField = new TextField();
		alertPane.add(new Label("How many players?"), 0, 2);
		alertPane.add(playerField, 1, 2);

		TextField AIField = new TextField();
		alertPane.add(new Label("How many AI's"), 0, 3);
		alertPane.add(AIField, 1, 3);

		TextField difficultyField = new TextField();
		alertPane.add(new Label("How difficult would you like the AIs to be? Hard or Easy?"), 0, 4);
		alertPane.add(difficultyField, 1, 4);

		nameAlert.getDialogPane().setContent(alertPane);

		nameAlert.getButtonTypes().clear();
		nameAlert.getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

		nameAlert.showAndWait().ifPresent(buttonType -> {
			if (buttonType == ButtonType.OK) {
				currentGamblingAddict = nameField.getText();
				currentSong = musicField.getText().toLowerCase();
				numOfPlayers = Integer.parseInt(playerField.getText());
				numOfAIs = Integer.parseInt(AIField.getText());
				difficulty = difficultyField.getText();

				if (currentGamblingAddict.isBlank()) {
					currentGamblingAddict = "Anonymous";
				}
			} else {
				Platform.exit();
			}
		});
	}

	public void layoutGUI() {
		coolPane.setStyle("-fx-background-color: darkgreen;");
		// layout is solid but if anychanges required please make them :)
		HBox topStuff = new HBox();
		topStuff.setSpacing(50);
		topStuff.setAlignment(Pos.CENTER);
		nameLabel.setText("Current Gambler:  " + currentGamblingAddict);
		cashMoney.setText("Current Money:    $" + trueBalance);
		nameLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 20));
		cashMoney.setFont(Font.font("Verdana", FontWeight.BOLD, 20));
		continueButton.setText("Continue");
		continueButton.setDisable(true);
		topStuff.getChildren().addAll(nameLabel, cashMoney, continueButton);
		coolPane.setTop(topStuff);

		HBox botStuff = new HBox();
		botStuff.setAlignment(Pos.CENTER);
		botStuff.setSpacing(40);
		betButton.setText("BET");
		hitButton.setText("HIT");
		stayButton.setText("Stay");
		insuranceButton.setText("INSURANCE");
		splitButton.setText("SPLIT");
		doubleButton.setText("DOUBLE DOWN");

		HBox betStuff = new HBox();
		betStuff.getChildren().addAll(betButton, betField);

		HBox insuranceStuff = new HBox();
		insuranceStuff.getChildren().addAll(insuranceButton);

		botStuff.getChildren().addAll(betStuff, hitButton, splitButton, stayButton, doubleButton, insuranceStuff);
		coolPane.setBottom(botStuff);

		betButton.setDisable(true);
		stayButton.setDisable(true);
		hitButton.setDisable(true);
		splitButton.setDisable(true);
		insuranceButton.setDisable(true);
		doubleButton.setDisable(true);

		betField.setDisable(true);
		insuranceField.setDisable(true);

		dealerStuff.setAlignment(Pos.TOP_CENTER);
		dealerVoice.setText("Welcome to my table! I'm Phil the Dealer");
		dealerVoice.setFont(Font.font("Verdana", FontWeight.BOLD, 15));
		dealerImageBox.setAlignment(Pos.TOP_CENTER);
		dealerStuff.getChildren().addAll(dealerVoice, dealerImageBox);
		playerStuff.setAlignment(Pos.BOTTOM_CENTER);

		VBox mainLayout = new VBox(300);
		mainLayout.getChildren().addAll(dealerStuff, playerStuff);
		coolPane.setCenter(mainLayout);
	}

	public void startOfGame(BlackJackGame currGame) {

		
		
		// Starts the game and sets balances and current money for the labels
		Player you = currGame.getPlayer(1);
		String balance = Double.toString(currGame.getPlayer(1).getBalance());
		cashMoney.setText(balance);

		currGame.getDealer().setNumOfPlayers(numOfPlayers);
		currGame.getDealer().setNumOfAIs(numOfAIs);

		// activates the bet button and the stuff that are required to bet
		// lets you bet and the amount is subtracted from "truebalance"
		dealerVoice.setText("How much you wanna bet???");
		betField.setDisable(false);
		betButton.setDisable(false);
		betButton.setOnAction(e -> { // sets bets and stuff no error handling for non numbers for now
			if (sillyDoubleVerif(betField.getText())) {
				Double betamount = Double.parseDouble(betField.getText());
				you.setBalance(trueBalance);
				you.setBet(betamount);
				trueBalance -= betamount;
				// above basically sets the bets

				String currDCard = currGame.getDealer().getDealersFirstString();
				if (currGame.getDealer().getDealersFirst().getRank() == Rank.ACE) {
					insuranceButton.setDisable(false);
				} else {
					insuranceButton.setDisable(true);
				}
				playSoundEffect("/coolSongs/songs/dealing.mp3", 1);
				cardAnim(coolPane, 400, 600, "up");
				findAndShowCard(currDCard, dealerImageBox);
				playSoundEffect("/coolSongs/songs/dealing.mp3", 1);
				cardAnim(coolPane, 500, 600, "up");
				findAndShowCard("hiddenCard", dealerImageBox);
				insuranceGUI(currGame, you);
				cashMoney.setText(Double.toString(you.getBalance()));
				betField.setDisable(true);
				betButton.setDisable(true);

				currGame.print();
				playSoundEffect("/coolSongs/songs/dealing.mp3", 1);
				cardAnim(coolPane, 400, 0, "down");
				findAndShowCard(you.getPlayerHand().get(0).toString(), playerStuff);
				playSoundEffect("/coolSongs/songs/dealing.mp3", 1);
				cardAnim(coolPane, 500, 0, "down");
				findAndShowCard(you.getPlayerHand().get(1).toString(), playerStuff);

				if (you.getPlayerHand().get(0).getValue() == you.getPlayerHand().get(1).getValue()) {
					splitButton.setDisable(false);
				}

				you.getValueOfHand();
				if (you.getPoints() == 21) {
					dealerVoice
							.setText("Seems you got a " + Integer.toString(you.getPoints()) + " . Thats BlackJack!!");
					you.stay();
					continueButton.setDisable(false);
					continueButton.setOnAction(continueEvent ->
					{
						dealerCardsAndWins(currGame, you);
					});

					// code to end goes here
				} else {
					dealerVoice.setText(
							"Seems you got a " + Integer.toString(you.getPoints()) + " . Will you hit or stay???");
					hitButton.setDisable(false);
					stayButton.setDisable(false);
					doubleButton.setDisable(false);
					inGameFun(currGame, you);
				}
			} else {
				Alert numAlert = new Alert(AlertType.ERROR);
				numAlert.setContentText("I can't use " + betField.getText() + " as a form of currency pal.");
				numAlert.show();
				betField.clear();
			}
		});
	}

	public void inGameFun(BlackJackGame currGame, Player you) {
		if(insurance == true)
		{
			dealerVoice.setText("The dealer didn't have a blackjack. You now have a " + you.getPoints() + " points. Hit or stay pal???");
		}
		continueButton.setDisable(true);
		hitButton.setOnAction(hitEvent -> {
			currGame.playerHit(you);
			playSoundEffect("/coolSongs/songs/dealing.mp3", 1);
			cardAnim(coolPane, 450, 0, "down");
			findAndShowCard(you.getPlayerHand().get(you.getPlayerHand().size() - 1).toString(), playerStuff);
			if (you.getPoints() > 21) {
				Alert bustAlert = new Alert(AlertType.CONFIRMATION);
				bustAlert.setContentText("Oof sorry pal you busted...");
				bustAlert.show();
				endGame(currGame, you);
			} else {
				dealerVoice.setText("You now have a " + you.getPoints() + " points. Hit or stay pal???");
			}
			doubleButton.setDisable(true);
		});

		doubleButton.setOnAction(doubleEvent -> {
			hitButton.setDisable(true);
			doubleButton.setDisable(true);
			stayButton.setDisable(true);
			currGame.playerDoubleDown(you);
			// trueBalance -= betamount;
			cashMoney.setText(Double.toString(you.getBalance()));
			playSoundEffect("/coolSongs/songs/dealing.mp3", 1);
			cardAnim(coolPane, 450, 0, "down");
			findAndShowCard(you.getPlayerHand().get(you.getPlayerHand().size() - 1).toString(), playerStuff);
			if (you.getPoints() > 21) {
				Alert bustAlert = new Alert(AlertType.CONFIRMATION);
				bustAlert.setContentText("Oof sorry pal you busted...");
				bustAlert.show();
				endGame(currGame, you);
				doubleButton.setDisable(true);
			}
			dealerCardsAndWins(currGame, you);
		});

		stayButton.setOnAction(stayEvent -> {
			you.stay();
			hitButton.setDisable(true);
			doubleButton.setDisable(true);
			stayButton.setDisable(true);
			dealerCardsAndWins(currGame, you);
		});

		splitButton.setOnAction(splitEvent -> {
			splitHand = true;
			animForSplit(coolPane, 450, 500, "right", you.getPlayerHand().get(1).toString());
		 //   findAndShowCard(you.getPlayerHand().get(1).toString(), playerStuff);
			you.split();
			dealerVoice.setText("You now have a " + you.getPoints() + " points. Hit or stay pal???");
			splitHand(currGame, you);
		});
	}

	private void splitHand(BlackJackGame currGame, Player you) {
		dealerVoice.setText("You now have a " + you.getPoints() + " points. Hit or stay pal???");
		if (you.getPlayerHand().size() == 1) {
			currGame.playerHit(you);
			playSoundEffect("/coolSongs/songs/dealing.mp3", 1);
			cardAnim(coolPane, 450, 0, "down");
			findAndShowCard(you.getPlayerHand().get(you.getPlayerHand().size() - 1).toString(), playerStuff);
		}

		if (you.getPoints() <= 21) {
			if (you.getPlayerHand().size() == 2
					&& you.getPlayerHand().get(0).getValue() == you.getPlayerHand().get(1).getValue()) {
				dealerVoice.setText(
						"You are currently at " + you.getPoints() + ", would you like to hit, stay, double or split?");
				splitButton.setDisable(false);
			} else {
				dealerVoice.setText(
						"You are currently at " + you.getPoints() + ", would you like to hit, stay, or double?");
				splitButton.setDisable(true);
			}
		} else {
			you.stay();
			dealerCardsAndWins(currGame, you);
		}

		hitButton.setOnAction(hitEvent -> {
			currGame.playerHit(you);
			if (you.splitHandComplete() == true) {
				splitHand = false;
			}
			playSoundEffect("/coolSongs/songs/dealing.mp3", 1);
			cardAnim(coolPane, 450, 0, "down");
			findAndShowCard(you.getPlayerHand().get(you.getPlayerHand().size() - 1).toString(), playerStuff);
			if (you.getPoints() > 21) {
				Alert bustAlert = new Alert(AlertType.CONFIRMATION);
				bustAlert.setContentText("Oof sorry pal you busted...");
				bustAlert.show();
				endGame(currGame, you);
			} else {
				dealerVoice.setText("You now have a " + you.getPoints() + " points. Hit or stay pal???");
			}
			doubleButton.setDisable(true);
		});

		doubleButton.setOnAction(doubleEvent -> {
			currGame.playerDoubleDown(you);
			// trueBalance -= betamount;
			cashMoney.setText(Double.toString(you.getBalance()));
			playSoundEffect("/coolSongs/songs/dealing.mp3", 1);
			cardAnim(coolPane, 450, 0, "down");
			findAndShowCard(you.getPlayerHand().get(you.getPlayerHand().size() - 1).toString(), playerStuff);
			if (you.getPoints() > 21) {
				Alert bustAlert = new Alert(AlertType.CONFIRMATION);
				bustAlert.setContentText("Oof sorry pal you busted...");
				bustAlert.show();
				endGame(currGame, you);
				doubleButton.setDisable(true);
			}
			dealerCardsAndWins(currGame, you);
		});

		stayButton.setOnAction(stayEvent -> {
			you.stay();
			if (you.splitHandComplete() == true) {
				splitHand = false;
				dealerCardsAndWins(currGame, you);
			} 
			else
			{
				splitHand(currGame, you);
			}

		});

	}

	private void dealerCardsAndWins(BlackJackGame currGame, Player you) {
		currGame.getDealer().checkWinner();
		dealerVoice.setText("The dealer has: " + currGame.getDealer().checkDealerTotal() + " points. You had: " + you.getPoints() + " points.");
		// currGame.getDealer().checkWinner();
		dealerImageBox.getChildren().clear();
		playSoundEffect("/coolSongs/songs/dealing.mp3", 2);
		displayDealer(currGame.getDealer().toString());
		continueButton.setDisable(false);

		continueButton.setOnAction(pressContinue -> {
			endGame(currGame, you);
		});
	}

	private void endGame(BlackJackGame currGame, Player you) {
		continueButton.setDisable(false);
		// currGame.getDealer().checkWinner();
		// dealerVoice.setText(currGame.getDealer().checkWinner());
		trueBalance = currGame.getPlayer(1).getBalance();
		cashMoney.setText("Current Money:    $" + trueBalance);
		playSoundEffect("/coolSongs/songs/chips.mp3", 3);

		you.resetStay();
		you.resetBust();
		you.resetSplit();
		you.resetBettingAmount();
		you.getSavedHands().clear();
		you.getMultipleHand().clear();
		currGame.getDealer().playAgain();

		dealerImageBox.getChildren().clear();
		playerStuff.getChildren().clear();

		insurance = false;
		betButton.setDisable(false);
		hitButton.setDisable(true);
		stayButton.setDisable(true);
		doubleButton.setDisable(true);
		continueButton.setDisable(true);
		splitButton.setDisable(true);
		insuranceButton.setDisable(true);
		betField.clear();
		betField.setDisable(false);

		dealerVoice.setText("How much you wanna bet???");
		//System.out.println(currGame.getDealer().toString());
	}

	private boolean sillyDoubleVerif(String text) {
		try {
			double value = Double.parseDouble(text);
			return value > 0;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	private void playSoundEffect(String songPath, int duration) {
		Media effectMedia = new Media(getClass().getResource(songPath).toExternalForm());
		MediaPlayer effectPlayer = new MediaPlayer(effectMedia);
		effectPlayer.setVolume(0.5);
		effectPlayer.setOnReady(() -> {
			effectPlayer.setStopTime(Duration.seconds(duration));
			effectPlayer.play();

		});

		effectPlayer.setOnEndOfMedia(() -> effectPlayer.dispose());

	}

	public void displayDealer(String dealerHand) {
		String coolDealerHand = dealerHand.substring(dealerHand.indexOf(":"));
		String[] dealerCards = coolDealerHand.split(" ");

		for (String coolCard : dealerCards) {
			cardAnim(coolPane, 450, 600, "up");
			findAndShowCard(coolCard, dealerImageBox);
		}
	}

	public void insuranceGUI(BlackJackGame currGame, Player you) {
		if (currGame.getDealer().getDealersFirst().getRank() == Rank.ACE) {
			dealerVoice.setText("I see an Ace, if you wanna pay for insurance please do friend.");
			// insuranceField.setDisable(false);
			insuranceButton.setDisable(false);

			insuranceButton.setOnAction(insurancePayment -> {
				dealerImageBox.getChildren().clear();
				
				String currDCard = currGame.getDealer().getDealersFirstString();
				
				
				findAndShowCard(currDCard, dealerImageBox);
				findAndShowCard("hiddenCard", dealerImageBox);
				
				if (currGame.getDealer().dealerBlackJack()) {
					
					displayDealer(currGame.getDealer().toString());
					int insuranceBalance = (int) (you.getBettingAmount() / 2);
					you.insuranceWin(insuranceBalance);
					you.deposit();
					trueBalance += insuranceBalance;
					endGame(currGame, you);
				} else {
					int insuranceBalance = (int) (you.getBettingAmount() / 2);
					you.insuranceLoss(insuranceBalance);
					//Double insuranceAmount = Double.parseDouble(insuranceField.getText());
					trueBalance -= insuranceBalance / 2;
					insuranceButton.setDisable(true);
					insurance = true;
					//endGame(currGame, you);
					inGameFun(currGame, you);
					
				}
			});
		}
	}

	public void beforeLeave(Stage stage) {
		Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
		alert.setTitle("Before you leave....");
		alert.setContentText("Are you sure you wanna leave now???");

		alert.showAndWait().ifPresent(finalThoughts -> {
			if (finalThoughts == ButtonType.OK) {
				Alert rankAlert = new Alert(Alert.AlertType.CONFIRMATION);
				rankAlert.setTitle("Final-Rank");

				if (trueBalance < 0) {
					rankAlert.setContentText("You Have earned a F Rank \n The MOB is after you!!!!");
				} else if (trueBalance <= 10000 && trueBalance <= 29000) {
					rankAlert.setContentText("You Have earned a D Rank \n Didn't lose much or win much. Ok Gambler");
				} else if (trueBalance > 29000 && trueBalance <= 39000) {
					rankAlert.setContentText("You Have earned a C Rank \n Didn't lose much or win much. So-So Gambler");
				} else if (trueBalance > 39000 && trueBalance <= 49000) {
					rankAlert.setContentText("You Have earned a B Rank \n You GO Gambler!!!!!");
				} else if (trueBalance > 49000 && trueBalance <= 59000) {
					rankAlert.setContentText("You Have earned a A Rank \n GAMBLING MANIAC");
				} else if (trueBalance > 59000) {
					rankAlert.setContentText("You Have earned a S Rank \n GAMBLING GOD");
				}

				rankAlert.showAndWait().ifPresent(goodbye -> {
					stage.close();
				});
			}
		});
	}

	public void cardAnim(Pane coolPane, double startX, double startY, String orientation) {
		TranslateTransition translate = new TranslateTransition();
		ImageView coolCard = new ImageView(
				new Image(getClass().getResourceAsStream("/images/Card Images/hiddenCard.JPG")));

		coolCard.setLayoutX(startX);
		coolCard.setLayoutY(startY);

		coolPane.getChildren().add(coolCard);
		coolCard.setFitWidth(100);
		coolCard.setFitHeight(100);

		translate.setNode(coolCard);
		if (orientation == "up") {
			translate.setByY(-500);
			translate.setDuration(Duration.seconds(0.5));

			translate.setOnFinished(finishEvent -> {
				coolPane.getChildren().remove(coolCard);
			});
			translate.play();

		}

		else if (orientation == "down") {
			translate.setByY(500);
			translate.setDuration(Duration.seconds(0.5));

			translate.setOnFinished(finishEvent -> {
				coolPane.getChildren().remove(coolCard);
			});
			translate.play();

		} else if (orientation == "left") {
			translate.setByX(-500);
			translate.setDuration(Duration.seconds(0.5));

			translate.setOnFinished(finishEvent -> {
				coolPane.getChildren().remove(coolCard);
			});
			translate.play();
		} else if (orientation == "right") {
			translate.setByX(500);
			translate.setDuration(Duration.seconds(0.5));

			translate.setOnFinished(finishEvent -> {
				coolPane.getChildren().remove(coolCard);
			});
			translate.play();
		}

	}
	
	public void animForSplit(Pane coolPane, double startX, double startY, String orientation, String currCard)
	{
		TranslateTransition translate = new TranslateTransition();
		String cardKey = currCard.contains("hiddenCard") ? "hiddenCard"
				: currCard.charAt(0) + "" + currCard.charAt(currCard.length() - 1);

		// Get the image filename from the map
		String imageName = cardImageMap.get(cardKey);
		
		ImageView coolCard = new ImageView(
				new Image(getClass().getResourceAsStream("/images/Card Images/" + imageName)));
		
		coolCard.setLayoutX(startX);
		coolCard.setLayoutY(startY);

		coolPane.getChildren().add(coolCard);
		coolCard.setFitWidth(100);
		coolCard.setFitHeight(100);
		
		translate.setNode(coolCard);
		
		if (orientation == "left") {
			translate.setByX(-500);
			translate.setDuration(Duration.seconds(0.5));

			translate.setOnFinished(finishEvent -> {
				coolPane.getChildren().remove(coolCard);
			});
			translate.play();
		} else if (orientation == "right") {
			translate.setByX(500);
			translate.setDuration(Duration.seconds(0.5));

			translate.setOnFinished(finishEvent -> {
				coolPane.getChildren().remove(coolCard);
			});
			translate.play();
		}
	}
	

	public void findAndShowCard(String currCard, Pane coolBox) {
		if (currCard == null || currCard.isEmpty()) {
			return;
		}
		// Determine the card key for the map
		String cardKey = currCard.contains("hiddenCard") ? "hiddenCard"
				: currCard.charAt(0) + "" + currCard.charAt(currCard.length() - 1);

		// Get the image filename from the map
		String imageName = cardImageMap.get(cardKey);
		// If we have a valid image name, add it to the pane
		if (imageName != null) {
			addCardImage(coolBox, imageName);
		}
	}

	private void addCardImage(Pane pane, String imageName) {
		try {
			ImageView cardImageView = new ImageView(
					new Image(getClass().getResourceAsStream("/images/Card Images/" + imageName)));
			cardImageView.setFitWidth(100);
			cardImageView.setFitHeight(100);
			pane.getChildren().add(cardImageView);
		} catch (Exception e) {
			// Log the error if the image can't be loaded
			System.err.println("Error loading image: " + imageName);
			e.printStackTrace();
		}

	}

	// Function to animate dealing a card from one location to another
//	public void animateDealingCard(Pane source, Pane target, Node currCard) {
//	    // Define a new translation transition
//	    TranslateTransition transition = new TranslateTransition();
//	    transition.setNode(currCard);
//	    transition.setDuration(Duration.seconds(1)); // Animation duration
//	    transition.setFromX(source.getLayoutX());
//	    transition.setFromY(source.getLayoutY());
//	    transition.setToX(target.getLayoutX());
//	    transition.setToY(target.getLayoutY());
//
//	    // Play the transition
//	    transition.play();
//	}
//
//	// Example of dealing a card from dealer to player
//	public void dealCardFromDealerToPlayer(String cardName) {
//		ImageView cardImage = new ImageView(
//				new Image(getClass().getResourceAsStream("/images/Card Images/" + cardName + ".JPG")));
//
//		// Set the initial position of the card (e.g., at the dealer's position)
//		cardImage.setLayoutX(dealerImageBox.getLayoutX());
//		cardImage.setLayoutY(dealerImageBox.getLayoutY());
//
//		// Add the card to the player's box
//		playerStuff.getChildren().add(cardImage);
//
//		// Animate the card from dealer to player
//		animateDealingCard(dealerImageBox, playerStuff, cardImage);
//	}

	private void populateCardImageMap() {
		// Fill the map with card images
		// Spades
		cardImageMap.put("A♠", "Card_ACE_SPADES.JPG");
		cardImageMap.put("2♠", "Card_DEUCE_SPADES.JPG");
		cardImageMap.put("3♠", "Card_THREE_SPADES.JPG");
		cardImageMap.put("4♠", "Card_FOUR_SPADES.JPG");
		cardImageMap.put("5♠", "Card_FIVE_SPADES.JPG");
		cardImageMap.put("6♠", "Card_SIX_SPADES.JPG");
		cardImageMap.put("7♠", "Card_SEVEN_SPADES.JPG");
		cardImageMap.put("8♠", "Card_EIGHT_SPADES.JPG");
		cardImageMap.put("9♠", "Card_NINE_SPADES.JPG");
		cardImageMap.put("1♠", "Card_TEN_SPADES.JPG"); // This is 10
		cardImageMap.put("J♠", "Card_JACK_SPADES.JPG");
		cardImageMap.put("Q♠", "Card_QUEEN_SPADES.JPG");
		cardImageMap.put("K♠", "Card_KING_SPADES.JPG");

		// Clubs
		cardImageMap.put("A♣", "Card_ACE_CLUBS.JPG");
		cardImageMap.put("2♣", "Card_DEUCE_CLUBS.JPG");
		cardImageMap.put("3♣", "Card_THREE_CLUBS.JPG");
		cardImageMap.put("4♣", "Card_FOUR_CLUBS.JPG");
		cardImageMap.put("5♣", "Card_FIVE_CLUBS.JPG");
		cardImageMap.put("6♣", "Card_SIX_CLUBS.JPG");
		cardImageMap.put("7♣", "Card_SEVEN_CLUBS.JPG");
		cardImageMap.put("8♣", "Card_EIGHT_CLUBS.JPG");
		cardImageMap.put("9♣", "Card_NINE_CLUBS.JPG");
		cardImageMap.put("1♣", "Card_TEN_CLUBS.JPG"); // This is 10
		cardImageMap.put("J♣", "Card_JACK_CLUBS.JPG");
		cardImageMap.put("Q♣", "Card_QUEEN_CLUBS.JPG");
		cardImageMap.put("K♣", "Card_KING_CLUBS.JPG");

		// Diamonds
		cardImageMap.put("A♦", "Card__ACE_DIAMONDS.JPG");
		cardImageMap.put("2♦", "Card_DEUCE_DIAMONDS.JPG");
		cardImageMap.put("3♦", "Card_THREE_DIAMONDS.JPG");
		cardImageMap.put("4♦", "Card_FOUR_DIAMONDS.JPG");
		cardImageMap.put("5♦", "Card_FIVE_DIAMONDS.JPG");
		cardImageMap.put("6♦", "Card_SIX_DIAMONDS.JPG");
		cardImageMap.put("7♦", "Card_SEVEN_DIAMONDS.JPG");
		cardImageMap.put("8♦", "Card_EIGHT_DIAMONDS.JPG");
		cardImageMap.put("9♦", "Card_NINE_DIAMONDS.JPG");
		cardImageMap.put("1♦", "Card_TEN_DIAMONDS.JPG"); // This is ten
		cardImageMap.put("J♦", "Card_JACK_DIAMONDS.JPG");
		cardImageMap.put("Q♦", "Card_QUEEN_DIAMONDS.JPG");
		cardImageMap.put("K♦", "Card_KING_DIAMONDS.JPG");

		// Hearts
		cardImageMap.put("A♥", "Card_ACE_HEARTS.JPG");
		cardImageMap.put("2♥", "Card_DEUCE_HEARTS.JPG");
		cardImageMap.put("3♥", "Card_THREE_HEARTS.JPG");
		cardImageMap.put("4♥", "Card_FOUR_HEARTS.JPG");
		cardImageMap.put("5♥", "Card_FIVE_HEARTS.JPG");
		cardImageMap.put("6♥", "Card_SIX_HEARTS.JPG");
		cardImageMap.put("7♥", "Card_SEVEN_HEARTS.JPG");
		cardImageMap.put("8♥", "Card_EIGHT_HEARTS.JPG");
		cardImageMap.put("9♥", "Card_NINE_HEARTS.JPG");
		cardImageMap.put("1♥", "Card_TEN_HEARTS.JPG"); // This is ten
		cardImageMap.put("J♥", "Card_JACK_HEARTS.JPG");
		cardImageMap.put("Q♥", "Card_QUEEN_HEARTS.JPG");
		cardImageMap.put("K♥", "Card_KING_HEARTS.JPG");

		cardImageMap.put("hiddenCard", "hiddenCard.JPG");
	}

	/*
	 * THIS IS THE OLD FIND AND SHOW CARD
	 * 
	 * 
	 * 
	 * 
	 */
	/*
	 * public void findAndShowCard(String currCard, Pane coolBox) { // this a very
	 * rough prototype but it works atleast // it basically takes a string with
	 * details of what the card is // then it checks if certain symbols are involved
	 * and if they are they are // displayed! if (currCard == "hiddenCard") {
	 * ImageView cardImageView = new ImageView( new
	 * Image(getClass().getResourceAsStream("/images/Card Images/hiddenCard.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); }
	 * 
	 * if (currCard.contains("♠")) { if (currCard.contains("A")) { ImageView
	 * cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_ACE_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("2")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_DEUCE_SPADES.JPG")));
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("3")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_THREE_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("4")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_FOUR_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("5")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_FIVE_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("6")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_SIX_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("7")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_SEVEN_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("8")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_EIGHT_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("9")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_NINE_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("10")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_TEN_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("J")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_JACK_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("Q")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_QUEEN_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("K")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_KING_SPADES.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } } else if (currCard.contains("♣")) { if
	 * (currCard.contains("A")) { ImageView cardImageView = new ImageView( new
	 * Image(getClass().getResourceAsStream("/images/Card Images/Card_ACE_CLUBS.JPG"
	 * )));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("2")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_DEUCE_CLUBS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("3")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_THREE_CLUBS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("4")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_FOUR_CLUBS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("5")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_FIVE_CLUBS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("6")) {
	 * ImageView cardImageView = new ImageView( new
	 * Image(getClass().getResourceAsStream("/images/Card Images/Card_SIX_CLUBS.JPG"
	 * )));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("7")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_SEVEN_CLUBS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("8")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_EIGHT_CLUBS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("9")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_NINE_CLUBS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("10")) {
	 * ImageView cardImageView = new ImageView( new
	 * Image(getClass().getResourceAsStream("/images/Card Images/Card_TEN_CLUBS.JPG"
	 * )));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("J")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_JACK_CLUBS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("Q")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_QUEEN_CLUBS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("K")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_KING_CLUBS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } } else if (currCard.contains("♦")) { if
	 * (currCard.contains("A")) { ImageView cardImageView = new ImageView( new
	 * Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card__ACE_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("2")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_DEUCE_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("3")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_THREE_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("4")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_FOUR_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("5")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_FIVE_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("6")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_SIX_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("7")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_SEVEN_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("8")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_EIGHT_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("9")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_NINE_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("10")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_TEN_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("J")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_JACK_DIAMONDSjpg.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("Q")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_QUEEN_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("K")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_KING_DIAMONDS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } } else { if (currCard.contains("A")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_ACE_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("2")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_DEUCE_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("3")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_THREE_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("4")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_FOUR_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("5")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_FIVE_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("6")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_SIX_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("7")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_SEVEN_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("8")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_EIGHT_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("9")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_NINE_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("10")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_TEN_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("J")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_JACK_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("Q")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_QUEEN_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } else if (currCard.contains("K")) {
	 * ImageView cardImageView = new ImageView( new Image(getClass().
	 * getResourceAsStream("/images/Card Images/Card_KING_HEARTS.JPG")));
	 * 
	 * coolBox.getChildren().add(cardImageView); cardImageView.setFitWidth(100);
	 * cardImageView.setFitHeight(100); } } }
	 * 
	 */

	
	
}
