
package org.sdib.estadias.shein.db;

/**
 *
 * @author emont
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConexionMySQL {

    Connection conn;

    public Connection open() {
        String user = "root";
        String password = "root";

        String url = "jdbc:mysql://127.0.0.1:3306/shein_pedido?useSSL=false&useUnicode=true&characterEnconding=utf-8";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
            return conn;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void close() {
        try {
            conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("Excepción controlada");
        }
    }
}
