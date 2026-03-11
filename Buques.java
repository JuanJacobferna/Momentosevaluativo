public class Buques {

    @SuppressWarnings("FieldMayBeFinal")
    private int nombre;
    @SuppressWarnings("FieldMayBeFinal")
    private int capacidad;

    public Buques(int nombre, int capacidad) {
        this.nombre = nombre;
        this.capacidad = capacidad;
    }

    public int getNombre() {
        return nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }
}
