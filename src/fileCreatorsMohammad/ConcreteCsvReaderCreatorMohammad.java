package fileCreatorsMohammad;

import java.io.FileNotFoundException;

public class ConcreteCsvReaderCreatorMohammad extends ReaderCreatorMohammad{

	@Override
	public ReaderProductMohammad factoryMethod() throws FileNotFoundException {
		return new ConcreteCsvReaderProductMohammad();
	}

}
