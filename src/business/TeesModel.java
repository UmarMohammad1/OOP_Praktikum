package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import fileCreatorsMohammad.ConcreteCsvReaderCreatorMohammad;
import fileCreatorsMohammad.ConcreteTxtReaderCreatorMohammad;
import fileCreatorsMohammad.ReaderCreatorMohammad;
import fileCreatorsMohammad.ReaderProductMohammad;
import javafx.scene.control.Alert.AlertType;
import ownUtil.MeldungsfensterAnzeiger;
import ownUtil.Observable;
import ownUtil.Observer;
public class TeesModel implements Observable{
	
	//private Teesorte teesorte;
	private ArrayList<Teesorte> teesorte = new ArrayList<>();
	private static TeesModel teesModel;
	
	private Vector<Observer> observers = new Vector<Observer>();
	
	
	private TeesModel() {};
	public static TeesModel getInstance() {
		if(teesModel == null) {
			teesModel = new TeesModel();
		}
		return teesModel;
	}
	public void addTeesorte(Teesorte tee) {
		this.teesorte.add(tee);
		notifyObservers();
	}
	public ArrayList<Teesorte> getTeesorte(){
		return this.teesorte;
	}
	
	public void leseAusTxtDatei() throws Exception {
		ReaderCreatorMohammad csvRC = new ConcreteTxtReaderCreatorMohammad();
		ReaderProductMohammad csvR = csvRC.factoryMethod();
		
		String[] zeile = csvR.leseAusDatei();
		this.teesorte.add( new Teesorte(Integer.parseInt(zeile[0]), zeile[1], zeile[2], zeile[3], zeile[4].split("_")));
		
		csvR.schliesseDatei();
		notifyObservers();
	}
	
	public void leseAusCsvDatei() throws Exception {
		ReaderCreatorMohammad csvRC = new ConcreteCsvReaderCreatorMohammad();
		ReaderProductMohammad csvR = csvRC.factoryMethod();
		
		String[] zeile = csvR.leseAusDatei();
		this.teesorte.add( new Teesorte(Integer.parseInt(zeile[0]), zeile[1], zeile[2], zeile[3], zeile[4].split("_")));
		
		csvR.schliesseDatei();
		notifyObservers();
	}

	public void schreibeTeesInCsvDatei() throws Exception {
		BufferedWriter aus = new BufferedWriter(new FileWriter("TeesortenAusgabe.csv", true));
		for(Teesorte tee : teesorte) {
			aus.write(tee.gibTeesorteZurueck(';'));
		}
		aus.close();
	}
	@Override
	public void addObserver(Observer obs) {
		observers.addElement(obs);
	}
	@Override
	public void removeObserver(Observer obs) {
		observers.removeElement(obs);
	}
	@Override
	public void notifyObservers() {
		for(int i = 0; i < observers.size(); i++) {
			observers.elementAt(i).update();
		}
	}
}





/*
private ArrayList<Teesorte> teesorte = new ArrayList<Teesorte>();

public Vector<Observer> getObservers() {
		return observers;
	}

	public void setObservers(Vector<Observer> observers) {
		this.observers = observers;
		notifyObserver();
	}
	
	public void addTeesorte(Teesorte teesorte) {
		this.teesorte.add(teesorte);
		notifyObserver();
	}
	
	public void schreibeTeesInCsvDatei() throws Exception {
		BufferedWriter aus = new BufferedWriter(new FileWriter("TeesortenAusgabe.csv", true));
		for (Teesorte teesorte1 : teesorte) {
			aus.write(teesorte1.gibTeesorteZurueck(';'));
		}
		aus.close();
		notifyObserver();
	}
*/
