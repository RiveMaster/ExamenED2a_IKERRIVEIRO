package examen;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FechaTest {
	Fecha f=new Fecha();
	@Test
	void CP1() {
		assertequals(true,f.validarFecha(15,1,1));
	}
	@Test
	void CP2() {
		assertequals(true,f.validarFecha(15,4,4));
	}
	@Test
	void CP3() {
		assertequals(true,f.validarFecha(15,2,2));
	}
	@Test
	void CP4() {
		assertequals(false,f.validarFecha(15,200,200));
	}
	@Test
	void CP5() {
		assertequals(false,f.validarFecha(-10,-10,-10));
	}

}
