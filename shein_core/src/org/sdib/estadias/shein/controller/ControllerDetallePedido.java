package org.sdib.estadias.shein.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.sdib.estadias.shein.db.ConexionMySQL;
import org.sdib.estadias.shein.model.DetallePedidoProducto;
import org.sdib.estadias.shein.model.ProductoShein;

/**
 *
 * @author emont
 */
// obtener productos externos de un pedido
public class ControllerDetallePedido {

    public List<DetallePedidoProducto> obtenerProductosPedido(int idPedido) {

        List<DetallePedidoProducto> lista = new ArrayList<>();

        ConexionMySQL con = new ConexionMySQL();

        ControllerShein cs = new ControllerShein();

        try {

            Connection conexion = con.open();

            String query
                    = "SELECT product_id_externo, cantidad FROM detalle_pedido WHERE id_pedido = ?";

            PreparedStatement ps
                    = conexion.prepareStatement(query);

            ps.setInt(1, idPedido);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String productId
                        = rs.getString("product_id_externo");

                int cantidad
                        = rs.getInt("cantidad");

                ProductoShein prod
                        = cs.obtenerProducto(productId);

                //if (prod != null) {

                    DetallePedidoProducto dto
                            = new DetallePedidoProducto();

                    dto.setNombre(prod.getName());
                    dto.setPrecio(prod.getPrice());
                    dto.setImagen(prod.getImage());
                    dto.setCantidad(cantidad);

                    lista.add(dto);

                //}
                System.out.println("Buscando producto: " + productId);
                System.out.println(prod);
            }

            rs.close();
            ps.close();
            conexion.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

}
