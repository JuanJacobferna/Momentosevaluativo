import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        try (Scanner leer = new Scanner(System.in)) {
            GestionContenedor gestion = new GestionContenedor();
            int opcion = 0;

            do {
                try {
                    System.out.println("\n Muelles ");
                    System.out.println("1. Registro de Buques");
                    System.out.println("2. Registro de Contenedores");
                    System.out.println("3. Ver Peso Total en Patio");
                    System.out.println("4. Buscar/Listar por Origen");
                    System.out.println("5. Salir");
                    System.out.print("Seleccione una opción: ");
                    opcion = leer.nextInt();

                    switch (opcion) {
                        case 1 -> {
                            System.out.print("Ingrese el nombre/ID del buque (número): ");
                            int nombreB = leer.nextInt();
                            System.out.print("Ingrese capacidad de carga: ");
                            int capB = leer.nextInt();

                            Buques nuevoBuque = new Buques(nombreB, capB);
                            gestion.registrarBuque(nuevoBuque);
                        }

                        case 2 -> {
                            // Mostrar esquema antes de ingresar [cite: 43]
                            gestion.mostrarPuestos();
                            System.out.print("Ingrese el peso del contenedor: ");
                            double pesoC = leer.nextDouble();
                            System.out.print("Ingrese el origen: ");
                            String origenC = leer.next();
                            System.out.print("¿En qué columna desea apilarlo (0-9)? ");
                            int colC = leer.nextInt();

                            Contenedor nuevoCont = new Contenedor(pesoC, origenC);
                            gestion.guardarContenedor(colC, nuevoCont);
                        }

                        case 3 -> {
                            double pesoTotal = gestion.calcularPesoTotal();
                            System.out.println("El peso total en el patio es: " + pesoTotal + " kg");
                        }

                        case 4 -> {
                            System.out.println("1. Listado completo");
                            System.out.println("2. Buscar origen específico");
                            System.out.print("Opción: ");
                            int subOp = leer.nextInt();
                            if (subOp == 1) {
                                gestion.listarPorOrigen();
                            } else {
                                System.out.print("Origen a buscar: ");
                                String buscar = leer.next();
                                gestion.buscarPorOrigen(buscar);
                            }
                        }

                        case 5 -> System.out.println("Saliendo de la aplicación... [cite: 37]");

                        default -> System.out.println("Opción no válida. Intente de nuevo.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("ERROR: Debe ingresar valores numéricos válidos.");
                    leer.next(); // Limpiar el buffer para evitar bucle infinito
                }
            } while (opcion != 5);
        }
    }
}