public class Velocista extends Ciclista {
    private int velocidadMaxima; // entre 30-50 km/h

    public Velocista(String nombre, int numero, int velocidadMaxima) {
        super(nombre, numero);
        this.velocidadMaxima = velocidadMaxima;
    }

    @Override
    public double calcularRendimiento() {
        return (velocidadMaxima / 50.0) * 100;
    }

    public void esprintar() {
        System.out.println(getNombre() + " Está haciendo un sprint");
    }
}
//