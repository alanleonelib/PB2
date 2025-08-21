package ar.edu.unlam.dominio;

public class Calculadora {
	
	private Integer primerNumeroEntero;
	private Integer segundoNumeroEntero;
	
	public Calculadora (Integer primerNumeroEntero, Integer segundoNumeroEntero) {
		
		this.primerNumeroEntero = primerNumeroEntero;
		this.segundoNumeroEntero = segundoNumeroEntero;
		
		
	}

	public Integer getSuma() {
		// TODO Auto-generated method stub
		return this.primerNumeroEntero + this.segundoNumeroEntero;
	}

	public Integer getResta() {
		// TODO Auto-generated method stub
		return this.primerNumeroEntero - this.segundoNumeroEntero;
	}

	public Integer getMultiplicacion() {
		// TODO Auto-generated method stub
		return this.primerNumeroEntero * this.segundoNumeroEntero;
	}

	public Integer getDivision() {
		// TODO Auto-generated method stub
		if(this.segundoNumeroEntero == 0) {
			
			return 0;
		}
		
		return this.primerNumeroEntero / this.segundoNumeroEntero;
	}
	
	

}
