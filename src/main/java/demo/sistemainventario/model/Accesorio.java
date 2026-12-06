package demo.sistemainventario.model;

public class Accesorio extends Producto implements Garantizable {
    private String tipoPeriferico;
    private String condicion;

    public Accesorio(String codigo, String nombreProducto, String marca, int annoLanzamiento, int stock, double precio, String estado, Proveedor proveedor, String tipoPeriferico, String condicion) {
        super(codigo, nombreProducto, marca, annoLanzamiento, stock, precio, estado, proveedor);
        setTipoPeriferico(tipoPeriferico);
        setCondicion(condicion);
    }

    public String getTipoPeriferico() {
        return tipoPeriferico;
    }

    public void setTipoPeriferico(String tipoPeriferico) {
        if(tipoPeriferico == null || tipoPeriferico.trim().isEmpty()){
            throw new IllegalArgumentException("EL tipo de periferico no puede ser nulo ni estar vacio");
        }
        this.tipoPeriferico = tipoPeriferico;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        if(condicion == null || condicion.trim().isEmpty()){
            throw new IllegalArgumentException("La condicion no puede ser nulo ni estar vacio");
        }
        this.condicion = condicion;
    }

    @Override
    public double calcularPrecioCompra() {

        int garantia = obtenerMesesGarantia();
        double precioFinal = getPrecio();
        if (garantia > 0){
            return precioFinal + 500 * garantia;
        }
        return precioFinal;
    }

    @Override
    protected String patronCodigo() {
        return "AC-[A-Z]{2}\\d{3}";
    }

    @Override
    protected String mensajeCodigo() {
        return "El código de un accesorio debe tener el formato AC-CT102 (AC- y 2 letras mayúsculas y 3 dígitos)";
    }

    @Override
    public String getTipoProducto() {
        return "Accesorio";
    }

    @Override
    public int obtenerMesesGarantia() {
        if(condicion.equals("Nueva")){
            return 6;
        } else if(condicion.equals("Reacondicionada")){
            return 3;
        } else if(condicion.equals("Usada")){
            return 0;
        }
        return 0;
    }
}
