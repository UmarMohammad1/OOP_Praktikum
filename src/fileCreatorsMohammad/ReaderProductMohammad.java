package fileCreatorsMohammad;

import java.io.IOException;

public abstract class ReaderProductMohammad {
	public abstract String[] leseAusDatei() throws IOException;
	
	public abstract void schliesseDatei()throws IOException;
}
