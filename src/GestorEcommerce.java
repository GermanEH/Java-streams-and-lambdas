import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class GestorEcommerce {


    public static List<Producto> cargarProductos() {
        return List.of(
                new Producto("Laptop", 1500, "Electrónica", 5),
                new Producto("Smartphone", 800, "Electrónica", 10),
                new Producto("Televisor", 1200, "Electrónica", 3),
                new Producto("Heladera", 2000, "Hogar", 2),
                new Producto("Microondas", 500, "Hogar", 8),
                new Producto("Silla", 150, "Muebles", 12),
                new Producto("Mesa", 300, "Muebles", 7),
                new Producto("Zapatillas", 100, "Deportes", 15),
                new Producto("Pelota", 50, "Deportes", 20),
                new Producto("Bicicleta", 500, "Deportes", 5),
                new Producto("Libro", 30, "Librería", 50),
                new Producto("Cuaderno", 10, "Librería", 100),
                new Producto("Lámpara", 80, "Hogar", 30),
                new Producto("Cafetera", 250, "Hogar", 6),
                new Producto("Auriculares", 120, "Electrónica", 14),
                new Producto("Teclado", 90, "Electrónica", 9),
                new Producto("Mouse", 60, "Electrónica", 18),
                new Producto("Monitor", 700, "Electrónica", 4),
                new Producto("Cama", 800, "Muebles", 2),
                new Producto("Sofá", 1000, "Muebles", 3),
                new Producto("Espejo", 120, "Hogar", 12),
                new Producto("Ventilador", 150, "Hogar", 7),
                new Producto("Patines", 180, "Deportes", 5),
                new Producto("Raqueta", 220, "Deportes", 6),
                new Producto("Taza", 15, "Hogar", 40)
        );
    }

    public static List<ProductoDTO> electronicosPorPrecio(List<Producto> products){
        return products.stream().filter(p -> p.getCategoria().equals("Electrónica") && p.getPrecio() > 1000).sorted(Comparator.comparingDouble(Producto::getPrecio)).map(p -> new ProductoDTO(p.getNombre(), p.getPrecio())).toList();
    }

    public static Double precioPromedioHogarDisponibles(List<Producto> products) {
        return products.stream().filter(p -> p.getCategoria().equals("Hogar") && p.getStock() > 0).mapToDouble(Producto::getPrecio).average().orElse(0);
    }

    public static Map<String, Producto> masCarosPorCategoria(List<Producto> products) {
        return products.stream()
                .collect(
                    Collectors.groupingBy(Producto::getCategoria,
                    Collectors.collectingAndThen(
                            Collectors.maxBy(Comparator.comparingDouble(Producto::getPrecio)),
                            Optional::get
                ))
        );
    }

    public static String deporteConMasStockOpcional(List<Producto> products) {
        return products.stream().filter(p -> p.getCategoria().equals("Deporte") && p.getStock() > 10).map(Producto::getNombre).findFirst().orElse("Producto inexistente");
    }

    public static List<ProductoDTO> enStockOrdenadosAlfabeticamente(List<Producto> products) {
        return products.stream().filter(p -> p.getStock() > 0 && p.getNombre().length() >= 5).sorted(Comparator.comparing(Producto::getNombre)).map(p -> new ProductoDTO(p.getNombre())).toList();
    }

    public static ProductoDTO productoMasBarato(List<Producto> products) {
        return products.stream()
                .map(p -> new ProductoDTO(p.getNombre(), p.getPrecio() * p.getStock()))
                .min(Comparator.comparing(ProductoDTO::getPrecio))
                .orElseThrow(() -> new RuntimeException("Error al obtener data"));
    }

    public static Integer stockTotal(List<Producto> products) {
        double average = products.stream().mapToInt(Producto::getStock).average().orElse(0.0);
        return products.stream()
                .filter(p -> p.getStock() > average)
                .mapToInt(Producto::getStock)
                .sum();
    }

    public static Map<String, Integer> totalPorCategoria(List<Producto> products) {

        Map<String, Long> count = products.stream().collect(Collectors.groupingBy(Producto::getCategoria,Collectors.counting()));
        return products.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)))
                .entrySet()
                .stream()
                .filter(entry -> count.get(entry.getKey()) > 2)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public static List<Producto> productosConDescuento(List<Producto> products) {
        return products.stream()
                .map(p -> {
                    double precio = p.getPrecio();
                    p.getStock() > 20
                            ? new Producto(p.getNombre(), precio - (precio * 0.15), p.getCateogria())
                            : p
                })
                .toList();
    }

    public static double gananciaTotalInventario(List<Producto> products) {
        return products.stream()
                .mapToDouble(p -> p.getCategoria().equals("Electronica")
                        ? p.getPrecio() * 0.35 * p.getStock()
                        : p.getPrecio() * 0.55) * p.getStock()
                .sum();
    }

}
