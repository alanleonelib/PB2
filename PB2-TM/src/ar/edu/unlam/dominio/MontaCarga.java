package ar.edu.unlam.dominio;

import java.util.ArrayList;
import java.util.HashSet;

public class MontaCarga {

	private Double pesoMaximoPermitido;
	private ArrayList<Carga> cargas;
	private HashSet<Carga> cargasSinDuplicados;

	public MontaCarga(Double pesoMaximoPermitido) {
		this.pesoMaximoPermitido = pesoMaximoPermitido;
		this.cargas = new ArrayList<>();
		this.cargasSinDuplicados = new HashSet<>();
	}

	public Double getPesoMaximoPermitido() {

		return this.pesoMaximoPermitido;

	}

	public void cargar(Carga carga) {
		// TODO Auto-generated method stub
		this.cargas.add(carga);

	}

	public boolean agregarCarga(Carga carga) {
		// TODO Auto-generated method stub
		boolean agregada = this.cargasSinDuplicados.add(carga);
		return agregada;

	}

	public Integer obtenerCantidadDeCargas() {
		// TODO Auto-generated method stub
		return this.cargas.size();
	}

	public boolean existe(Carga cargaABuscar) {

		// Este metodo tiene pruebas, es para mostrar como comparar con equals en lugar
		// de acceder al id del objeto en la colección
		
		// Carga 1
		// Carga 2
		// Carga 3

		for (Carga carga : this.cargas) {

			if (carga.equals(cargaABuscar)) {

				return true;

			}

		}

		return false;

	}

	public Double obtenerPesoCargado() {
		// TODO Auto-generated method stub
		Double totalCargado = 0.0;
		for (Carga carga : this.cargas) {
			totalCargado += carga.getPeso();

		}
		;

		return totalCargado;
	}

	public void vaciar() {
		// TODO Auto-generated method stub

		this.cargas.clear();

	}

}
