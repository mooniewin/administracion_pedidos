package org.sdib.estadias.shein.rest;

import com.google.gson.Gson;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.sdib.estadias.shein.controller.ControllerDetallePedido;
import org.sdib.estadias.shein.controller.ControllerPedido;
import org.sdib.estadias.shein.model.DetallePedidoProducto;

/**
 *
 * @author emont
 */
@Path("pedido")
public class RESTShein {

    //obtener productos de un pedido
    @Path("productos")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response obtenerProductosPedido(@QueryParam("idPedido") int idPedido) {

        String out;
        Gson gson = new Gson();
        ControllerDetallePedido cd;

        try {

            cd = new ControllerDetallePedido();
            List<DetallePedidoProducto> lista = cd.obtenerProductosPedido(idPedido);

            out = gson.toJson(lista);

        } catch (Exception e) {

            out = """
                  {"error":"No se pudo obtener el detalle del pedido"}
                  """;

            e.printStackTrace();
        }

        return Response.status(Response.Status.OK).entity(out).build();

    }

    @Path("listar")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response listarPedidos() {

        String out;
        Gson gson = new Gson();

        try {

            ControllerPedido cp = new ControllerPedido();

            out = gson.toJson(cp.listarPedidos());

        } catch (Exception e) {

            out = """
              {"error":"No se pudieron obtener los pedidos"}
              """;

            e.printStackTrace();
        }

        return Response.status(Response.Status.OK)
                .entity(out)
                .build();
    }

}
