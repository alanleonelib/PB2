package ar.edu.unlam.dominio;


import java.time.LocalDate;

public class Venta {
    private Propiedad propiedad;
    private Cliente comprador;
    private LocalDate fecha;

    public Venta(Propiedad propiedad, Cliente comprador) {
        this.propiedad = propiedad;
        this.comprador = comprador;
        this.fecha = LocalDate.now();
    }

    @Override
    public String toString() {
        return "Venta{" +
                "propiedad=" + propiedad +
                ", comprador=" + comprador +
                ", fecha=" + fecha +
                '}';
    }
}
