package gui.guiWarenuebersicht;
   
import business.TeesModel;
import business.Teesorte;
import business.businessXxx.Teetasse;
import business.businessXxx.TeetasseModel;
import javafx.event.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ownUtil.*;

public class WarenuebersichtView implements Observer{
	
	private WarenuebersichtControl
 	warenuebersichtControl;
	private TeesModel teesModel;
	private TeetasseModel teetasseModel;
	
	
    	//---Anfang Attribute der grafischen Oberflaeche---
    	private Pane pane = new Pane();
    	
    	private Label lblAnzeigeTees     
 		= new Label("Anzeige Tees");
    	private TextArea txtAnzeigeTees  = new TextArea();
    	private Button btnAnzeigeTees = new Button("Anzeige");
    	
    	//--Anfang Attribute der grafischen Oberflaeche FÜR TEETASSE:
    	private Label lblAnzeigeTeetasse     
 		= new Label("Anzeige Teetasse");
    	private TextArea txtAnzeigeTeetasse  = new TextArea();
    	private Button btnAnzeigeTeetasse = new Button("csv-Import und Anzeige");
    	
    	
    	
    	
    	//-------Ende Attribute der grafischen Oberflaeche-------
    	/*
    	public WarenuebersichtView(WarenuebersichtControl warenuebersichtControl,
    			Stage primaryStage, TeesModel teesModel){
    		Scene scene = new Scene(this.pane, 560, 340);
    		primaryStage.setScene(scene);
    		primaryStage.setTitle("Anzeige der Warenuebersicht");
    		primaryStage.show();
    		this.warenuebersichtControl 
 			= warenuebersichtControl;
 		this.teesModel = teesModel;
 		this.teesModel.addObserver(this); //Observer hinzufï¿½gen
 		this.initKomponenten();
		this.initListener();
    	}
    	*/
    	public WarenuebersichtView(WarenuebersichtControl warenuebersichtControl,
    			Stage primaryStage, TeesModel teesModel, TeetasseModel teetasseModel){
    		
    		Scene scene = new Scene(this.pane, 560, 340);
    		primaryStage.setScene(scene);
    		
    		//Scene scene2 = new Scene(this.pane, 560, 340);
    		//primaryStage.setScene(scene2);
    		
    		primaryStage.setTitle("Anzeige der Warenuebersicht");
    		primaryStage.show();
    		this.warenuebersichtControl 
 			= warenuebersichtControl;
 		this.teesModel = teesModel;
 		this.teetasseModel = teetasseModel;
 		this.teesModel.addObserver(this); //Observer hinzufï¿½gen
 		this.initKomponentenTeesorte();
 		this.initKomponentenTeetasse();
		this.initListenerTeesorte();
		this.initListenerTeetasse();
    	}
 	
    	
    	
    private void initKomponentenTeesorte(){
    		// Label
 		Font font = new Font("Arial", 20);
       	lblAnzeigeTees.setLayoutX(310);
    		lblAnzeigeTees.setLayoutY(40);
    		lblAnzeigeTees.setFont(font);
    		lblAnzeigeTees.setStyle("-fx-font-weight: bold;"); 
       	pane.getChildren().add(lblAnzeigeTees);           
// Textbereich	
        	txtAnzeigeTees.setEditable(false);
     		txtAnzeigeTees.setLayoutX(310);
    		txtAnzeigeTees.setLayoutY(90);
     		txtAnzeigeTees.setPrefWidth(220);
    		txtAnzeigeTees.setPrefHeight(185);
           	pane.getChildren().add(txtAnzeigeTees);        	
            	// Button
              	btnAnzeigeTees.setLayoutX(310);
            	btnAnzeigeTees.setLayoutY(290);
            	pane.getChildren().add(btnAnzeigeTees); 
       }
    
    private void initKomponentenTeetasse(){
		// Label
		Font font = new Font("Arial", 20);
   	lblAnzeigeTeetasse.setLayoutX(10);
		lblAnzeigeTeetasse.setLayoutY(40);
		lblAnzeigeTeetasse.setFont(font);
		lblAnzeigeTeetasse.setStyle("-fx-font-weight: bold;"); 
   	pane.getChildren().add(lblAnzeigeTeetasse);           
//Textbereich	
    	txtAnzeigeTeetasse.setEditable(false);
 		txtAnzeigeTeetasse.setLayoutX(10);
		txtAnzeigeTeetasse.setLayoutY(90);
 		txtAnzeigeTeetasse.setPrefWidth(220);
		txtAnzeigeTeetasse.setPrefHeight(185);
       	pane.getChildren().add(txtAnzeigeTeetasse);        	
        	// Button
          	btnAnzeigeTeetasse.setLayoutX(10);
        	btnAnzeigeTeetasse.setLayoutY(290);
        	pane.getChildren().add(btnAnzeigeTeetasse); 
   }
    


       
       private void initListenerTeesorte() {
    	    btnAnzeigeTees.setOnAction(
     			new EventHandler<ActionEvent>() {
    	    		@Override
    	        	public void handle(ActionEvent e) {
    	            	zeigeTeesAn();
    	        	} 
       	    });
        }
       
       private void initListenerTeetasse() {
   	    btnAnzeigeTeetasse.setOnAction(
    			new EventHandler<ActionEvent>() {
   	    		@Override
   	        	public void handle(ActionEvent e) {
   	    			
   	            	zeigeTeetasseAn();
   	        	} 
      	    });
       }
       
        public void zeigeTeesAn(){
        		if(teesModel.getTeesorte().size() > 0){
        			StringBuffer text = new StringBuffer();
        			for (Teesorte teesorte1 : this.teesModel.getTeesorte()) {
        				text.append(teesorte1.gibTeesorteZurueck(' '));
        			}
        			this.txtAnzeigeTees.setText(text.toString());
        		}
        		else{
        			zeigeInformationsfensterAn(
     				"Bisher wurde kein Tee aufgenommen!");
        		}
        }	
        
        public void zeigeTeetasseAn(){
    		if(teetasseModel.getTeetasse().size() > 0){
    			StringBuffer text = new StringBuffer();
    			for (Teetasse teetasse1 : this.teetasseModel.getTeetasse()) {
    				text.append(teetasse1.gibTeetasseZurueck(' '));
    			}
    			this.txtAnzeigeTeetasse.setText(text.toString());
    		}
    		else{
    			zeigeInformationsfensterAn(
 				"Bisher wurde kein Tee aufgenommen!");
    		}
    }
    
        
        void zeigeInformationsfensterAn(String meldung){
        	  	new MeldungsfensterAnzeiger(AlertType.INFORMATION,
                   	"Information", meldung).zeigeMeldungsfensterAn();
        }

		@Override
		public void update() {
			zeigeTeesAn();	
			zeigeInformationsfensterAn("Achten Sie auf Anzeige-Fenster!");
		}



		public void zeigeFehlwemeldungAn(String string) {
			// TODO Auto-generated method stub
			
		}	
        
    }



