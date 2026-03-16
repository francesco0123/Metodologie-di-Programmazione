package matrice.quadrata;

import matrice.AbstractMatriceQuadrata;
import visitorMatrice.IVisitorMatrice;

public final class MatriceQuadrataNulla extends AbstractMatriceQuadrata {

	public MatriceQuadrataNulla(int[][] matrice) {
		super(matrice);
	}

	@Override
	public <T> T accept(IVisitorMatrice<T> visitor) {
		return visitor.visitMatriceQuadrataNulla(this);
	}
}