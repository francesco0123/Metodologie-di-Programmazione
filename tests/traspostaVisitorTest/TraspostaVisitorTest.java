package traspostaVisitorTest;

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
import visitorMatrice.TraspostaVisitor;

public class TraspostaVisitorTest {
	
	private AbstractMatrice matriceOriginale;
	private AbstractMatrice matriceTrasposta;
	private TraspostaVisitor visitor = new TraspostaVisitor();

	@Test
	public void matriceQuadrataNullaTest() {
		matriceOriginale = new MatriceQuadrataNulla(new int[2][2]);
		
		matriceTrasposta = matriceOriginale.accept(visitor);
		
		assertThat(matriceTrasposta).isSameAs(matriceOriginale);
	}
	
	@Test
	public void matriceRettangolareNulla() {
		matriceOriginale = new MatriceRettangolareNulla(new int[2][3]);
		
		matriceTrasposta = matriceOriginale.accept(visitor);
		
		assertThat(matriceTrasposta).isNotSameAs(matriceOriginale)
							.hasSameClassAs(matriceOriginale)
							.isEqualTo(new MatriceRettangolareNulla(new int[3][2]));
	}
	
	@Test
	public void matriceDiagonaleTest() {
		matriceOriginale = new MatriceDiagonale(new int[][] {
			{1, 0, 0},
			{0, 5, 0},
			{0, 0, 9}
		});
		
		matriceTrasposta = matriceOriginale.accept(visitor);
		
		assertThat(matriceTrasposta).isSameAs(matriceOriginale);
	}
		
	@Test
	public void matriceTriangolareSuperioreTest() {
		matriceOriginale = new MatriceTriangolareSuperiore(new int[][] {
			{1, 2, 3},
			{0, 5, 6},
			{0, 0, 9}
		});
		
		matriceTrasposta = matriceOriginale.accept(visitor);
		
		assertThat(matriceTrasposta).isNotSameAs(matriceOriginale)
							.isNotInstanceOf(MatriceTriangolareSuperiore.class)
							.isInstanceOf(MatriceTriangolareInferiore.class)
							.isEqualTo(new MatriceTriangolareInferiore(new int[][] {
								{1, 0, 0},
								{2, 5, 0},
								{3, 6, 9}
							}));
		assertThat(matriceTrasposta.accept(visitor)).isEqualTo(matriceOriginale);
	}
	
	@Test
	public void matriceTriangolareInferioreTest() {
		matriceOriginale = new MatriceTriangolareInferiore(new int[][] {
			{1, 0, 0},
			{4, 5, 0},
			{7, 8, 9}
		});
		
		matriceTrasposta = matriceOriginale.accept(visitor);
		
		assertThat(matriceTrasposta).isNotSameAs(matriceOriginale)
							.isNotInstanceOf(MatriceTriangolareInferiore.class)
							.isInstanceOf(MatriceTriangolareSuperiore.class)
							.isEqualTo(new MatriceTriangolareSuperiore(new int[][] {
								{1, 4, 7},
								{0, 5, 8},
								{0, 0, 9}
							}));
		assertThat(matriceTrasposta.accept(visitor)).isEqualTo(matriceOriginale);
	}
	
	@Test
	public void matriceRigaTest() {
		matriceOriginale = new MatriceRiga(new int[][] {
			{1, 2, 3}
		});
		
		matriceTrasposta = matriceOriginale.accept(visitor);
		
		assertThat(matriceTrasposta).isNotSameAs(matriceOriginale)
							.isNotInstanceOf(MatriceRiga.class)
							.isInstanceOf(MatriceColonna.class)
							.isEqualTo(new MatriceColonna(new int[][] {
								{1},
								{2},
								{3}
							}));
		assertThat(matriceTrasposta.accept(visitor)).isEqualTo(matriceOriginale);
	}
	
	@Test
	public void matriceColonnaTest() {
		matriceOriginale = new MatriceColonna(new int[][] {
			{1},
			{2},
			{3}
		});
		
		matriceTrasposta = matriceOriginale.accept(visitor);
		
		assertThat(matriceTrasposta).isNotSameAs(matriceOriginale)
							.isNotInstanceOf(MatriceColonna.class)
							.isInstanceOf(MatriceRiga.class)
							.isEqualTo(new MatriceRiga(new int[][] {
								{1, 2, 3},
							}));
		assertThat(matriceTrasposta.accept(visitor)).isEqualTo(matriceOriginale);
	}
	
	@Test
	public void matriceRettangolareGenerica() {
		matriceOriginale = new MatriceRettangolareGenerica(new int[][] {
			{1, 2},
			{3, 4},
			{5, 6}
		});
		
		matriceTrasposta = matriceOriginale.accept(visitor);
		
		assertThat(matriceTrasposta).hasSameClassAs(matriceOriginale)
							.isNotSameAs(matriceOriginale)
							.isEqualTo(new MatriceRettangolareGenerica(new int[][] {
								{1, 3, 5},
								{2, 4, 6}
							}));
		assertThat(matriceTrasposta.accept(visitor)).isEqualTo(matriceOriginale);
	}
	
	@Test
	public void matriceQuadrataGenericaTest() {
		matriceOriginale = new MatriceQuadrataGenerica(new int[][] {
			{1, 2, 3, 4},
			{5, 6, 7, 8},
			{9, 1, 2, 3},
			{4, 5, 6, 7}
		});
		
		matriceTrasposta = matriceOriginale.accept(visitor);
		
		assertThat(matriceTrasposta).hasSameClassAs(matriceOriginale)
							.isNotSameAs(matriceOriginale)
							.isEqualTo(new MatriceQuadrataGenerica(new int[][] {
								{1, 5, 9, 4},
								{2, 6, 1, 5},
								{3, 7, 2, 6},
								{4, 8, 3, 7}
							}));
	}
	
	@Test
	public void matriceQuadrataDimensioneDueTest() {
		matriceOriginale = new MatriceDimensioneDue(new int[][] {
			{1, 2},
			{3, 4}
		});
		
		matriceTrasposta = matriceOriginale.accept(visitor);
		
		assertThat(matriceTrasposta).hasSameClassAs(matriceOriginale)
							.isNotSameAs(matriceOriginale)
							.isEqualTo(new MatriceDimensioneDue(new int[][] {
								{1, 3},
								{2, 4}
							}));
		assertThat(matriceTrasposta.accept(visitor)).isEqualTo(matriceOriginale);
	}
	
	@Test
	public void matriceQuadrataDimensioneTre() {
		matriceOriginale = new MatriceDimensioneTre(new int[][] {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		});
		
		matriceTrasposta = matriceOriginale.accept(visitor);
		
		assertThat(matriceTrasposta).hasSameClassAs(matriceOriginale)
							.isNotSameAs(matriceOriginale)
							.isEqualTo(new MatriceDimensioneTre(new int[][] {
								{1, 4, 7},
								{2, 5, 8},
								{3, 6, 9}
							}));
		assertThat(matriceTrasposta.accept(visitor)).isEqualTo(matriceOriginale);
	}
	
	@Test
	public void traspostaDiTraspostaTest() {
		matriceOriginale = new MatriceDimensioneTre(new int[][] {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		});
		
		assertThat(matriceOriginale.accept(visitor).accept(visitor)).isEqualTo(matriceOriginale);
	}
}