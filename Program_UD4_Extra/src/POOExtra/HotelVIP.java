package POOExtra;

import java.util.ArrayList;

public class HotelVIP {
    private String nombre;
    private ArrayList<HabitacionVIP> habitacionesVip;

    public HotelVIP() {
        this.habitacionesVip = new ArrayList<>();
    }

    public HotelVIP(String nombre) {
        this();
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void anadirHabitacion(HabitacionVIP habitacion) {
        if (habitacion != null) {
            this.habitacionesVip.add(habitacion);
        }
    }
    @Override
    public String toString() {
        return "HotelVip[nombre=" + nombre + ", habitacionesVip=" + habitacionesVip + "]";
    }

}
