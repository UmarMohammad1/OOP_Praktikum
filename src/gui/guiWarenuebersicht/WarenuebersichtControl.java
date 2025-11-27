package gui.guiWarenuebersicht;
import business.TeesModel;
import javafx.stage.Stage;
public class WarenuebersichtControl {	
	private WarenuebersichtView
 		warenuebersichtView;
	private TeesModel teesModel;
	public WarenuebersichtControl(Stage primaryStage){
 		this.teesModel = teesModel.getInstance(); 		
		this.warenuebersichtView 
		 	= new WarenuebersichtView(this, primaryStage,
					teesModel);
			}
		}

