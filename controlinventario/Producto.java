package controlinventario;

/**
 * Representa un producto dentro del sistema de inventario.
 *
 * <p>Contiene información básica como SKU, categoría, nombre,
 * precio, cantidad en stock, ubicación y si tiene descuento.</p>
 *
 */
public class Producto {
    String sku;
    String cat;
    String name;
    double price;
    int stock;
    String location;
    boolean discount;

    /**
     * Crea un nuevo producto con todos sus atributos.
     *
     * @param sku      Código único del producto
     * @param cat      Categoría del producto
     * @param name     Nombre del producto
     * @param price    Precio unitario
     * @param stock    Cantidad disponible
     * @param location Ubicación física
     * @param discount Indica si tiene descuento
     */

    public Producto(String sku,
                    String cat,
                    String name,
                    double price,
                    int stock,
                    String location,
                    boolean discount) {
        this.sku = sku;
        this.cat = cat;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.location = location;
        this.discount = discount;
    }
}
