package identificatoreMatriceQuadrata;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Optional;
import identificatoreMatrice.AbstractIdentificatoreMatrice;
import matrice.AbstractMatrice;
import matrice.quadrata.MatriceDiagonale;
import matrice.quadrata.MatriceQuadrataNulla;

public final class IdentificatoreMatriceDiagonale extends AbstractIdentificatoreMatrice {

	private Collection<Class<? extends AbstractMatrice>> precedenza = new HashSet<>(
																	Arrays.asList(MatriceQuadrataNulla.class));
	
	public IdentificatoreMatriceDiagonale(AbstractIdentificatoreMatrice prossimoIdentificatore) {
		super(prossimoIdentificatore);
	}

	@Override
	public Optional<AbstractMatrice> identificaMatrice(int[][] matrice) {
		int righe = matrice.length;
		int colonne = matrice[0].length;
		if(righe == colonne) {
			boolean isDiagonaleZero = true;
			for(int indiceFisso = 0; indiceFisso < righe; indiceFisso++) {
				if(matrice[indiceFisso][indiceFisso] != 0) {
					isDiagonaleZero = false;
				}
				int indiceMobile = indiceFisso + 1;
				while(indiceMobile < righe) {
					if(matrice[indiceFisso][indiceMobile] != 0 || matrice[indiceMobile][indiceFisso] != 0) {
						return super.identificaMatrice(matrice);
					}
					indiceMobile++;
				}
			}
			if(isDiagonaleZero) {
				Optional<AbstractMatrice> esito = super.identificaMatrice(matrice);
				if(esito.isPresent()) {
					return precedenza.contains(esito.get().getClass()) ? esito : Optional.of(new MatriceDiagonale(matrice));   
				}
			}
			return Optional.of(new MatriceDiagonale(matrice));
		}
		return super.identificaMatrice(matrice);
	}
}