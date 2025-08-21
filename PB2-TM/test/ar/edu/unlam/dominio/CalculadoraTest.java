package ar.edu.unlam.dominio;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class CalculadoraTest {
	
	private Calculadora calculadora;
	
	@Before
	public void inicializacionDeCalculadora() {
		
		this.calculadora = new Calculadora(3,2);
		
		
	}
	
	@Test
	public void dadoQueExistenDosNumerosEnterosCuandoSumoAmbosNumerosEntoncesObtengo5 () {
		
		
		//Integer primerNumeroASumar = 3;
		//Integer segundoNumeroASumar = 1;
		Integer resultadoEsperado = 5;
		Integer resultadoObtenido = this.calculadora.getSuma();
		
		assertEquals(resultadoEsperado, resultadoObtenido);
		
		
	}
	
	
	@Test
	public void dadoQueExistenDosNumerosEnterosCuandoRestoAmbosNumerosEntoncesObtengo1 () {
		
		Integer resultadoEsperado = 1;
		Integer resultadoObtenido = this.calculadora.getResta();
		
		assertEquals(resultadoEsperado, resultadoObtenido);
		
		
	}
	
	@Test
	public void dadoQueExistenDosNumerosEnterosCuandoMultiplicoAmbosNumerosEntoncesObtengo6 () {
		
		
		Integer resultadoEsperado = 6;
		Integer resultadoObtenido = this.calculadora.getMultiplicacion();
		
		assertEquals(resultadoEsperado, resultadoObtenido);
		
	}
	
	@Test
	public void dadoQueExistenDosNumerosEnterosCuandoDividoAmbosNumerosEntoncesObtengo1 () {
		
		Integer resultadoEsperado = 1;
		Integer resultadoObtenido = this.calculadora.getDivision();
		
		assertEquals(resultadoEsperado, resultadoObtenido);
		
		
	}
	
	@Test
	public void dadoQueElDivisorEsCeroEntoncesElResultadoDeLaDivisionEs0 () {
		
		Calculadora calculadoraConDivisorCero = new Calculadora (10,0);
		Integer resultadoEsperado = 0;
		Integer resultadoObtenido = calculadoraConDivisorCero.getDivision();
		
		assertEquals(resultadoEsperado, resultadoObtenido);
		
		
	}

}
