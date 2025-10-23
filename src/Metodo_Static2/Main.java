package Metodo_Static2;
import java.util.Scanner;
public class Main {
    public static Producto llenar(Scanner teclado){
        System.out.println("Ingrese el nombre: ");
        String nombre = teclado.next();
        System.out.println("Ingrese el precio: ");
        double precio = teclado.nextDouble();

        return new Producto(nombre, precio);

    }
    public static void main(String[] args) {
        //Creamos instancias
        Producto laptop = new Producto("Laptop ", 1000.0);
        Scanner teclado1 = new Scanner(System.in);
        Producto teclado = new Producto("Teclado ", 200.0);
        Producto obj= llenar(teclado1);

        //Usamos la tasa de 0.16
        System.out.println("Precio Laptop "+ laptop.getPrecioFinal());
        System.out.println("Precio Teclado "+ teclado.getPrecioFinal());
        System.out.println("Precio Impresora" + obj.getPrecioFinal());
        System.out.println("Cambiando el IVA");

        Producto.cambiarIVA(0.19);
        System.out.println("Precio Laptop (nuevo IVA) "+ laptop.getPrecioFinal());
        System.out.println("Precio teclado (nuevo IVA) "+ teclado.getPrecioFinal());
        System.out.println("Precio Impresora " + obj.getPrecioFinal());
    }
}
