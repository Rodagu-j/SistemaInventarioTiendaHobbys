package demo.sistemainventario.model;

public class Videojuego extends Producto{

    private String plataforma;
    private String clasificacion;

    //Constructor


    public Videojuego(String codigo, String nombreProducto, String marca, int annoLanzamiento, int stock, double precio, String estado, Proveedor proveedor, String plataforma, String clasificacion) {
        super(codigo, nombreProducto, marca, annoLanzamiento, stock, precio, estado, proveedor);
        setPlataforma(plataforma);
        setClasificacion(clasificacion);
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
        double precioFinal = getPrecio();
        if( ANIO_ACTUAL - getAnnoLanzamiento() > 5){
            precioFinal = getPrecio() * 0.85;
        }
        return precioFinal;
    }

    @Override
    protected String patronCodigo() {
          return "VJ-\\d{5}";
    }

    @Override
    protected String mensajeCodigo() {
        return "El código de un videojuego debe tener el formato VJ-00123 (VJ- y 5 dígitos)";
    }

    @Override
    public String getTipoProducto() {
        return "Videojuego";
    }
}
