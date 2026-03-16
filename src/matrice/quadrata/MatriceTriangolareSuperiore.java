package matrice.quadrata;

import matrice.AbstractMatriceQuadrata;
import visitorMatrice.IVisitorMatrice;

public final class MatriceTriangolareSuperiore extends AbstractMatriceQuadrata {

	public MatriceTriangolareSuperiore(int[][] matrice) {
		super(matrice); 
	}

	@Override
	public <T> T accept(IVisitorMatrice<T> visitor) {
		return visitor.visitMatriceQuadrataTriangolareSuperiore(this);
	}
}