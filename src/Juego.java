import java.util.Scanner;

class Juego{

    Tablero tablero = new Tablero();
    char[][] tableroOriginal;
    Jugador J1;
    Jugador J2;
    private int turno = 0;
    Scanner sc = new Scanner(System.in);

    public Juego(Jugador j1, Jugador j2){
        this.J1 = j1;
        this.J2 = j2;
        tableroOriginal = tablero.tableroCuatroEnRayas();

    }

    private int preguntarPosicionFicha(){
        if(turno % 2 == 0){
            System.out.println("Turno Jugador 1");
        } else {
            System.out.println("Turno Jugador 2");
        }
        int posicion;
        do {
            System.out.println("¿Que posicion quieres?");
            posicion  = sc.nextInt();
        } while (!dentroTabla(posicion));
        return posicion;
    }

    private void insertarFicha(int posicion){

        int fila = filaVacia(posicion);

        if (turno % 2 == 0) {
            tableroOriginal[fila][posicion] = J1.getFICHA();
        }
        else {
            tableroOriginal[fila][posicion] = J2.getFICHA();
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

    private boolean filaCompleta(int fila){

        int contadorX = 0;
        int contadorO = 0;
        for(int i = 0; i<tableroOriginal.length;i++){
            if(tableroOriginal[fila][i] == 'X'){
                contadorX++;
                contadorO = 0;
            } else if (tableroOriginal[fila][i] == 'O'){
                contadorO ++;
                contadorX = 0;
            }
        }
        if(contadorX == 4 || contadorO == 4){
            return true;
        }
        return false;
    }

    private boolean columnaCompleta(int columna){

        int contadorX = 0;
        int contadorO = 0;
        for(int i = 0; i<tableroOriginal.length;i++){
            if(tableroOriginal[i][columna] == 'X'){
                contadorX++;
                contadorO = 0;
            } else if (tableroOriginal[i][columna] == 'O'){
                contadorO ++;
                contadorX = 0;
            }
        }
        if(contadorX == 4 || contadorO == 4){
            return true;
        }
        return false;
    }

    private boolean diagonalCompletaArribaAbajo(int fila, int columna) {
        char fichaReferencia;

        if (turno % 2 == 0) {
            fichaReferencia = J2.getFICHA();
        }
        else {
            fichaReferencia = J1.getFICHA();
        }

        int contador = 1; // Contamos la ficha que acabamos de poner

        // Comprobamos hacia ABAJO-DERECHA
        for (int i = 1; i < 4; i++) {
            int f = fila + i;
            int c = columna + i;

            // Verificamos que no nos salimos del tablero y que la ficha coincide
            if (f < 6 && c < 7 && tableroOriginal[f][c] == fichaReferencia) {
                contador++;
            } else {
                break; // Si hay un hueco o ficha distinta, paramos de contar
            }
        }

        // Comprobamos hacia ARRIBA-IZQUIERDA
        for (int i = 1; i < 4; i++) {
            int f = fila - i;
            int c = columna - i;

            if (f >= 0 && c >= 0 && tableroOriginal[f][c] == fichaReferencia) {
                contador++;
            } else {
                break;
            }
        }

        return contador >= 4;

    }
    private boolean diagonalCompletaAbajoArriba(int fila, int columna) {
        char fichaReferencia = (turno % 2 == 0) ? J2.getFICHA() : J1.getFICHA();
        int contador = 1;

        // Dirección 1: ARRIBA-DERECHA
        for (int i = 1; i < 4; i++) {
            int f = fila - i;
            int c = columna + i;
        }

        // Dirección 2: ABAJO-IZQUIERDA
        for (int i = 1; i < 4; i++) {
            int f = fila + i;
            int c = columna - i;
        }
        return contador >= 4;
    }

    private boolean haGanado(int fila, int columna){
        if(diagonalCompletaArribaAbajo(fila,columna) || diagonalCompletaAbajoArriba(fila,columna) || columnaCompleta(columna) || filaCompleta(fila)){
            return true;
        }
        return false;
    }

    private boolean tablaLLena(){
        for(int i = 0; i< tableroOriginal.length;i++){
            for(int j = 0; j< tableroOriginal.length;j++){
                if(tableroOriginal[i][j] == ' '){
                    return false;
                }
            }
        }
        return true;
    }

    public void jugar(){


        do {
            tablero.imprimirTablero(tableroOriginal);
            int columna = preguntarPosicionFicha();
            int fila = filaVacia(columna);
            insertarFicha(columna);
            if(haGanado(fila,columna)){
                System.out.println("Has ganado GG");
                break;
            } else if(tablaLLena()){
                System.out.println("Empate, tabla llena");
                break;
            }
            turno++;
        }while(true);

    }
}