import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        IndiceLibro indice = new IndiceLibro();
        cargarEjemplo(indice);

        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n ÍNDICE DE LIBRO DE TEXTO ");
            System.out.println("1. Registrar unidad (reinicia el índice)");
            System.out.println("2. Registrar tema");
            System.out.println("3. Registrar subtema");
            System.out.println("4. Generar lista de temas (temas antes que subtemas)");
            System.out.println("5. Mostrar índice jerárquico");
            System.out.println("6. Calcular cantidad de subtemas");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = leerEntero(sc);

            switch (opcion) {
                case 1: {
                    System.out.print("Nombre de la unidad: ");
                    String n = sc.nextLine();
                    System.out.print("Página: ");
                    int p = leerEntero(sc);
                    System.out.println(indice.registrarUnidad(n, p)
                            ? "Unidad registrada." : "Error, datos incorrectos.");
                    break;
                }
                case 2: {
                    System.out.print("Nombre del tema: ");
                    String n = sc.nextLine();
                    System.out.print("Página: ");
                    int p = leerEntero(sc);
                    System.out.println(indice.registrarTema(n, p)
                            ? "Tema registrado."
                            : "Error, datos incorrectos, nombre repetido o la unidad ya tiene 2 temas.");
                    break;
                }
                case 3: {
                    System.out.print("Nombre del tema padre: ");
                    String t = sc.nextLine();
                    System.out.print("Nombre del subtema: ");
                    String n = sc.nextLine();
                    System.out.print("Página: ");
                    int p = leerEntero(sc);
                    System.out.println(indice.registrarSubtema(t, n, p)
                            ? "Subtema registrado."
                            : "Error, datos incorrectos, nombre repetido o el tema ya tiene 2 subtemas.");
                    break;
                }
                case 4:
                    System.out.println("\n--- Lista de temas ---\n" + indice.generarListaTemas());
                    break;
                case 5:
                    System.out.println("\n--- Índice ---\n" + indice.mostrarIndice());
                    break;
                case 6:
                    System.out.println("Cantidad de subtemas del libro: " + indice.contarSubtemas());
                    break;
                case 0:
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static int leerEntero(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            return -1;
        }
    }

    private static void cargarEjemplo(IndiceLibro indice) {
        indice.registrarUnidad("Unidad II. Geometría", 45);
        indice.registrarTema("Tema 7 Repaso de ángulos", 46);
        indice.registrarTema("Tema 8 Circunferencia", 60);
        indice.registrarSubtema("Tema 7 Repaso de ángulos", "Subtema 7.1 Propiedades de ángulos", 47);
        indice.registrarSubtema("Tema 7 Repaso de ángulos", "Subtema 7.2 Triángulos notables", 53);
        indice.registrarSubtema("Tema 8 Circunferencia", "Subtema 8.1 Elementos de una circunferencia", 61);
    }
}
