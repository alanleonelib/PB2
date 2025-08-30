package ar.edu.unlam.dominio;


public class Propiedad {
    private int codigo;
    private String tipo; // Casa, Departamento, PH, Terreno, Campo
    private String ciudad;
    private double precio;
    private String propietario;

    public Propiedad(int codigo, String tipo, String ciudad, double precio, String propietario) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.ciudad = ciudad;
        this.precio = precio;
        this.propietario = propietario;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    @Override
    public String toString() {
        return "Propiedad{" +
                "codigo=" + codigo +
                ", tipo='" + tipo + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", precio=" + precio +
                ", propietario='" + propietario + '\'' +
                '}';
    }
}
