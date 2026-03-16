package matrice.quadrata;

import matrice.AbstractMatriceQuadrata;
import visitorMatrice.IVisitorMatrice;

public final class MatriceQuadrataGenerica extends AbstractMatriceQuadrata{

	public MatriceQuadrataGenerica(int[][] matrice) {
		super(matrice);
	}

	@Override
	public <T> T accept(IVisitorMatrice<T> visitor) {
		return visitor.visitMatriceQuadrataGenerica(this);
	}
}