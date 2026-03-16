package matrice.rettangolare;

import matrice.AbstractMatriceRettangolare;
import visitorMatrice.IVisitorMatrice;

public final class MatriceRettangolareNulla extends AbstractMatriceRettangolare {

	public MatriceRettangolareNulla(int[][] matrice) {
		super(matrice);
	}

	@Override
	public <T> T accept(IVisitorMatrice<T> visitor) {
		return visitor.visitMatriceRettangolareNulla(this);
	}
}