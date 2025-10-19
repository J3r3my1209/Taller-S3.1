public class Main {
    public static void main(String[] args) {
        System.out.println("===== PARTE 1: Uso de Getters y Setters =====");
        Videojuego v = new Videojuego();
        v.setTitulo("The Legend of Zelda");
        v.setPlataforma("Nintendo Switch");
        v.setPuntuacion(9.5);
        System.out.println("Título: " + v.getTitulo());
        System.out.println("Plataforma: " + v.getPlataforma());
        System.out.println("Puntuación: " + v.getPuntuacion());

        System.out.println("\n===== PARTE 2: Acceso a variables privadas =====");
        Personaje p = new Personaje();
        System.out.println("Nombre del personaje: " + p.getNombrePersonaje());

        System.out.println("\n===== PARTE 3: Modificación mediante Setters =====");
        JuegoOnline jOnline = new JuegoOnline();
        System.out.println("Nivel inicial: " + jOnline.getNivel());
        jOnline.setNivel(3);
        System.out.println("Nivel actualizado: " + jOnline.getNivel());
        jOnline.setNivel(-2); // prueba de validación

        System.out.println("\n===== PARTE 4: Clases simuladas en distintos paquetes =====");
        Juego j = new Juego();
        System.out.println("Juego original: " + j.getNombre());
        j.setNombre("Mario Kart 8 Deluxe");
        System.out.println("Juego modificado: " + j.getNombre());

        System.out.println("\n===== PARTE 5: Buenas prácticas =====");
        BuenasPracticas bp = new BuenasPracticas();
        bp.setNombre("");
        bp.setVidas(-1);
        System.out.println("Jugador: " + bp.getNombre());
        System.out.println("Vidas: " + bp.getVidas());
    }
}
