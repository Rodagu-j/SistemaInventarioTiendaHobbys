package demo.sistemainventario.model;

public class Proveedor {
    private String rut;
    private String razonSocial;
    private String telefono;
    private String ciudad;

    public Proveedor(String rut, String razonSocial, String telefono, String ciudad) {
        setRut(rut);
        setRazonSocial(razonSocial);
        setTelefono(telefono);
        setCiudad(ciudad);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if(rut == null || rut.trim().isEmpty()){
            throw new IllegalArgumentException("El RUT no puede ser nulo ni estar vacio");
        }
        this.rut = rut;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        if(razonSocial == null || razonSocial.trim().isEmpty()){
            throw new IllegalArgumentException("La razon social no puede ser nulo ni estar vacio");
        }
        this.razonSocial = razonSocial;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if(telefono == null || telefono.trim().isEmpty()){
            throw new IllegalArgumentException("El telefono no puede ser nulo ni estar vacio");
        }
        this.telefono = telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        if(ciudad == null || ciudad.trim().isEmpty()){
            throw new IllegalArgumentException("La ciudad no puede ser nulo ni estar vacio");
        }
        this.ciudad = ciudad;
    }
}
