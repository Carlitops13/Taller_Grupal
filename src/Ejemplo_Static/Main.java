package Ejemplo_Static;
//Como se utilizaría este método desde otra clase
public class Main {
    public static void main(String[] args) {
        //Se llama usando el nombre de la clase
        double miPromedio = Calculadora.calcularPromedio(10,5);
        System.out.println("El promedio es: "+ miPromedio);

    }
}
