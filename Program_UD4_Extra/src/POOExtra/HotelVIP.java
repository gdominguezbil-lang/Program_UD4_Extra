package POOExtra;

/* 4.
 * Es necesario crear la clase "HotelVip" compuesta de 2 atributos: un string "nombre" (0,05p.) 
 * para el nombre del hotel y un ArrayList de objetos de tipo "HabitacionVip" (0,10p.) 
 * Es necesario definir el constructor sin parámetros (0,05p.), el getter y setter del atributo "nombre" (0,10p.) 
 * y el metodo anadirHabitacion el cual añadirá un objeto al atributo ArrayList (0,20p.) y el método toString (0,30p.). 
 * El método toString deberá imprimir el contenido del ArrayList también.
 */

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
