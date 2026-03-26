import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class App {
    // Listas de datos para usar en los ejercicios
    private static final List<Integer> numeros = List.of(8, 3, 5, 1, 9, 6, 12, 3, 7, 4, 2, 10, 15, 20);
    private static final List<String> nombres = List.of("Juan", "Ana", "Pedro", "Carla", "Miguel");
    private static final List<String> palabras = List.of("Java", "Stream", "Lambda", "Funcional", "API");

    public static List<Integer> filtrarNumerosPares(List<Integer> numbers) {
        return numbers.stream().filter(n -> (n % 2) == 0).toList();
    }
    public static List<String> transformarNombresAMayusculas(List<String> numbers) {
        return numbers.stream().map(n -> n.substring(0,1).toUpperCase() + n.substring(1)).toList();
    }

    public static List<Integer> ordenarListaNumeros(List<Integer> numbers) {
        return numbers.stream().sorted().toList();
    }

    public static long contarMayoresQue5(List<Integer> numbers) {
        return numbers.stream().filter(n -> n > 7).count();
    }

    public static List<Integer> obtenerPrimeros5Elementos(List<Integer> numbers) {
        return numbers.stream().limit(5).toList();
    }

    public static List<Integer> convertirPalabrasALongitud(List<String> words) {
        return words.stream().map(w -> w.length()).toList();
    }

    public static String concatenarNombres(List<String> names) {
        return names.stream().reduce((a, b) -> a + b).orElse("");
    }
    public static List<Integer> eliminarDuplicados(List<Integer> numbers) {
        return numbers.stream().distinct().toList();
    }
    public static List<Integer> obtenerTop3Numeros(List<Integer> numbers) {
        return numbers.stream().sorted( (a, b) -> b - a).limit(3).toList();
    }
    public static Map<Integer, List<String>> agruparPalabrasPorLongitud(List<String> words) {
        return words.stream().collect(Collectors.groupingBy(String::length));
    }
    public static long productoDeNumeros(List<Integer> numbers) {
        return numbers.stream().reduce((a,b) -> a * b).orElse(0);
    }
    public static String nombreMasLargo(List<String> names) {
        return names.stream().reduce((a,b) -> a.length() > b.length() ? a : b).orElse("");
    }
    public static String listaEnterosComoString(List<Integer> numbers) {
        return numbers.stream().map(String::valueOf).collect(Collectors.joining(" - "));
    }

    public static Map<Boolean, List<Integer>> agruparParesEImpares(List<Integer> numbers) {
        return numbers.stream().collect(Collectors.partitioningBy( n -> n % 2 == 0));
    }
    public static long sumaDeCuadradosImpares(List<Integer> numbers) {
        return numbers.stream().filter(n -> n % 2 != 0).map(n -> n * n).reduce((a,b) -> a + b).orElse(0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            // Menú de opciones
            System.out.println("\n===== MENÚ DE EJERCICIOS STREAMS Y LAMBDAS =====");
            System.out.println("1. Filtrar números pares");
            System.out.println("2. Transformar una lista de nombres a mayúsculas");
            System.out.println("3. Ordenar una lista de números");
            System.out.println("4. Contar elementos mayores a un valor dado");
            System.out.println("5. Obtener los primeros 5 elementos de una lista");
            System.out.println("6. Convertir una lista de palabras en su longitud");
            System.out.println("7. Concatenar nombres con una separación");
            System.out.println("8. Eliminar duplicados de una lista");
            System.out.println("9. Obtener los 3 números más grandes de una lista");
            System.out.println("10. Agrupar palabras por su longitud");
            System.out.println("11. Encontrar el producto de todos los números de una lista");
            System.out.println("12. Obtener el nombre más largo de una lista");
            System.out.println("13. Convertir una lista de enteros en una cadena separada por guiones");
            System.out.println("14. Agrupar una lista de números en pares e impares");
            System.out.println("15. Obtener la suma de los cuadrados de los números impares");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir salto de línea


            switch (opcion) {
                //case 1 -> filtrarNumerosPares();
                //case 2 -> transformarNombresAMayusculas();
                //case 3 -> ordenarListaNumeros();
                //case 4 -> contarMayoresQue(5) ;
                //case 5 -> obtenerPrimeros5Elementos();
                //case 6 -> convertirPalabrasALongitud();
                //case 7 -> concatenarNombres();
                //case 8 -> eliminarDuplicados();
                //case 9 -> obtenerTop3Numeros();
                //case 10 -> agruparPalabrasPorLongitud();
                //case 11 -> productoDeNumeros();
                //case 12 -> nombreMasLargo();
                //case 13 -> listaEnterosComoString();
                //case 14 -> agruparParesEImpares();
                //case 15 -> sumaDeCuadradosImpares();
                //case 0 -> System.out.println("Saliendo del programa...");
                //default -> System.out.println("Opción no válida, intente de nuevo.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    //Resolucion de los ejercicios

    
}
