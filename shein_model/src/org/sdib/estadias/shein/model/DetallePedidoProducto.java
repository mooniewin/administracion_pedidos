
package org.sdib.estadias.shein.model;

/**
 *
 * @author emont
 */
public class DetallePedidoProducto {
    
    private String nombre;
    private double precio;
    private String imagen;
    private int cantidad;

    public DetallePedidoProducto() {
    }

    public DetallePedidoProducto(String nombre, double precio, String imagen, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.imagen = imagen;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    
}
