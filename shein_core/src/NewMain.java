
import java.util.List;
import org.sdib.estadias.shein.controller.ControllerDetallePedido;
import org.sdib.estadias.shein.controller.ControllerPedido;
import org.sdib.estadias.shein.controller.ControllerShein;
import org.sdib.estadias.shein.model.DetallePedidoProducto;
import org.sdib.estadias.shein.model.Pedido;
import org.sdib.estadias.shein.model.ProductoShein;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author emont
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        System.out.println(" ============== controller pedido ====================");
        ControllerPedido cp = new ControllerPedido();

        var lista = cp.obtenerPedidos();

        for (Pedido p : lista) {
            System.out.println(p.getNombre());
        }

        System.out.println("============== obtener producto  ==================");
        ControllerShein cs = new ControllerShein();

        ProductoShein p = cs.obtenerProducto("1");

        if (p != null) {

            System.out.println("Nombre: " + p.getName());
            System.out.println("Precio: " + p.getPrice());
            System.out.println("Imagen: " + p.getImage());

        } else {

            System.out.println("No se pudo obtener producto");

        }

        System.out.println(" ============== obtener producto pedido ===============");

        ControllerDetallePedido cd
                = new ControllerDetallePedido();

        var listap = cd.obtenerProductosPedido(1);

        for (DetallePedidoProducto pl : listap) {

            System.out.println(pl.getNombre());
            System.out.println(pl.getCantidad());

        }
        
        System.out.println(" ============== listar productos ==============");

        List<Pedido> listacp = cp.listarPedidos();

        System.out.println("Cantidad pedidos: " + lista.size());

        for(Pedido pcp : listacp){

            System.out.println(
                    pcp.getIdPedido() + " - " +
                    pcp.getNombre()
            );
        }

    }

}
    


