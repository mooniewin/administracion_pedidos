package org.sdib.estadias.shein.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.sdib.estadias.shein.db.ConexionMySQL;
import org.sdib.estadias.shein.model.Pedido;

/**
 *
 * @author emont
 */
public class ControllerPedido {

    // obtiene todos los pedidos
    public List<Pedido> obtenerPedidos() {

        List<Pedido> lista = new ArrayList<>();

        ConexionMySQL con = new ConexionMySQL();

        try {

            Connection conexion = con.open();

            String query = "SELECT * FROM pedido";

            PreparedStatement ps
                    = conexion.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Pedido p = new Pedido();

                p.setIdPedido(rs.getInt("id_pedido"));
                p.setNombre(rs.getString("nombre"));
                p.setFecha(rs.getString("fecha"));

                lista.add(p);
            }

            rs.close();
            ps.close();
            conexion.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // listar todos los pedidos
    public List<Pedido> listarPedidos() {

        List<Pedido> lista = new ArrayList<>();

        ConexionMySQL con = new ConexionMySQL();

        try {

            Connection conexion = con.open();

            System.out.println(conexion.getCatalog());
            
            String query = """
                       SELECT id_pedido, nombre
                       FROM pedido
                       """;

            PreparedStatement ps = conexion.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Pedido p = new Pedido();

                p.setIdPedido(
                        rs.getInt("id_pedido")
                );

                p.setNombre(
                        rs.getString("nombre")
                );

                lista.add(p);
                System.out.println("Entrando a listar pedidos...");
                System.out.println("Pedido encontrado");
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
