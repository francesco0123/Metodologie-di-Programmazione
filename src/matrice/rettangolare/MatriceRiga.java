package matrice.rettangolare;

import matrice.AbstractMatriceRettangolare;
import visitorMatrice.IVisitorMatrice;

public final class MatriceRiga extends AbstractMatriceRettangolare {

	public MatriceRiga(int[][] matrice) {
		super(matrice);
	}

	@Override
	public <T> T accept(IVisitorMatrice<T> visitor) {
		return visitor.visitMatriceRiga(this);
	}
}