package controlloSintassiMatrice;

public abstract class AbstractSintassiMatriceHandler {
	
	private AbstractSintassiMatriceHandler controlloreSuccessivo;

	protected AbstractSintassiMatriceHandler(AbstractSintassiMatriceHandler handlerSuccessivo) {
		this.controlloreSuccessivo = handlerSuccessivo;
	}

	public boolean controlloSintassiMatrice(int[][] matrice) {
		if (controlloreSuccessivo != null) {
			return controlloreSuccessivo.controlloSintassiMatrice(matrice);
		}
		return true;
	}
}