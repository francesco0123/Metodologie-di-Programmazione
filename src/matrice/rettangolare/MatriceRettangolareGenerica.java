package matrice.rettangolare;

import matrice.AbstractMatriceRettangolare;
import visitorMatrice.IVisitorMatrice;

public final class MatriceRettangolareGenerica extends AbstractMatriceRettangolare {

	public MatriceRettangolareGenerica(int[][] matrice) {
		super(matrice);
	}

	@Override
	public <T> T accept(IVisitorMatrice<T> visitor) {
		return visitor.visitMatriceRettangolareGenerica(this);
	}
}