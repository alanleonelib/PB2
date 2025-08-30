package ar.edu.unlam.dominio;

import org.junit.Test;
import static org.junit.Assert.*;

public class TestDeInmobiliaria {

    @Test
    public void testAgregarClienteUnico() {
        Inmobiliaria inmo = new Inmobiliaria();
        Cliente c1 = new Cliente("Juan", "123");
        Cliente c2 = new Cliente("Pedro", "123");

        assertTrue(inmo.agregarCliente(c1));
        assertFalse(inmo.agregarCliente(c2)); // mismo DNI no debería entrar
    }

    @Test
    public void testAgregarYModificarPropiedad() {
        Inmobiliaria inmo = new Inmobiliaria();
        Propiedad p1 = new Propiedad(1, "Casa", "Morón", 100000, "Carlos");
        inmo.agregarPropiedad(p1);

        inmo.modificarPropiedad(1, 120000, "María");
        Propiedad propiedadModificada = inmo.buscarPorCiudad("Morón").get(0);

        assertEquals(120000, propiedadModificada.getPrecio(), 0.01);
        assertEquals("María", propiedadModificada.getPropietario());
    }

    @Test
    public void testBuscarPorRangoDePrecios() {
        Inmobiliaria inmo = new Inmobiliaria();
        
        Propiedad p1 = new Propiedad(1, "Depto", "CABA", 50000, "Ana");
        Propiedad p2 = new Propiedad(2, "Casa", "CABA", 150000, "Luis");
        
        inmo.agregarPropiedad(p1);
        inmo.agregarPropiedad(p2);

        assertEquals(1, inmo.buscarPorPrecio(40000, 80000).size());
        assertEquals(2, inmo.buscarPorPrecio(40000, 200000).size());
    }

    @Test
    public void testRealizarVenta() {
        Inmobiliaria inmo = new Inmobiliaria();
        Propiedad p1 = new Propiedad(1, "PH", "Haedo", 80000, "Roberto");
        Cliente comprador = new Cliente("Juan", "123");

        inmo.agregarPropiedad(p1);
        inmo.agregarCliente(comprador);
        inmo.realizarVenta(1, comprador);

        assertTrue(inmo.getVentas().size() == 1);
        assertTrue(inmo.buscarPorCiudad("Haedo").isEmpty()); // ya no debería estar
    }
}