import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Jugador jugador = new  Jugador();
    Jugar jugar = new  Jugar();

    Scanner sc = new Scanner(System.in);
    System.out.println("BIENVENIDO A MI JUEGO");
    System.out.println("1. Login");
    System.out.println("2. Salir");
    System.out.print("Elige una opcion:");
    int opcion = sc.nextInt();
    switch (opcion) {
        case 1:
            jugador.CrearJugador();
            System.out.println("Creando jugador.....\n");
            System.out.println("-Datos de jugador:\n"+" Nombre: "+jugador.getNombre()+"\n"+" Apellido: "+jugador.getApellido()+"\n");
            jugar.MenuJugar();
            break;

        case 2:
            System.out.println("SALIENDO...");
    }



    }

