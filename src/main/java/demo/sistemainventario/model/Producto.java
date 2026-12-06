package demo.sistemainventario.model;

import java.time.Year;
import java.util.List;

public abstract class Producto {

    //Variable para conseguir el año actual gracias a el paquete java.time
    public static final int ANIO_ACTUAL = Year.now().getValue();

    //List de Strings ESTADOS para definir los estados posibles del producto
    public static final List<String> ESTADOS = List.of("En bodega", "En vitrina", "Reservado", "Vendido");


    private final String codigo;
    public int getObtenerMesesGarantia;
    private String nombreProducto;
    private String marca;
    private int annoLanzamiento;
    private int stock;
    private double precio;
    private String estado;
    private Proveedor proveedor;


    //Constructor


    public Producto(String codigo, String nombreProducto, String marca, int annoLanzamiento, int stock, double precio, String estado, Proveedor proveedor) {
        if (codigo == null || !codigo.matches(patronCodigo())) {
            throw new IllegalArgumentException(mensajeCodigo());
        }
        this.codigo = codigo;
        setNombreProducto(nombreProducto);
        setMarca(marca);
        setAnnoLanzamiento(annoLanzamiento);
        setStock(stock);
        setPrecio(precio);
        setEstado(estado);
        setProveedor(proveedor);
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        if (nombreProducto == null || nombreProducto.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del producto no puede ser nulo ni estar vacío");
        }
        this.nombreProducto = nombreProducto;
    }

    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca){
        if(marca == null || marca.trim().isEmpty()){
            throw new IllegalArgumentException("La marca no puede ser nula ni estar vacía");
        }
        this.marca = marca;
    }

    public int getAnnoLanzamiento(){
        return annoLanzamiento;
    }

    public void setAnnoLanzamiento(int annoLanzamiento){
        if(annoLanzamiento > ANIO_ACTUAL || annoLanzamiento < 2000){
            throw new IllegalArgumentException("El año de lanzamiento debe estar entre 2000 y " + ANIO_ACTUAL);
        }
        this.annoLanzamiento = annoLanzamiento;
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

    public String getCodigo() {
        return codigo;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        if(proveedor == null){
            throw new IllegalArgumentException("Debe seleccionar un proveedor");
        }
        this.proveedor = proveedor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || !ESTADOS.contains(estado)) {
            throw new IllegalArgumentException(
                    "El estado debe ser uno de: " + String.join(", ", ESTADOS));
        }
        this.estado = estado;
    }


    //Metodo abstracto
    public abstract double calcularPrecioCompra();
    protected abstract String patronCodigo();
    protected abstract String mensajeCodigo();
    public abstract String getTipoProducto();

    @Override
    public String toString() {
        return "Producto{" +
                "codigo='" + codigo + '\'' +
                ", nombreProducto='" + nombreProducto + '\'' +
                ", marca='" + marca + '\'' +
                ", annoLanzamiento=" + annoLanzamiento +
                ", stock=" + stock +
                ", precio=" + precio +
                ", estado='" + estado + '\'' +
                ", proveedor=" + proveedor +
                '}';
    }
}

