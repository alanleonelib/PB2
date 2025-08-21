package ar.edu.unlam.dominio;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class GimnasioTest {
	
	private Gimnasio gimnasioEclipse;
	
	@Before
	public void inicializacion() {
		// @Before permite instanciar el objeto gimnasio antes de que se corra cada prueba
		this.gimnasioEclipse = new Gimnasio ();
		
		
	}
	
	@Test
	public void dadoQueExisteUnGimnasioConNombreYCapacidadCuandoConsultoSuCapacidadObtengo50() {
		
		
		
		// preparación:
		this.gimnasioEclipse.setNombre("Eclipse Gym");
		
		// ejecución:
		Integer capacidadDelGimnasioObtenida = this.gimnasioEclipse.getCapacidad();
		
		// verificación:
		Integer capacidadDelGimnasioEsperado = 50;
		
		assertEquals(capacidadDelGimnasioEsperado, capacidadDelGimnasioObtenida);
		
	}
	
	@Test
	public void dadoQueExisteUnGimnasioConNombreCuandoConsultoSuNombreObtengoEclipseGym() {
		
		
		
		// preparación:
		this.gimnasioEclipse.setNombre("Eclipse Gym");
		
		// ejecución:
		String nombreDelGimnasioObtenido = this.gimnasioEclipse.getNombre();
		
		// verificación:
		String nombreDelGimnasioEsperado = "Eclipse Gym";
		
		assertEquals(nombreDelGimnasioEsperado, nombreDelGimnasioObtenido);
		
	}
	
	@Test
	public void dadoQueExisteUnGimnasioCuandoInstancioUnObjetoUsandoElConstructorConSuNombreYConsultoElNombreObtengoEclipseGym() {
		
		// preparación:
				Gimnasio gimnasioEclipse = new Gimnasio("Eclipse Gym2");
				
				// ejecución:
				String nombreDelGimnasioObtenido = gimnasioEclipse.getNombre();
				
				// verificación:
				String nombreDelGimnasioEsperado = "Eclipse Gym2";
				
				assertEquals(nombreDelGimnasioEsperado, nombreDelGimnasioObtenido);
		
	}

}
