abstract class Ciclista {
    // atributos 
    private String nombre;
    private int numero;
    private int tiempoAcumulado;

    // constructor que inicializa nombre y número
    public Ciclista(String nombre, int numero) {
        this.nombre = nombre;
        this.numero = numero;
        this.tiempoAcumulado = 0; 
    }

    // getters para todos los atributos
    public String getNombre() { return nombre; }
    public int getNumero() { return numero; }
    public int getTiempoAcumulado() { return tiempoAcumulado; }

    // setter con validación
    public void setTiempoAcumulado(int tiempoAcumulado) {
        if (tiempoAcumulado >= 0) {
            this.tiempoAcumulado = tiempoAcumulado;
        }
    }

    // metodo abstracto: cada tipo de ciclista lo implementa distinto
    public abstract double calcularRendimiento();

    // metodo concreto: muestra la info 
    public void mostrarInfo() {
        System.out.println(nombre + " - #" + numero + " - Tiempo: " + tiempoAcumulado + " min");
    }

    // metodo para acumular tiempo y que lo sume 
    public void acumularTiempo(int minutos) {
        if (minutos > 0) {
            this.tiempoAcumulado += minutos;
        }
    }
}

//