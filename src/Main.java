//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        double resultado = Math.sqrt(25.0);
        System.out.println("El resultado es: " + resultado);
    }

}

class Coche {
    int velocidad =0;

    public void acelerrar(){
        this.velocidad+=10;
        System.out.println("Velocidad actual: " + this.velocidad);
    }
}