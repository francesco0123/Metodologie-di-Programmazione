package identificatoreMatriceRettangolare;

import java.util.Optional;
import identificatoreMatrice.AbstractIdentificatoreMatrice;
import matrice.AbstractMatrice;
import matrice.rettangolare.MatriceRettangolareNulla;

public final class IdentificatoreMatriceRettangolareNulla extends AbstractIdentificatoreMatrice {
	
	public IdentificatoreMatriceRettangolareNulla(AbstractIdentificatoreMatrice prossimoIdentificatore) {
		super(prossimoIdentificatore);
	}
	
	@Override
	public Optional<AbstractMatrice> identificaMatrice(int[][] matrice) {
		int righe = matrice.length;
		int colonne = matrice[0].length;
		if(righe != colonne) {
			for(int riga = 0; riga < righe; riga++) {
				for(int colonna = 0; colonna < colonne; colonna++) {
					if(matrice[riga][colonna] != 0) {
						return super.identificaMatrice(matrice);
					}
				}
			}
			return Optional.of(new MatriceRettangolareNulla(matrice));			
		}
		return super.identificaMatrice(matrice);
	}
}