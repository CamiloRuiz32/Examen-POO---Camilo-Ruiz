import java.util.ArrayList;

public class Equipo {
    private String nombre;
    private ArrayList<Ciclista> ciclistas;

    public Equipo(String nombre) {
        this.nombre = nombre;
        this.ciclistas = new ArrayList<>();
    }

    public void agregarCiclista(Ciclista c) {
        ciclistas.add(c);
    }

    public void mostrarEquipo() {
        System.out.println("Equipo: " + nombre);
        for (Ciclista c : ciclistas) {
            c.mostrarInfo();
        }
    }

    public double calcularTiempoTotalEquipo() {
        double total = 0;
        for (Ciclista c : ciclistas) {
            total += c.getTiempoAcumulado();
        }
        return total;
    }

    public String getNombre() { return nombre; }
    public ArrayList<Ciclista> getCiclistas() { return ciclistas; }
}
//...