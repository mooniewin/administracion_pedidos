
package org.sdib.estadias.shein.model;

/**
 *
 * @author emont
 */
public class Pedido {
    
    private int idPedido;
    private String nombre;
    private String fecha;

    public Pedido() {
    }

    public Pedido(int idPedido, String nombre, String fecha) {
        this.idPedido = idPedido;
        this.nombre = nombre;
        this.fecha = fecha;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    
}
