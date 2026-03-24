public class SimuladorCarrera {
    public static void main(String[] args) {
        System.out.println("CARRERA DE CICLISMO: GRAN PREMIO DE COLOMBIA");

        Carrera carrera = new Carrera("Gran Premio de Politica", 150);

        // Equipo 1
        Equipo eln = new Equipo("Team Del Pacto ELN");
        eln.agregarCiclista(new Velocista("Gustavo Petro", 7, 45));
        eln.agregarCiclista(new Escalador("Ivan Cepeda", 12, 8));
        eln.agregarCiclista(new Contrarrelojista("Luis Galan", 23, 0.9));

        // Equipo 2
        Equipo paramilitar = new Equipo("Montañeros ParaMilitar");
        paramilitar.agregarCiclista(new Velocista("Polo Polo", 4, 48));
        paramilitar.agregarCiclista(new Escalador("Vicky Davila", 9, 9));
        paramilitar.agregarCiclista(new Contrarrelojista("Alvaro Uribe Velez", 18, 0.7));

        // Inscribir equipos
        carrera.inscribirEquipo(eln);
        carrera.inscribirEquipo(paramilitar);

        // Simular carrera
        carrera.simularCarrera();

        // Mostrar clasificación
        carrera.mostrarClasificacion();
    }
}
//