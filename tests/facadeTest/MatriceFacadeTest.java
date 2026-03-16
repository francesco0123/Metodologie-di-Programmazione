package facadeTest;

import static org.assertj.core.api.Assertions.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import facade.MatriceFacade;
import visitorMatrice.DeterminanteVisitor;

public class MatriceFacadeTest {

	private int[][] matrice;
	private MatriceFacade facade;
	
	@Before
	public void setUp() {
		facade = new MatriceFacade();
	}
	
	@Test
	public void interpretazioneMatriceIAETest() {
		matrice = new int[][] {
			{1, 2, 3},
			{4, 5}
		};
		
		assertThatThrownBy(() -> facade.interpretaMatrice(matrice)).isInstanceOf(IllegalArgumentException.class)
												.hasMessage("Sintassi matrice errata");
		
		matrice = new int[][] {};
		
		assertThatThrownBy(() -> facade.interpretaMatrice(matrice)).isInstanceOf(IllegalArgumentException.class)
												.hasMessage("Sintassi matrice errata");
	}

	@Test
	public void calcolaNPETest() {
		matrice = new int[3][3];
		
		assertThatThrownBy(() -> facade.calcola(null)).isInstanceOf(NullPointerException.class)
												.hasMessage("Specifica l'operazione da applicare alla matrice");
	}
	
	@Test
	public void calcolaIAETest() {
		assertThatThrownBy(() -> facade.calcola(new DeterminanteVisitor()))
												.isInstanceOf(IllegalArgumentException.class)
												.hasMessage("Matrice non interpretata");
	}
	
	@After
	public void tearDown() {
		facade = null;
	}
}