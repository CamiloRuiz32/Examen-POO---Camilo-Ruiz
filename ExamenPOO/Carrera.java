import java.util.Random;
import java.util.ArrayList;

public class Carrera {
    private ArrayList<Equipo> equipos;
    private int distancia;

    public Carrera(String nombre, int distancia) {
        this.distancia = distancia;
        this.equipos = new ArrayList<>();
    }

    public void inscribirEquipo(Equipo e) {
        equipos.add(e);
    }

    public void simularCarrera() {
        System.out.println("SIMULANDO CARRERA");
        Random rand = new Random();

        for (Equipo equipo : equipos) {
            for (Ciclista c : equipo.getCiclistas()) {
                double rendimiento = c.calcularRendimiento();
                double tiempoBase = distancia / (30 + rendimiento); // velocidad base para todos de 30 km/h
                int tiempoFinal = (int) tiempoBase + rand.nextInt(11); //  aleatorio entre 0-10 minutos
                c.acumularTiempo(tiempoFinal);
            }
        }
    }

    public void mostrarClasificacion() {
        System.out.println("CLASIFICACIÓN FINAL");
        ArrayList<Ciclista> ranking = new ArrayList<>();
        for (Equipo e : equipos) {
            ranking.addAll(e.getCiclistas());
        }

        // Ordenar por tiempo
        ranking.sort((c1, c2) -> Integer.compare(c1.getTiempoAcumulado(), c2.getTiempoAcumulado()));

        int pos = 1;
        for (Ciclista c : ranking) {
            System.out.println(pos + "°: " + c.getNombre() + " - " + c.getTiempoAcumulado() + " min");
            pos++;
        }

        System.out.println("TIEMPO TOTAL POR EQUIPO");
        for (Equipo e : equipos) {
            System.out.println(e.getNombre() + ": " + e.calcularTiempoTotalEquipo() + " min");
        }
    }
}
//