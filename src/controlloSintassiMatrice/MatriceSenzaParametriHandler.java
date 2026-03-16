package controlloSintassiMatrice;

public final class MatriceSenzaParametriHandler extends AbstractSintassiMatriceHandler {

	public MatriceSenzaParametriHandler(AbstractSintassiMatriceHandler handlerSuccessivo) {
		super(handlerSuccessivo);
	}

	@Override
	public boolean controlloSintassiMatrice(int[][] matrice) {
		if(matrice != null && matrice.length > 0) {
			for(int riga = 0; riga < matrice.length ; riga++) {
				if(matrice[riga] == null || matrice[riga].length == 0) {
					return false;
				}
			}
			return super.controlloSintassiMatrice(matrice);
		}
		return false;
	}
}