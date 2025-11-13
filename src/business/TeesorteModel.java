package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import fileCreatorsMohammad.ConcreteCsvReaderCreatorMohammad;
import fileCreatorsMohammad.ConcreteTxtReaderCreatorMohammad;
import fileCreatorsMohammad.ReaderCreatorMohammad;
import fileCreatorsMohammad.ReaderProductMohammad;
import javafx.scene.control.Alert.AlertType;
import ownUtil.MeldungsfensterAnzeiger;

public class TeesorteModel {
	private Teesorte teesorte;

	public Teesorte getTeesorte() {
		return teesorte;
	}

	public void setTeesorte(Teesorte teesorte) {
		this.teesorte = teesorte;
	}
	/*
	public void leseTxtCsvDatei(String typ) throws Exception {
		ReaderCreatorMohammad rc;
		if(typ.trim().toLowerCase().equals("csv"))
			rc = new ConcreteTxtReaderCreatorMohammad();
		else
			rc = new ConcreteCsvReaderCreatorMohammad();
		
		ReaderProductMohammad rp = rc.factoryMethod();
		
		String[] zeile = rc.leseAusDatei();
		this.teesorte = new Teesorte(Integer.parseInt(zeile[0]), zeile[1], zeile[2], zeile[3], zeile[4].split("_"));
		
		rc.schliesseDatei();
	}
	*/
	public void leseAusTxtDatei() throws Exception {
		ReaderCreatorMohammad csvRC = new ConcreteTxtReaderCreatorMohammad();
		ReaderProductMohammad csvR = csvRC.factoryMethod();
		
		String[] zeile = csvR.leseAusDatei();
		this.teesorte = new Teesorte(Integer.parseInt(zeile[0]), zeile[1], zeile[2], zeile[3], zeile[4].split("_"));
		
		csvR.schliesseDatei();
	}
	
	public void leseAusCsvDatei() throws Exception {
		ReaderCreatorMohammad csvRC = new ConcreteCsvReaderCreatorMohammad();
		ReaderProductMohammad csvR = csvRC.factoryMethod();
		
		String[] zeile = csvR.leseAusDatei();
		this.teesorte = new Teesorte(Integer.parseInt(zeile[0]), zeile[1], zeile[2], zeile[3], zeile[4].split("_"));
		
		csvR.schliesseDatei();
	}

	public void schreibeTeesInCsvDatei() throws Exception {
		BufferedWriter aus = new BufferedWriter(new FileWriter("TeesortenAusgabe.csv", true));
		aus.write(this.teesorte.gibTeesorteZurueck(';'));
		aus.close();
	}
}
