package visitorMatrice;

import matrice.AbstractMatrice;
import matrice.quadrata.MatriceDiagonale;
import matrice.quadrata.MatriceQuadrataGenerica;
import matrice.quadrata.MatriceQuadrataNulla;
import matrice.quadrata.MatriceDimensioneDue;
import matrice.quadrata.MatriceDimensioneTre;
import matrice.quadrata.MatriceTriangolareInferiore;
import matrice.quadrata.MatriceTriangolareSuperiore;
import matrice.rettangolare.MatriceColonna;
import matrice.rettangolare.MatriceRettangolareGenerica;
import matrice.rettangolare.MatriceRettangolareNulla;
import matrice.rettangolare.MatriceRiga;

public final class TraspostaVisitor implements IVisitorMatrice<AbstractMatrice> {

	@Override
	public MatriceQuadrataGenerica visitMatriceQuadrataGenerica(MatriceQuadrataGenerica matriceGenerica) {
		int[][] matrice = new int[matriceGenerica.getRighe()][matriceGenerica.getColonne()];
		for(int riga = 0; riga < matrice.length; riga ++) {  
			matrice[riga][riga] = matriceGenerica.getValore(riga, riga);
			int colonna = riga + 1;
			while(colonna < matrice[0].length) {
				matrice[riga][colonna] = matriceGenerica.getValore(colonna, riga);
				matrice[colonna][riga] = matriceGenerica.getValore(riga, colonna);				
				colonna ++;
			}
		}
		return new MatriceQuadrataGenerica(matrice);
	}
	
	@Override
	public MatriceDimensioneDue visitMatriceDimensioneDue(MatriceDimensioneDue matriceQuadrataRango2) {
		int[][] matrice = new int[2][2];
		matrice[0][0] = matriceQuadrataRango2.getValore(0, 0);
		matrice[0][1] = matriceQuadrataRango2.getValore(1, 0);
		matrice[1][0] = matriceQuadrataRango2.getValore(0, 1);
		matrice[1][1] = matriceQuadrataRango2.getValore(1, 1);
		return new MatriceDimensioneDue(matrice);
	}
	
	@Override
	public MatriceDimensioneTre visitMatriceDimensioneTre(MatriceDimensioneTre matriceQuadrataRango3) {	
		int[][] matrice = new int[3][3];
		for(int riga = 0; riga < 3; riga ++) {  
			matrice[riga][riga] = matriceQuadrataRango3.getValore(riga, riga);
			int colonna = riga + 1;
			while(colonna < 3) {
				matrice[riga][colonna] = matriceQuadrataRango3.getValore(colonna, riga);
				matrice[colonna][riga] = matriceQuadrataRango3.getValore(riga, colonna);				
				colonna ++;
			}
		}
		return new MatriceDimensioneTre(matrice);
	}

	@Override
	public MatriceQuadrataNulla visitMatriceQuadrataNulla(MatriceQuadrataNulla matriceNulla) {
		return matriceNulla;
	}

	@Override
	public MatriceDiagonale visitMatriceQuadrataDiagonale(MatriceDiagonale matriceDiagonale) {
		return matriceDiagonale;
	}

	@Override
	public MatriceTriangolareSuperiore visitMatriceQuadrataTriangolareInferiore(MatriceTriangolareInferiore matriceTriangolareInferiore) {
		int[][] matrice = new int[matriceTriangolareInferiore.getRighe()][matriceTriangolareInferiore.getColonne()];
		for(int riga = 0; riga < matrice.length; riga++) {
			matrice[riga][riga] = matriceTriangolareInferiore.getValore(riga, riga);
			int colonna = riga + 1;
			while(colonna < matrice[0].length) {
				matrice[riga][colonna] = matriceTriangolareInferiore.getValore(colonna, riga);
				colonna++;
			}
		}
		return new MatriceTriangolareSuperiore(matrice);
	}

	@Override
	public MatriceTriangolareInferiore visitMatriceQuadrataTriangolareSuperiore(MatriceTriangolareSuperiore matriceTriangolareSuperiore) {
		int[][] matrice = new int[matriceTriangolareSuperiore.getRighe()][matriceTriangolareSuperiore.getColonne()];
		for(int riga = 0; riga < matrice.length; riga++) {
			matrice[riga][riga] = matriceTriangolareSuperiore.getValore(riga, riga);
			int colonna = riga + 1;
			while(colonna < matrice[0].length) {
				matrice[colonna][riga] = matriceTriangolareSuperiore.getValore(riga,colonna);
				colonna++;
			}
		}
		return new MatriceTriangolareInferiore(matrice);
	}

	@Override
	public MatriceColonna visitMatriceRiga(MatriceRiga matriceRiga) {
		int[][] matrice = new int[matriceRiga.getColonne()][1];
		for(int riga = 0; riga < matrice.length; riga++) {
			matrice[riga][0] = matriceRiga.getValore(0, riga);
		}
		return new MatriceColonna(matrice);
	}

	@Override
	public MatriceRiga visitMatriceColonna(MatriceColonna matriceColonna) {
		int[][] matrice = new int[1][matriceColonna.getRighe()];
		for(int colonna = 0; colonna < matrice[0].length; colonna++) {
			matrice[0][colonna] = matriceColonna.getValore(colonna, 0);
		}
		return new MatriceRiga(matrice);
	}

	@Override
	public MatriceRettangolareNulla visitMatriceRettangolareNulla(MatriceRettangolareNulla matriceNulla) {
		return new MatriceRettangolareNulla(new int[matriceNulla.getColonne()][matriceNulla.getRighe()]);
	}

	@Override
	public MatriceRettangolareGenerica visitMatriceRettangolareGenerica(MatriceRettangolareGenerica matriceClassica) {
		int[][] matrice = new int[matriceClassica.getColonne()][matriceClassica.getRighe()];
		for(int colonna = 0; colonna < matriceClassica.getColonne(); colonna++) {
			int riga = 0;
			while(riga < matriceClassica.getRighe()) {
				matrice[colonna][riga] = matriceClassica.getValore(riga, colonna);
				riga++;
			}
		}
		return new MatriceRettangolareGenerica(matrice);
	}
}