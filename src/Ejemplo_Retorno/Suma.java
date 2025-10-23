package Ejemplo_Retorno;

public class Suma {

    public int sumar (int a, int b ) {
        int resultado = a + b;
        //Devuelve el valor de la variable 'resultado' a quien llamó al método
        return resultado;
    }
    int miSuma = sumar(5,3);
}
