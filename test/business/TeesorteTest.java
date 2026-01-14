package business;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TeesorteTest {

	@Test
	void test1() {
		Teesorte teesorte = new Teesorte(319, "Gruene Minze", "ja",
				"Gruener Tee", new String[] { "Pfefferminze" });
		
		BooleanSupplier bs = (() -> teesorte.getIdentnummer() == 319);
		assertTrue(bs);
	}
	
	@Test
	void test2() {
		Throwable exc = assertThrows(IllegalArgumentException.class,
				() -> new Teesorte(319, "Gr�ne Minze", "ja", "Gr�ner Tee", null));
	}
	
}
