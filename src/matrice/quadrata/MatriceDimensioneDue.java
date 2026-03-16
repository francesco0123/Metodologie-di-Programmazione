package matrice.quadrata;

import matrice.AbstractMatriceQuadrata;
import visitorMatrice.IVisitorMatrice;

public final class MatriceDimensioneDue extends AbstractMatriceQuadrata {

	public MatriceDimensioneDue(int[][] matrice) {
		super(matrice);
	}

	@Override
	public <T> T accept(IVisitorMatrice<T> visitor) {
		return visitor.visitMatriceDimensioneDue(this);
	}
}