import java.util.Scanner;

public class Jugador {
    private String nombre;
    private String apellido;

    public Jugador() {
        nombre = "";
        apellido = "";
    }

    public void CrearJugador(){
        Scanner sc = new Scanner(System.in);
        System.out.print(" Nombre: ");
        nombre = sc.nextLine();
        System.out.print(" Apellido: ");
        apellido = sc.nextLine();
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
