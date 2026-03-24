public class Escalador extends Ciclista {
    private int resistenciaMontana; // entre 1-10

    public Escalador(String nombre, int numero, int resistenciaMontana) {
        super(nombre, numero);
        this.resistenciaMontana = resistenciaMontana;
    }

    @Override
    public double calcularRendimiento() {
        return (resistenciaMontana / 10.0) * 100;
    }

    public void escalar() {
        System.out.println(getNombre() + " Está escalando la montaña");
    }
}
//