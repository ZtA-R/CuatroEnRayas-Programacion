import java.util.Scanner;

class Juego{

    Tablero tablero = new Tablero();
    char[][] tableroOriginal;
    Jugador J1;
    Jugador J2;
    private int turno = 0;
    Scanner sc = new Scanner(System.in);

    public Juego(Jugador j1, Jugador j2){
        this.J1 = J1;
        this.J2 = J2;
        tableroOriginal = tablero.tableroCuatroEnRayas();

    }


    private void insertarFicha(){
        if(turno % 2 == 0){
            System.out.println("Turno Jugador 2");
        }
        int posicion;
        do {
            System.out.println("¿Que posicion quieres?");
          posicion  = sc.nextInt();
        } while (dentroTabla(posicion));
        int fila = filaVacia(posicion);

        if (turno % 2 == 0) {
            tableroOriginal[fila][posicion] = J2.getFICHA();
        }
        else {
            tableroOriginal[fila][posicion] = J1.getFICHA();
        }

    }

    private boolean dentroTabla(int posicion){
        if(posicion >= 0 && posicion <= 6){
            return true;
        }
        return false;
    }

    private int filaVacia(int posicion){
        for(int i = tableroOriginal.length -1 ; i>=0;i--){
            if(tableroOriginal[i][posicion] == ' '){
                return i;
            }
        }
        return -1;
    }
}