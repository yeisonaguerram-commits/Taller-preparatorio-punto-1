import java.util.Scanner;

public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(System.in);

//  Dada una matriz que representa un almacén donde cada celda contiene un objeto
// Producto con atributos nombre, precio y cantidad, escriba un algoritmo que encuentre la ubicación (fila, columna) de un
// producto en una lista de 30 productos buscar específico por su nombre.

// Solución: Recorre la matriz buscando el Producto cuyo nombre coincida con el buscado. Devuelve la posición de la celda.

    System.out.println("Ingrese el tamaño de la matriz");
    int n = sc.nextInt();


    ObjetoClases[][] almacén = new ObjetoClases[n][n];
    Metodos m = new Metodos();

    boolean continuar = true;

    while (continuar) {
        System.out.println("=============================");
        System.out.println("Bienvenido a bodega xd");
        System.out.println("========================");
        System.out.println("Seleccione que desea realizar");
        System.out.println("1) Ingresar producto");
        System.out.println("2) buscar producto");
        System.out.println("3) salir");
        int opt = sc.nextInt();

        switch (opt) {
            case 1:
                almacén = m.IngresarAlmacen(almacén);
                break;
            case 2:
                System.out.println("Ingrese el nombre del producto");
                String NombreProducto = sc.next();
                m.BuscarProducto(almacén, NombreProducto);
                break;
            case 3:
                System.out.println("Hasta pronto...");
                continuar = false;
                break;
            default:
                System.out.println("Opcion no disponible...");
                break;
        }
    }


    sc.close();
}