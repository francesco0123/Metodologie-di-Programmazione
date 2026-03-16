package controlloSintassiMatrice;

import java.util.Objects;

public final class MatriceIncompletaHandler extends AbstractSintassiMatriceHandler {
	
	public MatriceIncompletaHandler(AbstractSintassiMatriceHandler handler) {
		super(handler);
	}
	
	@Override
	public boolean controlloSintassiMatrice(int[][] matrice) {
		boolean esito = super.controlloSintassiMatrice(matrice);
		if(esito) {
			Objects.requireNonNull(matrice, "La matrice non deve essere null");
			int numeroColonnePrimaRiga = 0;
			for(int riga = 0; riga < matrice.length; riga++) {
				Objects.requireNonNull(matrice[riga], "La riga "+ riga + " non deve essere null");
				if(numeroColonnePrimaRiga == 0) {
					numeroColonnePrimaRiga = matrice[riga].length;						
				} else if(matrice[riga].length != numeroColonnePrimaRiga){
					return false;
				}
			}
			return true;
		}
		return esito;
	}
}