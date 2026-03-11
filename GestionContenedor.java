
public class GestionContenedor {

    // La matriz para el área de contenedores será de 10X10 
    public Contenedor[][] patio = new Contenedor[10][10];

    // Los buques se almacenarán en un array de 10 posiciones ]
    public Buques[] muelle = new Buques[10];

    public GestionContenedor() {
    }

    // --- 1. LÓGICA DE BUQUES ---
    public void registrarBuque(Buques nuevoBuque) {
        // Debemos administrar la cantidad de puestos disponibles 
        for (int i = 0; i < muelle.length; i++) {
            if (muelle[i] == null) {
                muelle[i] = nuevoBuque;
                System.out.println("Buque asignado al puesto del muelle: " + i);
                return;
            }
        }
        // Advertencia cuando se intenta solicitar puestos ocupados o muelle lleno
        System.out.println("ADVERTENCIA: No hay puestos disponibles en el muelle.");
    }

    //  LÓGICA DE CONTENEDORES 
    public void mostrarPuestos() {
        // Al ingresar contenedores, se debe mostrar un esquema básico 
        System.out.println("\n--- MAPA DEL PATIO (L: Libre, O: Ocupado) ---");
        for (int f = 9; f >= 0; f--) {
            System.out.print("Fila " + f + " | ");
            for (int c = 0; c < 10; c++) {
                if (patio[f][c] == null) {
                    System.out.print("L ");
                } else {
                    System.out.print("O ");
                }
            }
            System.out.println();
        }
        System.out.println("Columna: 0 1 2 3 4 5 6 7 8 9");
    }

    public void guardarContenedor(int columna, Contenedor contenedor) {
        if (columna < 0 || columna > 9) {
            System.out.println("Error: Columna fuera de rango (0-9).");
            return;
        }

        // Regla: Los contenedores se irán apilando de abajo hacia arriba 
        for (int f = 0; f < 10; f++) {
            if (patio[f][columna] == null) {
                patio[f][columna] = contenedor;
                System.out.println("Contenedor guardado en: Fila [" + f + "], Columna [" + columna + "]");
                return;
            }
        }
        // Advertencia si la columna está llena 
        System.out.println("Error: La columna " + columna + " ya está llena.");
    }

    //REPORTES Y CONSULTAS 
    public double calcularPesoTotal() {
        // Mostrar el peso total de los contenedores 
        double total = 0;
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                if (patio[f][c] != null) {
                    total += patio[f][c].getPeso();
                }
            }
        }
        return total;
    }

    public void listarPorOrigen() {
        // Listar de manera agrupada el origen
        System.out.println("\n--- LISTADO DE CONTENEDORES ---");
        boolean hayDatos = false;
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                if (patio[f][c] != null) {
                    System.out.println("Origen: " + patio[f][c].getOrigen()
                            + " | Ubicación: [" + f + "][" + c + "]");
                    hayDatos = true;
                }
            }
        }
        if (!hayDatos) {
            System.out.println("El patio está vacío actualmente.");
        }
    }

    // El buscador integrado para mayor orden
    public void buscarPorOrigen(String origenBuscado) {
        System.out.println("\n--- Buscando contenedores de: " + origenBuscado + " ---");
        boolean encontrado = false;
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                // Validación para evitar cierres inesperados al comparar nulos
                if (patio[f][c] != null && patio[f][c].getOrigen().equalsIgnoreCase(origenBuscado)) {
                    System.out.println("-> Fila: " + f + ", Col: " + c + " | Peso: " + patio[f][c].getPeso());
                    encontrado = true;
                }
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron contenedores de ese origen.");
        }
    }
}
