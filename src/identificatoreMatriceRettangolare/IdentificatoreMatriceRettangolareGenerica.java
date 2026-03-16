package identificatoreMatriceRettangolare;

import java.util.Optional;
import identificatoreMatrice.AbstractIdentificatoreMatrice;
import matrice.AbstractMatrice;
import matrice.rettangolare.MatriceRettangolareGenerica;

public final class IdentificatoreMatriceRettangolareGenerica extends AbstractIdentificatoreMatrice {
	
	public IdentificatoreMatriceRettangolareGenerica(AbstractIdentificatoreMatrice prossimoIdentificatore) {
		super(prossimoIdentificatore);
	}

	@Override
	public Optional<AbstractMatrice> identificaMatrice(int[][] matrice) {
		if(matrice.length != matrice[0].length) {
			Optional<AbstractMatrice> esito = super.identificaMatrice(matrice);
			return esito.isPresent() ? esito : Optional.of(new MatriceRettangolareGenerica(matrice));
		}
		return super.identificaMatrice(matrice);
	}
}