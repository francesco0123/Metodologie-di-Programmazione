package matrice.quadrata;

import matrice.AbstractMatriceQuadrata;
import visitorMatrice.IVisitorMatrice;

public final class MatriceTriangolareInferiore extends AbstractMatriceQuadrata {

	public MatriceTriangolareInferiore(int[][] matrice) {
		super(matrice);
	}

	@Override
	public <T> T accept(IVisitorMatrice<T> visitor) {
		return visitor.visitMatriceQuadrataTriangolareInferiore(this);
	}
}