package identificatoreMatriceRettangolare;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import identificatoreMatrice.AbstractIdentificatoreMatrice;
import matrice.AbstractMatrice;
import matrice.rettangolare.MatriceColonna;
import matrice.rettangolare.MatriceRettangolareNulla;

public final class IdentificatoreMatriceColonna extends AbstractIdentificatoreMatrice {

	private List<Class<? extends AbstractMatrice>> precedenza = new ArrayList<>(
																	Arrays.asList(MatriceRettangolareNulla.class));

	public IdentificatoreMatriceColonna(AbstractIdentificatoreMatrice prossimoIdentificatore) {
		super(prossimoIdentificatore);
	}

	@Override
	public Optional<AbstractMatrice> identificaMatrice(int[][] matrice) {
		if(matrice[0].length == 1 && matrice.length > 1) {
			Optional<AbstractMatrice> esito = super.identificaMatrice(matrice);
			if(esito.isPresent()) {
				return precedenza.contains(esito.get().getClass()) ? esito : Optional.of(new MatriceColonna(matrice));
			}
			return Optional.of(new MatriceColonna(matrice));
		}
		return super.identificaMatrice(matrice);
	}
}