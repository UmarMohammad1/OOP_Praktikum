package business.businessXxx;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Vector;

import business.TeesModel;
import business.Teesorte;
import fileCreatorsMohammad.ConcreteCsvReaderCreatorMohammad;
import fileCreatorsMohammad.ReaderCreatorMohammad;
import fileCreatorsMohammad.ReaderProductMohammad;
import ownUtil.Observable;
import ownUtil.Observer;

public class TeetasseModel implements Observable {
	private ArrayList<Teetasse> teetasse = new ArrayList<>();
	private static TeetasseModel teetasseModel;
	
	private Vector<Observer> observers = new Vector<Observer>();
	
	private TeetasseModel() {};
	public static TeetasseModel getInstance() {
		if(teetasseModel == null) {
			teetasseModel = new TeetasseModel();
		}
		return teetasseModel;
	}
	public void addTeestasse(Teetasse tee) {
		this.teetasse.add(tee);
		notifyObservers();
	}
	public ArrayList<Teetasse> getTeetasse(){
		return this.teetasse;
	}
	
	public void leseAusCsvDatei() throws Exception {
		ReaderCreatorMohammad csvRC = new ConcreteCsvReaderCreatorMohammad();
		ReaderProductMohammad csvR = csvRC.factoryMethod();
		
		String[] zeile = csvR.leseAusDatei();
		this.teetasse.add( new Teetasse(zeile[0], zeile[1], zeile[2]));
		
		csvR.schliesseDatei();
		notifyObservers();
	}
	public void schreibeTeetasseInCsvDatei() throws Exception {
		BufferedWriter aus = new BufferedWriter(new FileWriter("TeetassenAusgabe.csv", true));
		for(Teetasse tee : teetasse) {
			aus.write(tee.gibTeetasseZurueck(';'));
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
