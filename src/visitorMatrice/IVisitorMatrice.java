package visitorMatrice;

import matrice.quadrata.*;
import matrice.rettangolare.MatriceColonna;
import matrice.rettangolare.MatriceRettangolareGenerica;
import matrice.rettangolare.MatriceRettangolareNulla;
import matrice.rettangolare.MatriceRiga;

public interface IVisitorMatrice<T> {
	
	T visitMatriceDimensioneDue(MatriceDimensioneDue matriceQuadrataDimensioneDue);
	T visitMatriceDimensioneTre(MatriceDimensioneTre matriceQuadrataDimensioneTre);
	T visitMatriceQuadrataGenerica(MatriceQuadrataGenerica matriceQuadrataGenerica);
	T visitMatriceQuadrataNulla(MatriceQuadrataNulla matriceQuadrataNulla);
	T visitMatriceQuadrataDiagonale(MatriceDiagonale matriceDiagonale);
	T visitMatriceQuadrataTriangolareInferiore(MatriceTriangolareInferiore matriceTriangolareInferiore);
	T visitMatriceQuadrataTriangolareSuperiore(MatriceTriangolareSuperiore matriceTriangolareSuperiore);	
	T visitMatriceRettangolareGenerica(MatriceRettangolareGenerica matriceRettangolareGenerica);
	T visitMatriceRettangolareNulla(MatriceRettangolareNulla matriceRettangolareNulla);
	T visitMatriceRiga(MatriceRiga matriceRiga);
	T visitMatriceColonna(MatriceColonna matriceColonna);
}