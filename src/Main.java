class main {
    public static void main(String[] args){

        Tablero tablero = new Tablero();
        char [][] tableroOriginal = tablero.tableroCuatroEnRayas();
        tablero.imprimirTablero(tableroOriginal);

    }
}