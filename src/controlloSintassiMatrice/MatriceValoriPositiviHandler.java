package controlloSintassiMatrice;

import java.util.Objects;

public final class MatriceValoriPositiviHandler extends AbstractSintassiMatriceHandler {

	public MatriceValoriPositiviHandler(AbstractSintassiMatriceHandler handlerSuccessivo) {
		super(handlerSuccessivo);
	}
	
	@Override
	public boolean controlloSintassiMatrice(int[][] matrice) {
		boolean esito = super.controlloSintassiMatrice(matrice);
		if(esito) {
			Objects.requireNonNull(matrice, "La matrice non deve essere null");
			for(int riga = 0; riga < matrice.length; riga++) {
				Objects.requireNonNull(matrice[riga], "La riga " + riga + " non deve essere null");
				for(int colonna = 0; colonna < matrice[riga].length; colonna++) {
					if(matrice[riga][colonna] < 0) {
						return false;
					}
				}
			}			
			return true;
		}
		return false;
	}
}