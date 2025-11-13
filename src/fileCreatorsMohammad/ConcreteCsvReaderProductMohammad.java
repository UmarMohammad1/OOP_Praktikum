package fileCreatorsMohammad;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import business.Teesorte;

public class ConcreteCsvReaderProductMohammad extends ReaderProductMohammad{
	BufferedReader ein;
	public ConcreteCsvReaderProductMohammad() throws FileNotFoundException {
		this.ein = new BufferedReader(new FileReader("Teesorte.csv"));
	}
	@Override
	public String[] leseAusDatei() throws IOException {
		String[] zeile = ein.readLine().split(";");
		zeile[0] = zeile[0].trim();
		return zeile;
	}

	@Override
	public void schliesseDatei() throws IOException {
		if (ein != null) ein.close();
		
	}

}
