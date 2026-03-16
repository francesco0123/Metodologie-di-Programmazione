package identificatoreMatrice;

import java.util.Optional;
import matrice.AbstractMatrice;

public abstract class AbstractIdentificatoreMatrice {
	private AbstractIdentificatoreMatrice identificatoreSuccessivo;

	protected AbstractIdentificatoreMatrice(AbstractIdentificatoreMatrice prossimoIdentificatore) {
		this.identificatoreSuccessivo = prossimoIdentificatore;
	}   
	
	public Optional<AbstractMatrice> identificaMatrice(int[][] matrice) {
		if(identificatoreSuccessivo != null) {
			return identificatoreSuccessivo.identificaMatrice(matrice);
		}
		return Optional.empty();
	}
}