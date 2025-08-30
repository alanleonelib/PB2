package ar.edu.unlam.dominio;


import java.util.*;

public class Inmobiliaria {
    private Map<Integer, Propiedad> propiedades = new HashMap<>();
    private Set<Cliente> clientes = new HashSet<>();
    private List<Venta> ventas = new ArrayList<>();

    public void agregarPropiedad(Propiedad p) {
        this.propiedades.put(p.getCodigo(), p);
    }

    public void modificarPropiedad(int codigo, double nuevoPrecio, String nuevoPropietario) {
        Propiedad p = propiedades.get(codigo);
        if (p != null) {
            p.setPrecio(nuevoPrecio);
            p.setPropietario(nuevoPropietario);
        }
    }

    public boolean agregarCliente(Cliente c) {
        return clientes.add(c); // No permite DNI repetidos
    }

    public List<Propiedad> buscarPorPrecio(double min, double max) {
        List<Propiedad> resultado = new ArrayList<>();
        for (Propiedad p : propiedades.values()) {
            if (p.getPrecio() >= min && p.getPrecio() <= max) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public List<Propiedad> buscarPorCiudad(String ciudad) {
        List<Propiedad> resultado = new ArrayList<>();
        for (Propiedad p : propiedades.values()) {
            if (p.getCiudad().equalsIgnoreCase(ciudad)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public void realizarVenta(int codigoPropiedad, Cliente comprador) {
        Propiedad p = propiedades.get(codigoPropiedad);
        if (p != null && clientes.contains(comprador)) {
            ventas.add(new Venta(p, comprador));
            propiedades.remove(codigoPropiedad);
        }
    }

    public List<Venta> getVentas() {
        return ventas;
    }
}

