import java.lang.classfile.instruction.ReturnInstruction;

class Tablero {

    private final int FILAS_GAME = 6;
    private final int COLUMNA_GAME = 7 ;

    public char[][] tableroCuatroEnRayas() {
        char[][] tableroOriginal = new char[FILAS_GAME][COLUMNA_GAME];
        for (int i = 0; i < FILAS_GAME; i++) {
            for (int j = 0; j < COLUMNA_GAME; j++) { // Usa COLUMNA_GAME (7)
                tableroOriginal[i][j] = ' ';
            }
        }
        return tableroOriginal;
    }

    public void imprimirTablero(char[][] tableroOriginal) {
        for (int i = 0; i < FILAS_GAME; i++) {
            for (int j = 0; j < COLUMNA_GAME; j++) { // Usa COLUMNA_GAME (7)
                if (j == 0) System.out.print("|");
                System.out.print(tableroOriginal[i][j] + "|");
            }
            System.out.println();
        }
    }

}