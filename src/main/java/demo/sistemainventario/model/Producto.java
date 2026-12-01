package demo.sistemainventario.model;

import java.time.Year;

public abstract class Producto {
protected static final int ANIO_ACTUAL = Year.now().getValue();

protected String id;
protected String nombreProducto;
protected String marca;
protected int annoLanzamiento;
protected int stock;
protected double precio;

    //Constructor Sin parámetros
    public Producto() {
    }

    //Constructor con parámetros


    public Producto(String id, String nombreProducto, String marca, int annoLanzamiento, int stock, double precio) {
        this.id = id;
        this.nombreProducto = nombreProducto;
        this.marca = marca;
        this.annoLanzamiento = annoLanzamiento;
        this.stock = stock;
        this.precio = precio;
    }

    //Getters y Setters con validación
    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()){
            throw new IllegalArgumentException("La id no puede ser nula ni estar vacia");
        }
        this.id = id;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        if (nombreProducto == null || nombreProducto.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del producto no puede ser nulo ni estar vacio");
        }
        this.nombreProducto = nombreProducto;
    }

    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca){
        if(marca == null || marca.trim().isEmpty()){
            throw new IllegalArgumentException("La marca no puede ser nula ni estar vacia");
        }
    }

    public int getAnnoLanzamiento(){
        return annoLanzamiento;
    }

    public void setAnnoLanzamiento(int annoLanzamiento){
        if(annoLanzamiento > ANIO_ACTUAL || annoLanzamiento < 2000){
            throw new IllegalArgumentException("El año de lanzamiento debe estar entre 2000 y " + ANIO_ACTUAL);
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if(stock < 0){
            throw new IllegalArgumentException("El Stock debe ser mayor o igual a 0");
        }
        this.stock = stock;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if(precio < 1000 || precio > 1500000){
            throw new IllegalArgumentException("El precio base debe estar entre $1.000 y $1.500.000 ");
        }
        this.precio = precio;
    }

    //Metodo abstracto
    public abstract double calcularPrecioCompra();


    @Override
    public String toString() {
        return "Producto{" +
                "id='" + id + '\'' +
                ", nombreProducto='" + nombreProducto + '\'' +
                ", marca='" + marca + '\'' +
                ", annoLanzamiento=" + annoLanzamiento +
                ", stock=" + stock +
                ", precio=" + precio +
                '}';
    }
}
