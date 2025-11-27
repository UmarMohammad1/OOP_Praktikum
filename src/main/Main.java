package main;

import gui.guiTeeladen.TeeladenControl;
import gui.guiWarenuebersicht.WarenuebersichtControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new TeeladenControl(primaryStage);
		//Fenster zu staedtischen Einrichtung
		Stage fensterStaedtischeEinrichtungen = new Stage();
		new WarenuebersichtControl(fensterStaedtischeEinrichtungen);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
