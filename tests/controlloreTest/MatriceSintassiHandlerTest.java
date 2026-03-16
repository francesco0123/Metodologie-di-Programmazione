package controlloreTest;

import static org.assertj.core.api.Assertions.*;
import static org.junit.Assert.*;

import org.junit.Test;
import controlloSintassiMatrice.MatriceIncompletaHandler;
import controlloSintassiMatrice.MatriceSenzaParametriHandler;
import controlloSintassiMatrice.MatriceValoriPositiviHandler;
import controlloSintassiMatrice.AbstractSintassiMatriceHandler;

public class MatriceSintassiHandlerTest {

	private int[][] matrice;
	private AbstractSintassiMatriceHandler controllore;
	
	@Test
	public void matriceSenzaParametriTest() {
		matrice = new int[][] {
			{1, 2},
			{3, 4},
			{5, 6}
		};
		controllore = new MatriceSenzaParametriHandler(null);
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {
			{1, 2, 3},
			{},
			{7, 8, 9}
		};
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {
			{1, 2, 3},
			{5, 6},
			{7, 8, 9}
		};
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[2][3];
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {};					
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[2][0];
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[0][2];
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {
			null,
			{4, 5, 6},
			{7, 8, 9}
		};
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = null;
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
	}
	
	@Test
	public void matriceIncompletaTest() {
		matrice = new int[][] {
			{1, 2},
			{3, 4},
			{5, 6}
		};
		controllore = new MatriceIncompletaHandler(null);
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));		
		
		matrice = new int[][] {
			{1, 2, 3},
			{},
			{7, 8, 9}
		};
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {
			{1, 2, 3},
			{4, 6},
			{7, 8, 9}
		};
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[2][3];
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {};
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[2][0];
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[0][2];
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
	}
	
	@Test
	public void matriceIncompletaNPETest() {
		matrice = null;					
		controllore = new MatriceIncompletaHandler(null);
		
		assertThatThrownBy(() -> controllore.controlloSintassiMatrice(matrice))
													.isInstanceOf(NullPointerException.class)
													.hasMessage("La matrice non deve essere null");
		matrice = new int[][] {
			null,
			{4, 5, 6},
			{7, 8, 9}
		};
		
		assertThatThrownBy(() -> controllore.controlloSintassiMatrice(matrice))
													.isInstanceOf(NullPointerException.class)
													.hasMessage("La riga 0 non deve essere null");
	}
	
	@Test
	public void matriceValoriPositiviTest() {
		matrice = new int[][] {
			{1, 2},
			{3, 4},
			{5, 6}
		};
		controllore = new MatriceValoriPositiviHandler(null);
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {
			{1, 2, 3},
			{},
			{7, 8, 9}
		};
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {
			{1, 2, 3},
			{5, 6},
			{7, 8, 9}
		};
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {
			{1, 2, 3},
			{5, -6},
			{7, 8, 9}
		};
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[2][3];
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {};
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[2][0];
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[0][2];
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
	}
	
	@Test
	public void matriceValoriPositiviNPETets() {
		matrice = null;
		controllore = new MatriceValoriPositiviHandler(null);
		
		assertThatThrownBy(() -> controllore.controlloSintassiMatrice(matrice))
												.isInstanceOf(NullPointerException.class)
												.hasMessage("La matrice non deve essere null");
		matrice = new int[][] {
			{1, 2},
			null,
			{5, 6}
		};
		
		assertThatThrownBy(() -> controllore.controlloSintassiMatrice(matrice))
												.isInstanceOf(NullPointerException.class)
												.hasMessage("La riga 1 non deve essere null");
	}
	
	@Test
	public void sintassiMatriceTest() {
		matrice = new int[][] {
			{1, 2},
			{3, 4},
			{5, 6}
		};
		controllore = new MatriceSenzaParametriHandler(
						new MatriceIncompletaHandler(
							new MatriceValoriPositiviHandler(null)));
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {
			{1, 2, 3},
			{},
			{7, 8, 9}
		};
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {
			{1, 2, 3},
			{5, 6},
			{7, 8, 9}
		};
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {
			{1, 2, 3},
			{5, -6},
			{7, 8, 9}
		};
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[2][3];
		
		assertTrue(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {};					
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[2][0];
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[0][2];
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = new int[][] {
			null,
			{4, 5, 6},
			{7, 8, 9}
		};
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
		
		matrice = null;
		
		assertFalse(controllore.controlloSintassiMatrice(matrice));
	}
}