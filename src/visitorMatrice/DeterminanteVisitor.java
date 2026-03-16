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

public final class DeterminanteVisitor implements IVisitorMatrice<Integer>{

	@Override
	public Integer visitMatriceQuadrataGenerica(MatriceQuadrataGenerica matriceGenerica) {
		int somma = 0;
		int[][] matrice = matriceGenerica.getMatrice();
		int righeMatrice = matriceGenerica.getRighe();
		if(righeMatrice == 1)
			return matrice[0][0];
		if(righeMatrice == 2)
			return new MatriceDimensioneDue(matrice).accept(this);
		if(righeMatrice == 3)
			return new MatriceDimensioneTre(matrice).accept(this);
		int[] zeriPerRiga = calcolaZeriPerRiga(matriceGenerica);
		int indiceRigaPiuZeri = indiceValoreMassimo(zeriPerRiga);
		int valoreRigaPiuZeri = zeriPerRiga[indiceRigaPiuZeri];
		int[] zeriPerColonna = zeriPerColonna(matriceGenerica);
		int indiceColonnaPiuZeri = indiceValoreMassimo(zeriPerColonna);
		int valoreColonnaPiuZeri = zeriPerColonna[indiceColonnaPiuZeri];
		if(valoreColonnaPiuZeri <= valoreRigaPiuZeri) {
			int rigaRiferimento = indiceRigaPiuZeri;
			for(int colonnaDaEvitare = 0; colonnaDaEvitare < righeMatrice; colonnaDaEvitare++) {
				int elementoRigaColonna = matrice[rigaRiferimento][colonnaDaEvitare];
				if(elementoRigaColonna != 0) {
					int segno = (int) Math.pow(-1, rigaRiferimento + colonnaDaEvitare);
					int[][] matriceRidotta = new int[matrice.length - 1][matrice.length - 1];
					int contatoreMatriceRidottaRiga = 0;
					for(int riga = 0; riga < matrice.length; riga ++) {
						if(riga != rigaRiferimento) {
							int contatoreMatriceRidottaColonna = 0;
							for(int colonna = 0; colonna < matrice.length; colonna ++) {
								if(colonna != colonnaDaEvitare) {
									matriceRidotta[contatoreMatriceRidottaRiga][contatoreMatriceRidottaColonna++]=matrice[riga][colonna];
								}
							}
							contatoreMatriceRidottaRiga++;
						}
					}
					int determinanteMatriceRidotta = visitMatriceQuadrataGenerica(new MatriceQuadrataGenerica(matriceRidotta));
					somma += elementoRigaColonna * segno * determinanteMatriceRidotta;
				}
			}
		} else {
			int colonnaRiferimento = indiceColonnaPiuZeri;
			for(int rigaDaEvitare = 0; rigaDaEvitare < righeMatrice; rigaDaEvitare++) {
				int elementoRigaColonna = matrice[rigaDaEvitare][colonnaRiferimento];
				if(elementoRigaColonna != 0) {
					int segno = (int) Math.pow(-1, colonnaRiferimento + rigaDaEvitare);
					int[][] matriceRidotta = new int[matrice.length - 1][matrice.length - 1];
					int contatoreMatriceRidottaRiga = 0;
					for(int riga = 0; riga < matrice.length; riga ++) {
						if(riga != rigaDaEvitare) {
							int contatoreMatriceRidottaColonna = 0;
							for(int colonna = 0; colonna < matrice.length; colonna ++) {
								if(colonna != colonnaRiferimento) {
									matriceRidotta[contatoreMatriceRidottaRiga][contatoreMatriceRidottaColonna++]=matrice[riga][colonna];
								}
							}
							contatoreMatriceRidottaRiga++;
						}
					}
					int determinanteMatriceRidotta = visitMatriceQuadrataGenerica(new MatriceQuadrataGenerica(matriceRidotta));
					somma += elementoRigaColonna * segno * determinanteMatriceRidotta;
				}
			}
		}
		return somma;
	}
	
	private int[] calcolaZeriPerRiga(AbstractMatrice matrice) {
		int[] arrayZeri = new int[matrice.getRighe()];
		for(int riga = 0; riga < matrice.getRighe(); riga++) {
			int contatoreZeri = 0;
			for(int colonna = 0; colonna < matrice.getColonne(); colonna++) {
				if(matrice.getValore(riga, colonna) == 0)
					arrayZeri[riga] = contatoreZeri++;
			}
		}
		return arrayZeri;
	}
	
