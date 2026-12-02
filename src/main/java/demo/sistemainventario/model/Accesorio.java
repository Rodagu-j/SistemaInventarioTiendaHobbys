package demo.sistemainventario.model;

public class Accesorio extends Producto {
    private String tipoPeriferico;
    private int garantia;

    public Accesorio(String id, String nombreProducto, String marca, int annoLanzamiento, int stock, double precio, String tipoPeriferico, int garantia) {
        super(id, nombreProducto, marca, annoLanzamiento, stock, precio);
        this.tipoPeriferico = tipoPeriferico;
        this.garantia = garantia;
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

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        if(garantia < 0 || garantia > 24){
            throw new IllegalArgumentException("La garantia debe estar entre 0 y 24 meses");
        }
        this.garantia = garantia;
    }

    @Override
    public double calcularPrecioCompra() {
        double precioFinal = precio;
        if (garantia > 0){
            return precioFinal = precio * garantia;
        }
        return precioFinal;
    }
}
