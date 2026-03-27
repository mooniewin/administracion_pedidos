
package org.sdib.estadias.shein.model;

/**
 *
 * @author emont
 */
public class DetallePedido {
    
    private int idDetalle;
    private int idPedido;
    private String productIdExterno;
    private int cantidad;

    public DetallePedido() {
    }

    public DetallePedido(int idDetalle, int idPedido, String productIdExterno, int cantidad) {
        this.idDetalle = idDetalle;
        this.idPedido = idPedido;
        this.productIdExterno = productIdExterno;
        this.cantidad = cantidad;
    }

    

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getProductIdExterno() {
        return productIdExterno;
    }

    public void setProductIdExterno(String productIdExterno) {
        this.productIdExterno = productIdExterno;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    
}
