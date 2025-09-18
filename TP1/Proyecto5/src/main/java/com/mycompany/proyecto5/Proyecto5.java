import java.util.Scanner;

public class Proyecto5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Ingrese la cantidad de productos: ");
        int n = sc.nextInt();

       
        int[] cantidades = new int[n];
        double[] costos = new double[n];

        // Cargar datos
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la cantidad del producto " + (i + 1) + ": ");
            cantidades[i] = sc.nextInt();

            System.out.print("Ingrese el costo unitario del producto " + (i + 1) + ": ");
            costos[i] = sc.nextDouble();
        }

        // Procesar: calcular precios y total
        double precioTotalGeneral = 0;

        System.out.println("\n--- Productos con precio total mayor a $1000 ---");
        for (int i = 0; i < n; i++) {
            double precioProducto = cantidades[i] * costos[i];
            precioTotalGeneral += precioProducto;

            if (precioProducto > 1000) {
                System.out.println("Producto " + (i + 1) + " → $" + precioProducto);
            }
        }

        // Mostrar el total general
        System.out.println("\nPrecio total general: $" + precioTotalGeneral);

        sc.close();
    }
}
