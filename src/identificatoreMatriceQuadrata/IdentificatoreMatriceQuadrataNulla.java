package identificatoreMatriceQuadrata;

import java.util.Optional;
import identificatoreMatrice.AbstractIdentificatoreMatrice;
import matrice.AbstractMatrice;
import matrice.quadrata.MatriceQuadrataNulla;

public final class IdentificatoreMatriceQuadrataNulla extends AbstractIdentificatoreMatrice {

	public IdentificatoreMatriceQuadrataNulla(AbstractIdentificatoreMatrice prossimoIdentificatore) {
		super(prossimoIdentificatore);
	}
	
	@Override
	public Optional<AbstractMatrice> identificaMatrice(int[][] matrice) {
		int righe = matrice.length;
		int colonne = matrice[0].length;
		if(righe == colonne) {
			for(int indiceFisso = 0; indiceFisso < righe; indiceFisso++) {
				int indiceMobile = 0;
				while(indiceMobile < righe) {
					if(matrice[indiceFisso][indiceMobile] != 0) {
						return super.identificaMatrice(matrice);
					}
					indiceMobile++;
				}
			}
			return Optional.of(new MatriceQuadrataNulla(matrice)); 
		}
		return super.identificaMatrice(matrice);
	}
}