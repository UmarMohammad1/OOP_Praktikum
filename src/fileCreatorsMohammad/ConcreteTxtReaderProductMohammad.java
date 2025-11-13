package fileCreatorsMohammad;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteTxtReaderProductMohammad extends ReaderProductMohammad {
	BufferedReader ein;
	public ConcreteTxtReaderProductMohammad() throws FileNotFoundException {
		this.ein = new BufferedReader(new FileReader("Teesorte.csv"));
	}
	@Override
	public String[] leseAusDatei() throws IOException {
		String[] ergebnisZeile = new String[5];
		String zeile = ein.readLine();
		int i = 0;
		while(i < ergebnisZeile.length){
			ergebnisZeile[i] = zeile.trim();
			zeile = ein.readLine();
			i++;
		}
		return ergebnisZeile;
	}

	@Override
	public void schliesseDatei() throws IOException {
		if (ein != null) ein.close();
	}

}
