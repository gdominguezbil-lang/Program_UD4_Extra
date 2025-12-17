package POOExtra;

/* 3.
 * Es necesario crear la clase "HabitacionVip" la cual heredará de la clase "Habitacion" (0,05p.) 
 * y además tendrá un nuevo atributo de tipo double denominado "suplementoVip" (0,05p.). 
 * Es necesario definir el constructor sin parámetros (0,05p.) y con TODOS los parámetros de esta nueva clase 
 * (este último constructor deberá hacer uso de la herencia) (0,20p.), el getter (0,05p.) y el setter (0,05p.) del nuevo atributo y el método toString (0,20p.). 
 * En el caso de las habitaciones VIP, el precio de la habitación se calculará 
 * multiplicando el precio de la habitación por el número de ocupantes y sumándole el suplementoVip (0,20p.).
 */

public class HabitacionVIP extends Habitacion {
	private double suplementoVIP;

	public HabitacionVIP(int nHabitacion, int nOcupantes, double precioPersona, double suplementoVIP) {
		super(nHabitacion, nOcupantes, precioPersona); // Llama al constructor de Habitacion
		this.suplementoVIP = suplementoVIP;
	}

	public HabitacionVIP() {

	}

	public double getSuplementoVIP() {
		return suplementoVIP;
	}

	public void setSuplementoVIP(double suplementoVIP) {
		this.suplementoVIP = suplementoVIP;
	}

	@Override
	public double obtenerPrecioHabitacion() {
		return (getnOcupantes() * getPrecioPersona()) + suplementoVIP;
	}

	@Override
	public String toString() {
		return super.toString() + ", Suplemento VIP=" + suplementoVIP + "]";
	}

}
