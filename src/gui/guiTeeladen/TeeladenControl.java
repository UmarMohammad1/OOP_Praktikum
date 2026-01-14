package gui.guiTeeladen;

import java.io.IOException;

import business.Teesorte;
import business.TeesModel;
import javafx.stage.Stage;

public class TeeladenControl {
	private TeesModel teesorteModel;
	private TeeladenView teeladenView;

	public TeeladenControl(Stage primaryStage) {
		super();
		this.teesorteModel = TeesModel.getInstance();
		this.teeladenView = new TeeladenView(teesorteModel, this, primaryStage);
		
	}

	public void leseAusDatei(String typ) {
		try {
			if(typ.trim().toLowerCase().equals("csv"))
				this.teesorteModel.leseAusCsvDatei();
			else if(typ.trim().toLowerCase().equals("txt"))
				this.teesorteModel.leseAusTxtDatei();
			else {
				System.out.println("Typ unbekannt!");
			}
		} catch (IOException exc) {
			teeladenView.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");
		} catch (Exception exc) {
			teeladenView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen!");
		}
	}

	public void schreibeTeesInCsvDatei() {
		try {
			this.teesorteModel.schreibeTeesInCsvDatei();
			this.teeladenView.zeigeInformationsfensterAn("Erfolgreich!");
		} catch (IOException exc) {
			teeladenView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
		} catch (Exception exc) {
			teeladenView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
		}
	}

	public void nehmeTeeAuf() {
		try {
			this.teesorteModel.addTeesorte(new Teesorte(Integer.parseInt(teeladenView.getTxtIdentnummer().getText()),
					teeladenView.getTxtBezeichnung().getText(), teeladenView.getTxtKategorie().getText(),
					teeladenView.getTxtMitKoffein().getText(),
					teeladenView.getTxtEnthalteneKraeuter().getText().split(";")));
			teeladenView.zeigeInformationsfensterAn("Die Teesorte wurde aufgenommen!");
			this.teesorteModel.notifyObservers();
		} catch (Exception exc) {
			teeladenView.zeigeFehlermeldungsfensterAn(exc.getMessage());
		}
	}

}
