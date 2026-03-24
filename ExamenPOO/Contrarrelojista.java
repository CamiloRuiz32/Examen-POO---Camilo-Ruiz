public class Contrarrelojista extends Ciclista {
    private double aerodinamica; // entre 0.5 - 1.0

    public Contrarrelojista(String nombre, int numero, double aerodinamica) {
        super(nombre, numero);
        this.aerodinamica = aerodinamica;
    }

    @Override
    public double calcularRendimiento() {
        return aerodinamica * 100;
    }

    public void mantenerRitmo() {
        System.out.println(getNombre() + " Mantiene un ritmo constante en la contrarreloj");
    }
}
//