package determinanteVisitorTest;

import static org.assertj.core.api.Assertions.*;
import org.junit.Test;

import matrice.AbstractMatrice;
import matrice.quadrata.MatriceDiagonale;
import matrice.quadrata.MatriceDimensioneDue;
import matrice.quadrata.MatriceDimensioneTre;
import matrice.quadrata.MatriceQuadrataGenerica;
import matrice.quadrata.MatriceQuadrataNulla;
import matrice.quadrata.MatriceTriangolareInferiore;
import matrice.quadrata.MatriceTriangolareSuperiore;
import matrice.rettangolare.MatriceColonna;
import matrice.rettangolare.MatriceRettangolareGenerica;
import matrice.rettangolare.MatriceRettangolareNulla;
import matrice.rettangolare.MatriceRiga;
import visitorMatrice.DeterminanteVisitor;

public class DeterminanteVisitorTest {

	private AbstractMatrice matrice;
	private DeterminanteVisitor visitor = new DeterminanteVisitor(); 

	@Test
	public void matriceGenericaTest() {
		matrice = new MatriceQuadrataGenerica(new int[][] {
			{3}
		});
		
		assertThat(matrice.accept(visitor)).isEqualTo(3);
		
		matrice = new MatriceQuadrataGenerica(new int[][] {
			{1, 2},
			{3, 4}
		});
		
		assertThat(matrice.accept(visitor)).isEqualTo(-2);
		
		matrice = new MatriceQuadrataGenerica(new int[][] {
			{1, 2, 8},
			{3, 7, 0},
			{5, 0, 9}
		});
		
		assertThat(matrice.accept(visitor)).isEqualTo(-271);
		
		matrice = new MatriceQuadrataGenerica(new int[][] {
			{0, 3, 6, 2},
			{0, 2, 1, 1},
			{0, 6, 4, 4},
			{0, 4, 3, 4}
		});
		
		assertThat(matrice.accept(visitor)).isZero();
		
		matrice = new MatriceQuadrataGenerica(new int[][] {
			{1, 2, 3, 4, 5},
			{0, 5, 6, 2, 2},
			{4, 8, 1, 1, 4},
			{3, 2, 4, 4, 0},
			{3, 2, 3, 4, 2}
		});
		
		assertThat(matrice.accept(visitor)).isEqualTo(181);		
	}
	
	@Test
	public void matriceNullaTest() {
		matrice = new MatriceQuadrataNulla(new int[3][3]);
		
		assertThat(matrice.accept(visitor)).isZero();
	}
	
	@Test
	public void matriceDimensioneDueTest() {
		matrice = new MatriceDimensioneDue(new int[][] {
			{1, 2},
			{3, 4}
		});
		
		assertThat(matrice.accept(visitor)).isEqualTo(-2);
	}
	
	@Test
	public void matriceDimensioneTreTest() {
		 matrice = new MatriceDimensioneTre(new int[][] {
			{1, 2, 3},
			{4, 4, 5},
			{89, 0, 2}
		});
		 
		assertThat(matrice.accept(visitor)).isEqualTo(-186);
	}
	
	@Test
	public void matriceTriangolareTest() {
		matrice = new MatriceDiagonale(new int[][] {
			{1, 0, 0},
			{0, 5, 0},
			{0, 0, 9}
		});
		
		assertThat(matrice.accept(visitor)).isEqualTo(45);
		
		matrice = new MatriceTriangolareSuperiore(new int[][] {
			{1, 2, 3},
			{0, 5, 6},
			{0, 0, 9}
		});
		
		assertThat(matrice.accept(visitor)).isEqualTo(45);
		
		matrice = new MatriceTriangolareInferiore(new int[][] {
			{1, 0, 0},
			{4, 5, 0},
			{7, 8, 9}
		});
		
		assertThat(matrice.accept(visitor)).isEqualTo(45);
	}	
	
	@Test
	public void matriceRettangolareUOETest() {
		matrice = new MatriceRettangolareGenerica(new int[][] {
			{1, 2, 3, 4, 5},
			{0, 5, 6, 2, 2},
		});
		
		assertThatThrownBy(() -> matrice.accept(visitor))
												.isInstanceOf(UnsupportedOperationException.class)
												.hasMessage("Operazione scalare non applicabile per matrici rettangolari");
		
		matrice = new MatriceRettangolareNulla(new int[3][5]);
		
		assertThatThrownBy(() -> matrice.accept(visitor))
												.isInstanceOf(UnsupportedOperationException.class)
												.hasMessage("Operazione scalare non applicabile per matrici rettangolari");	
		
		matrice = new MatriceRiga(new int[][] {
			{1, 2, 3, 4}
		});
		
		assertThatThrownBy(() -> matrice.accept(visitor))
												.isInstanceOf(UnsupportedOperationException.class)
												.hasMessage("Operazione scalare non applicabile per matrici riga");
		
		matrice= new MatriceColonna(new int[][] {
			{1},
			{2},
			{3}
		});
		
		assertThatThrownBy(() -> matrice.accept(visitor))
												.isInstanceOf(UnsupportedOperationException.class)
												.hasMessage("Operazione scalare non applicabile per matrici colonna");
	}
}