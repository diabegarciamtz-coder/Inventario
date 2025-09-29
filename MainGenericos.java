public class MainGenericos {
    public static void main(String[] args) {
        Producto<?>[] inventario = new Producto<?>[5];

        inventario[0] = new Libro("Java Básico", 299.99, 350);
        inventario[1] = new Electronico("Laptop ASUS", 15999.99, "2 años");
        inventario[2] = new Libro("Patrones de Diseño", 499.50, 420);
        inventario[3] = new Electronico("Smartphone Samsung", 10999.00, "1 año");
        inventario[4] = new Ropa("Camisa Polo", 799.00, "M");

        System.out.println("=== Inventario ===");
        for (Producto<?> p : inventario) {
            p.mostrarDetalles();
        }

        System.out.println("\n=== Filtrado Inteligente ===");
        for (Producto<?> p : inventario) {
            if (p instanceof Libro && ((Integer) p.getExtra()) > 400) {
                p.mostrarDetalles();
            } else if (p instanceof Electronico && ((String) p.getExtra()).contains("2 años")) {
                p.mostrarDetalles();
            }
        }
    }
}