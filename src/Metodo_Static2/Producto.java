package Metodo_Static2;

public class Producto {
    private String nombre;
    private double precioBase;
    //Esta variable es compartidad. Solo hay una copia para toda la clase
    private static double tasaIva=0.16;
    public Producto(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;

    }
    //Metodo de instancia//
    public double getPrecioFinal() {
        return this.precioBase + (this.precioBase * tasaIva);

    }

    //Método estático//
    //Cambia el IVA para todos los productos
    public static void cambiarIVA(double nuevaTasa){
        Producto.tasaIva= nuevaTasa;
    }
}
