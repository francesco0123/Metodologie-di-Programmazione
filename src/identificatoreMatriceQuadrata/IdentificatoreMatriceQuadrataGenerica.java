package identificatoreMatriceQuadrata;

import java.util.Optional;

import identificatoreMatrice.AbstractIdentificatoreMatrice;
import matrice.AbstractMatrice;
import matrice.quadrata.MatriceDimensioneDue;
import matrice.quadrata.MatriceDimensioneTre;
import matrice.quadrata.MatriceQuadrataGenerica;

public final class IdentificatoreMatriceQuadrataGenerica extends AbstractIdentificatoreMatrice {

	public IdentificatoreMatriceQuadrataGenerica(AbstractIdentificatoreMatrice prossimoIdentificatore) {
		super(prossimoIdentificatore);
	}
	
	@Override
	public Optional<AbstractMatrice> identificaMatrice(int[][] matrice) {
		int righe = matrice.length;
		int colonne = matrice[0].length;
		if(righe == colonne) {
			Optional<AbstractMatrice> esito = super.identificaMatrice(matrice);
			if(!esito.isPresent()) {
				if(righe == 2) {
					return Optional.of(new MatriceDimensioneDue(matrice));
				}
				if(righe == 3) {
					return Optional.of(new MatriceDimensioneTre(matrice));
				}
				return Optional.of(new MatriceQuadrataGenerica(matrice));
			}
			return esito;
		}
		return super.identificaMatrice(matrice);
	}
}