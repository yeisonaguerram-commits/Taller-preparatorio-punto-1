import java.util.Scanner;


public class Metodos {

    Scanner sc = new Scanner(System.in);


    public ObjetoClases[][] IngresarAlmacen(ObjetoClases[][] almacen) {

        for (int i = 0; i < almacen.length; i++) {
            for (int j = 0; j < almacen.length; j++) {

                if (almacen[i][j] == null || almacen[i][j].getEstado() != 1) {

                    ObjetoClases o = new ObjetoClases(null, 0, 0, 0, 0);
                    System.out.println("Ingrese nombre producto");
                    o.setProducto(sc.next());
                    System.out.println("Ingrese cantidad");
                    o.setCantidad(sc.nextInt());
                    System.out.println("Ingrese precio unitario");
                    o.setPrecio(sc.nextDouble());
                    o.setPrecioFinal(o.getPrecio() * o.getCantidad());

                    o.setEstado(1);
                    almacen[i][j] = o;
                    return almacen;
                } // fin if
            } //fin for 2
        } //fin for 1
        System.out.println("Almacen lleno...");
        return almacen;
    } // fin metodo ingresar almacen

    public void BuscarProducto(ObjetoClases[][] almacen, String NombreProducto) {

        for (int i = 0; i < almacen.length; i++) {
            for (int j = 0; j < almacen.length; j++) {
                if (almacen[i][j] != null && almacen[i][j].getEstado() == 1 && almacen[i][j].getProducto().equalsIgnoreCase(NombreProducto)) {
                    System.out.println("El producto " + almacen[i][j].getProducto());
                    System.out.println("Con cantidad " + almacen[i][j].getCantidad());
                    System.out.println("De precio unitario " + almacen[i][j].getPrecio());
                    System.out.println("tiene un precio total de " + almacen[i][j].getPrecioFinal());

                    return;
                } // fin if
            } //fin for 2
        } //fin for 1
        System.out.println("Porducto no encontrado en bodega");
    } // fin metodo buscar producto





}
