package POOExtra;

public class Habitacion {
	private int nHabitacion;
	private int nOcupantes;
	private double precioPersona;
	
	public Habitacion(int nHabitacion, int nOcupantes, double precioPersona) {
		super();
		this.nHabitacion = nHabitacion;
		this.nOcupantes = nOcupantes;
		this.precioPersona = precioPersona;
	}
	
	public Habitacion() {
		
	}

	public int getnHabitacion() {
		return nHabitacion;
	}

	public void setnHabitacion(int nHabitacion) {
		this.nHabitacion = nHabitacion;
	}

	public int getnOcupantes() {
		return nOcupantes;
	}

	public void setnOcupantes(int nOcupantes) {
		this.nOcupantes = nOcupantes;
	}

	public double getPrecioPersona() {
		return precioPersona;
	}

	public void setPrecioPersona(double precioPersona) {
		this.precioPersona = precioPersona;
	}

	@Override
	public String toString() {
	    return "Habitacion [Nº Habitación=" + nHabitacion + ", Nº de Ocupantes=" + nOcupantes + ", Precio por persona="
	            + precioPersona;
	}
	
	public double obtenerPrecioHabitacion() {
		double precioFinal = nOcupantes * precioPersona;
		return precioFinal;
	}
	
}
