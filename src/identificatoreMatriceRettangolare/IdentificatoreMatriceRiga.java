package identificatoreMatriceRettangolare;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import identificatoreMatrice.AbstractIdentificatoreMatrice;
import matrice.AbstractMatrice;
import matrice.rettangolare.MatriceRettangolareNulla;
import matrice.rettangolare.MatriceRiga;

public final class IdentificatoreMatriceRiga extends AbstractIdentificatoreMatrice {

	private List<Class<? extends AbstractMatrice>> precedenza = new ArrayList<>(
																	Arrays.asList(MatriceRettangolareNulla.class));
	
	public IdentificatoreMatriceRiga(AbstractIdentificatoreMatrice prossimoIdentificatore) {
		super(prossimoIdentificatore);
	}

	@Override
	public Optional<AbstractMatrice> identificaMatrice(int[][] matrice) {
		if(matrice.length == 1 && matrice[0].length > 1) {
			Optional<AbstractMatrice> esito = super.identificaMatrice(matrice);
			if(esito.isPresent()) {
				return precedenza.contains(esito.getClass()) ? esito : Optional.of(new MatriceRiga(matrice));
			}
			return Optional.of(new MatriceRiga(matrice));
		}
		return super.identificaMatrice(matrice);
	}
}