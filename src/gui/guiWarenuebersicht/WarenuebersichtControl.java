package gui.guiWarenuebersicht;
import java.io.IOException;

import business.TeesModel;
import business.businessXxx.TeetasseModel;
import javafx.stage.Stage;
public class WarenuebersichtControl {	
	private WarenuebersichtView
 		warenuebersichtView;
	private TeesModel teesModel;
	private TeetasseModel teetasseModel;
	public WarenuebersichtControl(Stage primaryStage){
 		this.teesModel = teesModel.getInstance();
 		this.teetasseModel = TeetasseModel.getInstance();
		this.warenuebersichtView 
		 	= new WarenuebersichtView(this, primaryStage,
					teesModel, teetasseModel);
			}
	public void leseTeetasseausCsvDatei() {
		try {
			this.teetasseModel.leseAusCsvDatei();
		} catch(IOException exc) {
			this.warenuebersichtView.zeigeInformationsfensterAn("Bla bla");
		}
		catch(Exception exc) {
			this.warenuebersichtView.zeigeInformationsfensterAn("Bla bla");
		}	
	}
		}

