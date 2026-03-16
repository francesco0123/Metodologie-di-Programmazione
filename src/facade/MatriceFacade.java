package facade;

import java.util.Objects;
import java.util.Optional;

import controlloSintassiMatrice.AbstractSintassiMatriceHandler;
import controlloSintassiMatrice.MatriceIncompletaHandler;
import controlloSintassiMatrice.MatriceSenzaParametriHandler;
import controlloSintassiMatrice.MatriceValoriPositiviHandler;
import identificatoreMatrice.AbstractIdentificatoreMatrice;
import identificatoreMatriceQuadrata.IdentificatoreMatriceDiagonale;
import identificatoreMatriceQuadrata.IdentificatoreMatriceQuadrataNulla;
import identificatoreMatriceQuadrata.IdentificatoreMatriceQuadrataGenerica;
import identificatoreMatriceQuadrata.IdentificatoreMatriceTriangolare;
import identificatoreMatriceRettangolare.IdentificatoreMatriceColonna;
import identificatoreMatriceRettangolare.IdentificatoreMatriceRettangolareGenerica;
import identificatoreMatriceRettangolare.IdentificatoreMatriceRettangolareNulla;
import identificatoreMatriceRettangolare.IdentificatoreMatriceRiga;
import matrice.AbstractMatrice;
import visitorMatrice.IVisitorMatrice;

public final class MatriceFacade { 

	private Optional<AbstractMatrice> matrice = Optional.empty();
	private AbstractSintassiMatriceHandler controllore = definisciControllore();
	private AbstractIdentificatoreMatrice identificatore;
	
	public void interpretaMatrice(int[][] matrice) throws IllegalArgumentException {
		if(!controllore.controlloSintassiMatrice(matrice)) {
			throw new IllegalArgumentException("Sintassi matrice errata");
		}
		identificatore = definisciIdentificatore(matrice);
		this.matrice = identificatore.identificaMatrice(matrice);
	}
	
	public <T> T calcola(IVisitorMatrice<T> visitor) throws NullPointerException, IllegalArgumentException {
		Objects.requireNonNull(visitor, "Specifica l'operazione da applicare alla matrice");
		return matrice.orElseThrow(() -> new IllegalArgumentException("Matrice non interpretata"))
														.accept(visitor);
	}
	
	private AbstractSintassiMatriceHandler definisciControllore() {
		return new MatriceIncompletaHandler(
					new MatriceValoriPositiviHandler(
						new MatriceSenzaParametriHandler(null)));
	}

	private AbstractIdentificatoreMatrice definisciIdentificatore(int[][] matrice) {
		return matrice.length == matrice[0].length ?
				new IdentificatoreMatriceQuadrataNulla(
					new IdentificatoreMatriceDiagonale(
						new IdentificatoreMatriceTriangolare(
							new IdentificatoreMatriceQuadrataGenerica(null))))
				:
				new IdentificatoreMatriceRettangolareGenerica(
					new IdentificatoreMatriceColonna(
						new IdentificatoreMatriceRettangolareNulla(
							new IdentificatoreMatriceRiga(null))));
	}
}