package demo.sistemainventario.model;

public class Juego extends Producto{

    private String plataforma;
    private String clasificacion;

    //Constructor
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
        if(plataforma == null || plataforma.trim().isEmpty()){
            throw new IllegalArgumentException("Plataforma no puede ser nulo ni estar vacio");
        }
        this.plataforma = plataforma;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        if(clasificacion == null || clasificacion.trim().isEmpty()){
            throw new IllegalArgumentException("La clasificacion no puede ser nulo ni estar vacia");
        }
        this.clasificacion = clasificacion;
    }

    //Metodo abstracto de Producto
    @Override
    public double calcularPrecioCompra() {
        double precioFinal = precio;
        if( ANIO_ACTUAL - annoLanzamiento > 5){
            precioFinal = precio * 0.85;
        }
        return precioFinal;
    }
}
