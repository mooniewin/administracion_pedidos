package org.sdib.estadias.shein.controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.sdib.estadias.shein.model.ProductoShein;

/**
 *
 * @author emont
 */
// consulta el producto en la api de shein
public class ControllerShein {

    public ProductoShein obtenerProducto(String productId) {

        ProductoShein producto = null;

        try {

            // construir url
            String endpoint
                    = "https://dummyjson.com/products/" + productId;

            URL url = new URL(endpoint);

            // abrir conexion http
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            // hacer petición get
            conn.setRequestMethod("GET");

            // verificar estatus
            int status = conn.getResponseCode();

            if (status == 200) {

                // leer lo que regresó la api
                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));

                // construir el string completo
                StringBuilder response = new StringBuilder();

                String linea;

                while ((linea = br.readLine()) != null) {
                    response.append(linea);
                }

                br.close();

                // convertir en json
                Gson gson = new Gson();

                JsonObject json
                        = gson.fromJson(response.toString(), JsonObject.class);

                producto = new ProductoShein();

                producto.setName(
                        json.get("title").getAsString()
                );

                producto.setPrice(
                        json.get("price").getAsDouble()
                );

                producto.setImage(
                        json.get("thumbnail").getAsString()
                );

            } else {

                System.out.println("Error HTTP: " + status);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return producto;

    }

}
