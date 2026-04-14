class main {
    public static void main(String[] args) {


        Jugador J1 = new Jugador('x',"Jugador1");
        Jugador J2 = new Jugador('o',"Jugador2");
        Juego juego = new Juego(J1,J2);
        juego.jugar();

    }
}