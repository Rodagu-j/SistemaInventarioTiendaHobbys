package demo.sistemainventario.model;

public class Juego extends Producto{

    private String plataforma;
    private String clasificacion;

    //Constructores
    public Juego() {
    }

    public Juego(String id, String nombreProducto, String marca, int annoLanzamiento, int stock, double precio, String plataforma, String clasificacion) {
        super(id, nombreProducto, marca, annoLanzamiento, stock, precio);
        this.plataforma = plataforma;
        this.clasificacion = clasificacion;
    }

    //Getters y Setters
    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    //Metodo abstracto de Producto
    @Override
    public double calcularPrecioCompra() {
        return 0;
    }
}
