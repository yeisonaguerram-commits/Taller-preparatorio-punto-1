public class ObjetoClases {
    String Producto;
    int Cantidad;
    double Precio;
    double PrecioFinal;
    int Estado;
    public ObjetoClases(String producto, int cantidad, double precio, double precioFinal, int estado) {
        Producto = producto;
        Cantidad = cantidad;
        Precio = precio;
        PrecioFinal = precioFinal;
        Estado = estado;
    }
    public String getProducto() {
        return Producto;
    }
    public void setProducto(String producto) {
        Producto = producto;
    }
    public int getCantidad() {
        return Cantidad;
    }
    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }
    public double getPrecio() {
        return Precio;
    }
    public void setPrecio(double precio) {
        Precio = precio;
    }
    public double getPrecioFinal() {
        return PrecioFinal;
    }
    public void setPrecioFinal(double precioFinal) {
        PrecioFinal = precioFinal;
    }
    public int getEstado() {
        return Estado;
    }
    public void setEstado(int estado) {
        Estado = estado;
    }


}
