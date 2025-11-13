package fileCreatorsMohammad;

import java.io.FileNotFoundException;

public class ConcreteTxtReaderCreatorMohammad extends ReaderCreatorMohammad {

	@Override
	public ReaderProductMohammad factoryMethod() throws FileNotFoundException {
		return new ConcreteTxtReaderProductMohammad();
	}

}
