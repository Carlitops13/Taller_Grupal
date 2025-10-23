package Ejemplo_Retorno;

public class Saludo {

    public String crearSaludo(String nombre){

        if (nombre==null || nombre.isEmpty() ){
            return "Hola desconocido";
        }
        String saludo = "Bienvenido, "+ nombre + "!";
        return saludo;
    }

    String mensaje = crearSaludo("Ana");
    String mensaajeVacio=crearSaludo("");
}