	private int indiceValoreMassimo(int[] array) {
		int indiceValoreMassimo = 0;
		for(int posizione = 0; posizione < array.length; posizione++) {
			if(array[posizione] == array.length) {
				return posizione;
			}
			if(array[posizione] > indiceValoreMassimo) {
				indiceValoreMassimo = posizione;
			}
		}
		return indiceValoreMassimo;
	}
	
	private int[] zeriPerColonna(AbstractMatrice matrice) {
		int[] arrayZeri = new int[matrice.getRighe()];
		for(int colonna = 0; colonna < matrice.getRighe(); colonna++) {
			int contatoreZeri = 0;
			for(int riga = 0; riga < matrice.getColonne(); riga++) {
				if(matrice.getValore(riga, colonna) == 0)
					arrayZeri[colonna] = contatoreZeri++;
			}
		}
		return arrayZeri;
	}

	@Override
	public Integer visitMatriceDimensioneDue(MatriceDimensioneDue matriceQuadrataRango2) {
		return matriceQuadrataRango2.getValore(0, 0) * matriceQuadrataRango2.getValore(1, 1) - 
				matriceQuadrataRango2.getValore(0, 1) * matriceQuadrataRango2.getValore(1, 0);
	}
	
	@Override
	public Integer visitMatriceDimensioneTre(MatriceDimensioneTre matriceQuadrataRango3) {
		int[][] matriceSarrus = new int[3][5];
		for(int riga = 0; riga < matriceSarrus.length; riga++) {
			int colonna = 0;
			while(colonna < 3) {
				matriceSarrus[riga][colonna] = matriceQuadrataRango3.getValore(riga, colonna);
				colonna++;
				if(colonna == 3) {
					matriceSarrus[riga][colonna] = matriceQuadrataRango3.getValore(riga, colonna - 3);
					matriceSarrus[riga][colonna + 1] = matriceQuadrataRango3.getValore(riga, colonna - 2);
				}
			}
		}
		int sommeDiagonaliPrincipali = 0;
		int sommeDiagonaliSecondarie = 0;
		for(int colonna = 0; colonna < matriceSarrus.length; colonna++) {
			int riga = 0;
			sommeDiagonaliPrincipali += matriceSarrus[riga][colonna] * matriceSarrus[riga + 1][colonna + 1] * matriceSarrus[riga + 2][colonna + 2];
			sommeDiagonaliSecondarie += matriceSarrus[riga][4 - colonna] * matriceSarrus[riga + 1][4 - colonna - 1] * matriceSarrus[riga + 2][4 - colonna - 2];
		}
		return sommeDiagonaliPrincipali - sommeDiagonaliSecondarie;
	}

	@Override
	public Integer visitMatriceQuadrataNulla(MatriceQuadrataNulla matriceNulla) {
		return 0;
	}

	@Override
	public Integer visitMatriceQuadrataDiagonale(MatriceDiagonale matriceDiagonale) {
		int prodotto = 1;
		for(int riga = 0; riga < matriceDiagonale.getRighe(); riga++) {
			prodotto *= matriceDiagonale.getValore(riga, riga);
		}
		return prodotto;
	}

	@Override
	public Integer visitMatriceQuadrataTriangolareInferiore(MatriceTriangolareInferiore matriceTriangolareInferiore) {
		int prodotto = 1;
		for(int riga = 0; riga < matriceTriangolareInferiore.getRighe(); riga++) {
			prodotto *= matriceTriangolareInferiore.getValore(riga, riga);
		}
		return prodotto;
	}

	@Override
	public Integer visitMatriceQuadrataTriangolareSuperiore(MatriceTriangolareSuperiore matriceTriangolareSuperiore) {
		int prodotto = 1;
		for(int riga = 0; riga < matriceTriangolareSuperiore.getRighe(); riga++) {
			prodotto *= matriceTriangolareSuperiore.getValore(riga, riga);
		}
		return prodotto;
	}

	@Override
	public Integer visitMatriceRettangolareGenerica(MatriceRettangolareGenerica matriceRettangolareGenerica) {
		throw new UnsupportedOperationException("Operazione scalare non applicabile per matrici rettangolari");
	}

	@Override
	public Integer visitMatriceRettangolareNulla(MatriceRettangolareNulla matriceRettangolareNulla) {
		throw new UnsupportedOperationException("Operazione scalare non applicabile per matrici rettangolari");
	}

	@Override
	public Integer visitMatriceRiga(MatriceRiga matriceRiga) {
		throw new UnsupportedOperationException("Operazione scalare non applicabile per matrici riga");
	}

	@Override
	public Integer visitMatriceColonna(MatriceColonna matriceColonna) {
		throw new UnsupportedOperationException("Operazione scalare non applicabile per matrici colonna");
	}
}