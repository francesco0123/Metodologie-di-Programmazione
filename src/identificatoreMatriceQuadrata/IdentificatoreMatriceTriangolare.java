package identificatoreMatriceQuadrata;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Optional;
import identificatoreMatrice.AbstractIdentificatoreMatrice;
import matrice.AbstractMatrice;
import matrice.quadrata.MatriceDiagonale;
import matrice.quadrata.MatriceQuadrataNulla;
import matrice.quadrata.MatriceTriangolareInferiore;
import matrice.quadrata.MatriceTriangolareSuperiore;

public final class IdentificatoreMatriceTriangolare extends AbstractIdentificatoreMatrice {
	
	private Collection<Class<? extends AbstractMatrice>> precedenza = new HashSet<>(
											Arrays.asList(MatriceDiagonale.class, MatriceQuadrataNulla.class));
	
	public IdentificatoreMatriceTriangolare(AbstractIdentificatoreMatrice prossimoIdentificatore) {
		super(prossimoIdentificatore);
	}

	@Override
	public Optional<AbstractMatrice> identificaMatrice(int[][] matrice) {
		int righe = matrice.length;
		int colonne = matrice[0].length;
		if(righe == colonne) {
			boolean triangolareInferiore = isTriangolareInferiore(matrice);
			boolean triangolareSuperiore = isTriangolareSuperiore(matrice);
			if(triangolareInferiore && triangolareSuperiore) {
				Optional<AbstractMatrice> esito = super.identificaMatrice(matrice);
				if(esito.isPresent()) {
					return precedenza.contains(esito.get().getClass()) ? esito : 
														Optional.of(new MatriceTriangolareInferiore(matrice));
				}
				return Optional.of(new MatriceTriangolareInferiore(matrice));
			}
			if(triangolareInferiore || triangolareSuperiore) {
				return triangolareSuperiore ? Optional.of(new MatriceTriangolareSuperiore(matrice)) : 
														Optional.of(new MatriceTriangolareInferiore(matrice));
			}
		}
		return super.identificaMatrice(matrice);
	}	
	
	private boolean isTriangolareInferiore(int[][] matrice) {
		for(int riga = 0; riga < matrice.length - 1; riga++) {
			for(int colonna = riga + 1; colonna < matrice[0].length; colonna++) {
				if(matrice[riga][colonna] !=  0) {
					return false;
				}
			}
		}
		return true;
	}
	
	private boolean isTriangolareSuperiore(int[][] matrice) {
		for(int colonna = 0; colonna < matrice.length - 1; colonna++) {
			for(int riga = colonna + 1; riga < matrice[0].length; riga++) {
				if(matrice[riga][colonna] !=  0) {
					return false;
				}
			}
		}
		return true;
	}
}