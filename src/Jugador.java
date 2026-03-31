import java.util.Set;

class Jugador {

    private final char FICHA;
    private final String NOMBRE;

    public Jugador(char fichaGame, String nombre){
        this.FICHA = fichaGame;
        this.NOMBRE = nombre;
    }

    public char getFICHA() {
        return FICHA;
    }

    public String getNOMBRE(){
        return NOMBRE;
    }
}