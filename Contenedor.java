public class Contenedor {
    @SuppressWarnings("FieldMayBeFinal")
    private double peso;
    @SuppressWarnings("FieldMayBeFinal")
    private String origen;

    public Contenedor(double peso, String origen) {
        this.peso = peso;
        this.origen = origen;
    }

    // Getters
    public double getPeso() {
        return peso;
    }

    public String getOrigen() {
        return origen;
    }
}
