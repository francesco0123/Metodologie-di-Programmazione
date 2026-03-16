package matrice.rettangolare;

import matrice.AbstractMatriceRettangolare;
import visitorMatrice.IVisitorMatrice;

public final class MatriceColonna extends AbstractMatriceRettangolare {

	public MatriceColonna(int[][] matrice) {
		super(matrice);
	}

	@Override
	public <T> T accept(IVisitorMatrice<T> visitor) {
		return visitor.visitMatriceColonna(this);
	}
}