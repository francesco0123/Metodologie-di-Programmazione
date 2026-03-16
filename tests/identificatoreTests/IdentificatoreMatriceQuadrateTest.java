package identificatoreTests;

import static org.assertj.core.api.Assertions.*;
import org.junit.Test;

import identificatoreMatrice.AbstractIdentificatoreMatrice;
import identificatoreMatriceQuadrata.IdentificatoreMatriceDiagonale;
import identificatoreMatriceQuadrata.IdentificatoreMatriceQuadrataNulla;
import identificatoreMatriceQuadrata.IdentificatoreMatriceQuadrataGenerica;
import identificatoreMatriceQuadrata.IdentificatoreMatriceTriangolare;
import matrice.quadrata.MatriceDiagonale;
import matrice.quadrata.MatriceDimensioneDue;
import matrice.quadrata.MatriceDimensioneTre;
import matrice.quadrata.MatriceQuadrataGenerica;
import matrice.quadrata.MatriceQuadrataNulla;
import matrice.quadrata.MatriceTriangolareInferiore;
import matrice.quadrata.MatriceTriangolareSuperiore;

public class IdentificatoreMatriceQuadrateTest {
	
	private int[][] matrice;
	private AbstractIdentificatoreMatrice identificatore;
	
	@Test
	public void identificaMatriceNullaTest() {
		matrice = new int[2][2];
		identificatore = new IdentificatoreMatriceQuadrataNulla(null);
		
		assertThat(identificatore.identificaMatrice(matrice)).isNotEmpty()
											.get()
											.isInstanceOf(MatriceQuadrataNulla.class);
		
		identificatore = new IdentificatoreMatriceTriangolare(
							new IdentificatoreMatriceQuadrataNulla(null));

		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceQuadrataNulla.class);
		
		identificatore = new IdentificatoreMatriceDiagonale(
							new IdentificatoreMatriceQuadrataNulla(null));
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceQuadrataNulla.class);
		
		identificatore = new IdentificatoreMatriceTriangolare( 
							new IdentificatoreMatriceDiagonale(
								new IdentificatoreMatriceQuadrataNulla(null)));
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceQuadrataNulla.class);
		
		identificatore = new IdentificatoreMatriceQuadrataGenerica(
							new IdentificatoreMatriceTriangolare( 
								new IdentificatoreMatriceDiagonale(
									new IdentificatoreMatriceQuadrataNulla(null))));
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceQuadrataNulla.class);
	}
	
	@Test
	public void identificaMatriceDiagonaleTest() {
		matrice = new int[2][2];
		identificatore = new IdentificatoreMatriceDiagonale(null);
		
		assertThat(identificatore.identificaMatrice(matrice)).isNotEmpty()
											.get()
											.isInstanceOf(MatriceDiagonale.class);
		
		identificatore = new IdentificatoreMatriceTriangolare(
							new IdentificatoreMatriceDiagonale(null));
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceDiagonale.class);
		
		identificatore = new IdentificatoreMatriceDiagonale(
							new IdentificatoreMatriceTriangolare(null));

		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceDiagonale.class);
		
		identificatore = new IdentificatoreMatriceTriangolare( 
							new IdentificatoreMatriceDiagonale(
								new IdentificatoreMatriceQuadrataGenerica(null)));
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceDiagonale.class);
		
		matrice = new int[][] {
			{1, 0, 0},
			{0, 5, 0},
			{0, 0, 9}
		};
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceDiagonale.class);
	}
	
	@Test
	public void identificaMatriceTriangolareTest() {
		matrice = new int[2][2];
		identificatore = new IdentificatoreMatriceTriangolare(null);
		
		assertThat(identificatore.identificaMatrice(matrice)).isPresent()
											.get()
											.isInstanceOf(MatriceTriangolareInferiore.class);
		
		matrice = new int[][] {
			{1, 2, 3},
			{0, 5, 6},
			{0, 0, 9}
		};
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceTriangolareSuperiore.class);
		
		identificatore = new IdentificatoreMatriceTriangolare(
							new IdentificatoreMatriceQuadrataGenerica(null));
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceTriangolareSuperiore.class);
		
		matrice = new int[][] {
			{1, 0, 0},
			{4, 5, 0},
			{7, 8, 9}
		};
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceTriangolareInferiore.class);
	}
	
	@Test
	public void identificatoreMatriceGenericaTest() {
		matrice = new int[2][2];
		identificatore = new IdentificatoreMatriceQuadrataGenerica(null);
		
		assertThat(identificatore.identificaMatrice(matrice)).isPresent()
											.get()
											.isInstanceOf(MatriceDimensioneDue.class);
		
		matrice = new int[][] {
			{0, 2, 0},
			{4, 5, 0},
			{0, 8, 9}
		};
		
		identificatore = new IdentificatoreMatriceQuadrataGenerica(
							new IdentificatoreMatriceTriangolare( 
								new IdentificatoreMatriceDiagonale(
									new IdentificatoreMatriceQuadrataNulla(null))));
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceDimensioneTre.class);
		
		matrice = new int[][]{
			{0, 2, 0, 4},
			{5, 6, 7, 0},
			{9, 1, 0, 3},
			{0, 0, 0, 0}
		};
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
											.isInstanceOf(MatriceQuadrataGenerica.class);
		
	}
	
	@Test
	public void identificatoreVuotoTest() {
		matrice = new int[2][3];
		identificatore = new IdentificatoreMatriceQuadrataGenerica(
							new IdentificatoreMatriceTriangolare( 
								new IdentificatoreMatriceDiagonale(
									new IdentificatoreMatriceQuadrataNulla(null))));
		
		assertThat(identificatore.identificaMatrice(matrice)).isEmpty();
		
		matrice = new int[][]{
			{0, 2, 0, 4},
			{5, 6, 7, 0},
			{9, 1, 0, 3},
			{0, 0, 0, 0}
		};
		
		identificatore = new IdentificatoreMatriceQuadrataNulla(
							new IdentificatoreMatriceDiagonale(
								new IdentificatoreMatriceTriangolare(null)));
		
		assertThat(identificatore.identificaMatrice(matrice)).isEmpty();
	}
}