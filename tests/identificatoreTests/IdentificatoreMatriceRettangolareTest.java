package identificatoreTests;

import static org.assertj.core.api.Assertions.*;

import org.junit.Test;

import identificatoreMatrice.AbstractIdentificatoreMatrice;
import identificatoreMatriceRettangolare.IdentificatoreMatriceColonna;
import identificatoreMatriceRettangolare.IdentificatoreMatriceRettangolareGenerica;
import identificatoreMatriceRettangolare.IdentificatoreMatriceRettangolareNulla;
import identificatoreMatriceRettangolare.IdentificatoreMatriceRiga;
import matrice.rettangolare.MatriceColonna;
import matrice.rettangolare.MatriceRettangolareGenerica;
import matrice.rettangolare.MatriceRettangolareNulla;
import matrice.rettangolare.MatriceRiga;

public class IdentificatoreMatriceRettangolareTest {

	private int[][] matrice;
	private AbstractIdentificatoreMatrice identificatore = new IdentificatoreMatriceRettangolareGenerica( 
									new IdentificatoreMatriceColonna(
										new IdentificatoreMatriceRettangolareNulla(
											new IdentificatoreMatriceRiga(null))));

	@Test
	public void identificatoreMatriceRettangolareNullaTest() {
		matrice = new int[2][3];
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
												.isInstanceOf(MatriceRettangolareNulla.class);
		
		matrice = new int[1][3];
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
												.isInstanceOf(MatriceRettangolareNulla.class);
		
		matrice = new int[3][1];
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
												.isInstanceOf(MatriceRettangolareNulla.class);
	}
	
	@Test
	public void identificatoreMatriceRettangolareGenericaTest() {
		matrice = new int[][] {
			{1, 0, 3},
			{4, 0, 6}
		};
		
		assertThat(identificatore.identificaMatrice(matrice).get())
												.isInstanceOf(MatriceRettangolareGenerica.class);
		
		matrice = new int[][] {
			{1, 0},
			{3, 4},
			{0, 6}
		};
		
		assertThat(identificatore.identificaMatrice(matrice).get())
												.isInstanceOf(MatriceRettangolareGenerica.class);
		matrice = new int[2][3];
		identificatore =  new IdentificatoreMatriceColonna(
								new IdentificatoreMatriceRiga(
									new IdentificatoreMatriceRettangolareGenerica(null)));
		
		assertThat(identificatore.identificaMatrice(matrice).get())
												.isInstanceOf(MatriceRettangolareGenerica.class);
		
		matrice = new int[][] {
			{1, 2, 3}
		};
		
		identificatore = new IdentificatoreMatriceColonna(
							new IdentificatoreMatriceRettangolareNulla(
								new IdentificatoreMatriceRettangolareGenerica(null)));
		
		assertThat(identificatore.identificaMatrice(matrice).get())
												.isInstanceOf(MatriceRettangolareGenerica.class);
		
		matrice = new int[][] {
			{1},
			{2},
			{3}
		};
		
		identificatore = new IdentificatoreMatriceRiga(
							new IdentificatoreMatriceRettangolareNulla(
								new IdentificatoreMatriceRettangolareGenerica(null)));
		
		assertThat(identificatore.identificaMatrice(matrice).get())
												.isInstanceOf(MatriceRettangolareGenerica.class);
	}
	
	@Test
	public void identificatoreMatriceRigaTest() {
		matrice = new int[][] {
			{1, 2, 3}
		};
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
												.isInstanceOf(MatriceRiga.class);
	}
	
	@Test
	public void identificatoreMatriceColonnaTest() {
		matrice = new int[][] {
			{1},
			{2}, 
			{3}
		};
		
		assertThat(identificatore.identificaMatrice(matrice)).get()
												.isInstanceOf(MatriceColonna.class);
	}
	
	@Test
	public void identificatoreVuotoTest() {
		matrice = new int[][] {
			{1, 0},
			{3, 4}
		};		

		assertThat(identificatore.identificaMatrice(matrice)).isEmpty();
		
		matrice = new int[3][3];		

		assertThat(identificatore.identificaMatrice(matrice)).isEmpty();
	}
}