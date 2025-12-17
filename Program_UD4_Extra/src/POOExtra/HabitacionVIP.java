package POOExtra;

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
