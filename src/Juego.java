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

    private boolean filaCompleta(int fila) {
        int contadorX = 0;
        int contadorO = 0;
        for (int i = 0; i < 7; i++) { // Forzamos a revisar las 7 columnas
            if (tableroOriginal[fila][i] == 'X') {
                contadorX++;
                contadorO = 0;
            } else if (tableroOriginal[fila][i] == 'O') {
                contadorO++;
                contadorX = 0;
            } else {
                contadorX = 0;
                contadorO = 0;
            }
            if (contadorX >= 4 || contadorO >= 4) return true;
        }
        return false;
    }

    private boolean columnaCompleta(int columna) {
        int contadorX = 0;
        int contadorO = 0;
        for (int i = 0; i < 6; i++) { // Forzamos a revisar las 6 filas
            if (tableroOriginal[i][columna] == 'X') {
                contadorX++;
                contadorO = 0;
            } else if (tableroOriginal[i][columna] == 'O') {
                contadorO++;
                contadorX = 0;
            } else {
                contadorX = 0;
                contadorO = 0;
            }
            if (contadorX >= 4 || contadorO >= 4) return true;
        }
        return false;
    }

    private boolean diagonalCompletaArribaAbajo(int fila, int columna) {
        char fichaReferencia;

        if (turno % 2 == 0) {
            fichaReferencia = J1.getFICHA();
        }
        else {
            fichaReferencia = J2.getFICHA();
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
        char fichaReferencia = (turno % 2 == 0) ? J1.getFICHA() : J2.getFICHA();
        int contador = 1;

        // Dirección 1: ARRIBA-DERECHA
        for (int i = 1; i < 4; i++) {
            int f = fila - i;
            int c = columna + i;
            // Verificamos límites (fila 0-5, columna 0-6) y la ficha
            if (f >= 0 && c < 7 && tableroOriginal[f][c] == fichaReferencia) {
                contador++;
            } else {
                break; // Si hay un hueco o ficha distinta, paramos
            }
        }

        // Dirección 2: ABAJO-IZQUIERDA
        for (int i = 1; i < 4; i++) {
            int f = fila + i;
            int c = columna - i;
            if (f < 6 && c >= 0 && tableroOriginal[f][c] == fichaReferencia) {
                contador++;
            } else {
                break;
            }
        }
        return contador >= 4;
    }

    private boolean haGanado(int fila, int columna){
        if(diagonalCompletaArribaAbajo(fila,columna) || diagonalCompletaAbajoArriba(fila,columna) || columnaCompleta(columna) || filaCompleta(fila)){
            return true;
        }
        return false;
    }
    private boolean tablaLLena() {
        for (int i = 0; i < tableroOriginal.length; i++) {
            // tableroOriginal[0].length es 7, así revisamos todas las columnas
            for (int j = 0; j < tableroOriginal[0].length; j++) {
                if (tableroOriginal[i][j] == ' ') {
                    return false; // Si hay al menos un espacio, no está llena
                }
            }
        }
        return true;
    }

    public void jugar() {
        do {
            tablero.imprimirTablero(tableroOriginal);
            int columna = preguntarPosicionFicha();

            // 1. Buscamos la fila donde VA a caer la ficha
            int filaDondeCae = filaVacia(columna);

            if (filaDondeCae != -1) {
                // 2. Insertamos la ficha
                insertarFicha(columna);

                // 3. ¡IMPORTANTE! Comprobamos la victoria en la filaDondeCae
                if (haGanado(filaDondeCae, columna)) {
                    tablero.imprimirTablero(tableroOriginal);
                    System.out.println("Has ganado GG");
                    break;
                } else if (tablaLLena()) {
                    System.out.println("Empate, tabla llena");
                    break;
                }
                turno++;
            } else {
                System.out.println("Esa columna está llena, elige otra.");
            }
        } while (true);
    }
}

