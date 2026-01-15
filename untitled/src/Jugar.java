import java.util.Scanner;

public class Jugar {
    public void MenuJugar() {
        Jugador jugador = new Jugador();
        Scanner sc = new Scanner(System.in);
        System.out.println("Bienvenido " + jugador.getNombre() + " " + jugador.getApellido() + " a nuestra sección de juegos");
        System.out.println("1. Cálculos");
        System.out.println("2. Numero secreto");
        System.out.print("Elige el juego al que quieras jugar");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                int[] notas = {8, 5, 6, 9, 7};
                int suma = 0;
                for (int i = 0; i < notas.length; i++) {
                    System.out.println("Tus notas son:");
                    System.out.println(notas[i]);
                    suma+= notas[i];
                }

                double notaMedia = (double) suma / notas.length;

                System.out.println("Tu nota media es "+notaMedia);

            case  2:
                int[] numerosSecretos = {8, 5, 6, 9, 7};
                boolean encontrado = false;
                Scanner sc2 = new Scanner(System.in);
                while (!encontrado) {
                    System.out.println("Adivina el numero: ");
                    int numero = sc2.nextInt();

                    for (int i = 0; i < numerosSecretos.length; i++) {
                        if  (numerosSecretos[i] == numero) {
                            encontrado = true;
                            System.out.println("¡¡¡Flicidades el numero es " + numero+" !!!");
                            break;
                        }else {
                            System.out.println("sigue...");
                        }


                }


                }
        }
    }
}



