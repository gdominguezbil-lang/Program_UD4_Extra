package POOExtra;

/* 1.  
 * Dado el fichero adjunto, es necesario crear la clase "Habitacion" 
 * cuyos atributos estarán basados en los campos de dicho fichero. 
 * El precio se tratará como un entero (0,15p.).
 */

public class Habitacion {
	private int nHabitacion;
	private int nOcupantes;
	private double precioPersona;
	
/* 2. 
 * Es necesario definir adicionalmente: el constructor sin parámetros (0,05p.),
 * el constructor con TODOS los parámetros (0,10p.), los getters (0,15p.) y
 * setters (0,15p.) de TODOS los parámetros, el método toString (0,10p.) y el
 * método obtenerPrecioHabitacion que devolverá el precio final de la
 * habitación. Para calcular el precio de la habitación será necesario
 * multiplicar el atributo que hace referencia al precio de la habitación por
 * persona por el atributo que hace referencia a el número de ocupantes
 * (0,20p.).
 */
	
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
