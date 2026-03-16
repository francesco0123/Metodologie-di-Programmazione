package matrice;

import java.util.Arrays;

import visitorMatrice.IVisitorMatrice;

public abstract class AbstractMatrice {

	private int[][] matrice;
	
	protected AbstractMatrice(int[][] matrice) {
		this.matrice = matrice;
	}

	public abstract <T> T accept(IVisitorMatrice<T> visitor);
	
	public int getValore(int riga, int colonna) {
		return matrice[riga][colonna];
	}

	public int[][] getMatrice() {
		return matrice;
	}
	
	public int getRighe() {
		return matrice.length;
	}

	public int getColonne() {
		return matrice[0].length;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.deepHashCode(matrice);
		return result;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		AbstractMatrice other = (AbstractMatrice) obj;
		return Arrays.deepEquals(matrice, other.matrice);
	}
}