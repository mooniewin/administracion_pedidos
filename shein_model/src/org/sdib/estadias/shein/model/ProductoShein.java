
package org.sdib.estadias.shein.model;

/**
 *
 * @author emont
 */

// modelo objeto de transferencia -> representa producto obtenido desde api shein
public class ProductoShein {
    
    private String name;
    private double price;
    private String image;

    public ProductoShein() {
    }

    public ProductoShein(String name, double price, String image) {
        this.name = name;
        this.price = price;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    
    
}
