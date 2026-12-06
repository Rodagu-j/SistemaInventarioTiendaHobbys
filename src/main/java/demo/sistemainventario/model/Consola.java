package demo.sistemainventario.model;

public class Consola extends Producto implements Garantizable{

    private int almacenamiento;
    private String condicion;

    //Constructor


    public Consola(String codigo, String nombreProducto, String marca, int annoLanzamiento, int stock, double precio, String estado, Proveedor proveedor, int almacenamiento, String condicion) {
        super(codigo, nombreProducto, marca, annoLanzamiento, stock, precio, estado, proveedor);
        setAlmacenamiento(almacenamiento);
        setCondicion(condicion);
    }

    //Getters y Setters
    public int getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(int almacenamiento) {
        if( 32 > almacenamiento || almacenamiento > 2000){
            throw new IllegalArgumentException("El almacenamiento debe estar entre 32 y 2000 GB");
        }

        this.almacenamiento = almacenamiento;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        if (condicion == null || condicion.trim().isEmpty()){
            throw new IllegalArgumentException("La condicion no puede ser nula ni estar vacia");
        }
        this.condicion = condicion;
    }

    //Metodo abstracto de Producto
    @Override
    public double calcularPrecioCompra() {
        double precioFinal = getPrecio();
        if (getCondicion().equals("Nueva")){
            precioFinal += 15000;
        }else if (getCondicion().equals("Usada")){
            precioFinal = precioFinal * 0.80;
        }
        return precioFinal;
    }

    @Override
    protected String patronCodigo() {
        return "CS-\\d{4}";
    }

    @Override
    protected String mensajeCodigo() {
        return "El código de una consola debe tener el formato CS-0456 (CS- y 4 dígitos)";
    }

    @Override
    public String getTipoProducto() {
        return "Consola";
    }

    @Override
    public int obtenerMesesGarantia() {
        if(condicion.equals("Nueva")){
            return 12;
        }else if(condicion.equals("Reacondicionada")){
            return 6;
        } else if (condicion.equals("Usada")) {
            return 0;
        }

        //return requerido por el metodo se puede simplificar eliminando el else if de "Usada"
        return 0;
    }
}
