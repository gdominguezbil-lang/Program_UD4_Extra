package POOExtra;

import java.util.Scanner;
import java.io.*;
import java.util.ArrayList;

public class HotelAPP {
	
	void main() {
		
		/* 5.
		 * Una vez creadas las clases, será necesario crear una clase "Aplicacion" en cuyo main se cargue el contenido del fichero 
		 * adjunto (ignorando la cabecera) en un ArrayList de objetos de la clase "Habitacion" (0,65p.).
		 */
		
		try {
			int cantidadHabitaciones = 0;
			String linea;
			String carga[];
			ArrayList<Habitacion> habitacionList = new ArrayList<Habitacion>();
			ArrayList<HabitacionVIP> habitacionesVIPList = new ArrayList<HabitacionVIP>();
			
			File file = new File("./src/habitaciones.txt");
			Scanner scReader1 = new Scanner(file);
			Scanner sc = new Scanner(System.in);
			
			//Leemos la primera y nos saltamos la cabecilla
			scReader1.nextLine();
			
			//Vamos leyendo cuantas habitaciones hay y definiendo los arraylists
			while(scReader1.hasNextLine()) {
				linea = scReader1.nextLine();
				Habitacion habitacion = new Habitacion();
				carga = linea.split(":");
				habitacion.setnHabitacion(Integer.parseInt(carga[0]));
				habitacion.setnOcupantes(Integer.parseInt(carga[1]));
				habitacion.setPrecioPersona(Double.parseDouble(carga[2]));
				habitacionList.add(habitacion);
				
				cantidadHabitaciones++;
			}
			
			/* 6.
			 * Posteriormente se recorrerá el array y por cada objeto contenido en el array se imprimirá su contenido 
			 * utilizando el método toString (0,25p.) y se calculará e imprimirá también su precio de habitación (0,25p.). 
			 * Antes de ello se imprimirá el título "Habitaciones:" (0,05p.).
			 */
			
			System.out.println("\n----------- HABITACIONES: -----------");
			
			for(int i = 0; i < habitacionList.size(); i++) {
				System.out.println(habitacionList.get(i).toString() + "\nPrecio FINAL: " + habitacionList.get(i).obtenerPrecioHabitacion() + "\n");
			}
			
			System.out.println("Hay " + cantidadHabitaciones + " habitaciones.");
			scReader1.close();
			
			/* 7.
			 * Posteriormente se creará un ArrayList de objetos de la clase "HabitacionVip" y se crearán e introducirán 3 objetos de dicha clase por código (0,6p.). 
			 */
			
			habitacionesVIPList.add(new HabitacionVIP(502, 2, 40.4, 100));
			habitacionesVIPList.add(new HabitacionVIP(505, 1, 75.0, 20.0));
			habitacionesVIPList.add(new HabitacionVIP(503, 4, 150.0, 60.0));
			
			/* 8.
			 * Posteriormente se recorrerá el array y por cada objeto contenido en el array se imprimirá 
			 * su contenido utilizando el método toString (0,25p.) y se calculará e imprimirá también su precio de habitación (0,25p.).  
			 * Antes de ello es necesario imprimir el título "Habitaciones VIP:" (0,05p.).
			 */
			
			System.out.println("\n----------- HABITACIONES VIP: -----------");
			
			for (int i = 0; i < habitacionesVIPList.size(); i++) {
			    System.out.println(habitacionesVIPList.get(i).toString());
			    System.out.println("Precio FINAL VIP: " + habitacionesVIPList.get(i).obtenerPrecioHabitacion() + "\n");
			}
			
			/* 9.
			 * Posteriormente se crearán dos objetos de la clase "HotelVip" vacíos (0,20p.).
			 */
			
			HotelVIP hotel1 = new HotelVIP();
			HotelVIP hotel2 = new HotelVIP();
			
			/* 10.
			 * Se modificará el nombre de los hoteles a "Hotel1" y "Hotel2" respectivamente (0,20p.).
			 */
			
			hotel1.setNombre("El silencio");
			hotel2.setNombre("El ruido");
			
			/* 11.
			 * Se añadirán las dos primeras habitaciones vip del ArrayList del apartado 7 al primer hotel (0,40p.) y la última habitación vip al segundo hotel (0,20p.). 
			 */
			
			hotel1.anadirHabitacion(habitacionesVIPList.get(0));
			hotel1.anadirHabitacion(habitacionesVIPList.get(1));
			hotel2.anadirHabitacion(habitacionesVIPList.get(2));
			
			/* 12.
			 * Se imprimirá cada objeto de la clase "HotelVip" utilizando el método toString (0,30p.). Antes de ello se imprimirá el título "Hoteles VIP:" (0,05p.). 
			 */
			
			System.out.println("\n----------- "+hotel1.getNombre() + ": -----------");
			System.out.println(hotel1.toString() + "\n");
			System.out.println("----------- "+hotel2.getNombre() + ": ----------- ");
			System.out.println(hotel2.toString() + "\n");
			
			modificarHabitacion(habitacionList, sc, file);
			sc.close();
			
		} catch (FileNotFoundException e) {
			System.out.println("[!] ERROR : Archivo no encontrado :C");
		}
	}
	
	/* 13.
	 * Finalmente es necesario preguntar al usuario: "Introduzca el número de habitación cuyo nº de ocupantes desea modificar:" (0,05p.) 
	 * y el programa deberá capturar el dato (0,05p.) y validar que el número de habitación introducido por el usuario 
	 * exista en el ArrayList de objetos de la clase "Habitacion" (0,30p.). En caso negativo, mostrará el mensaje 
	 * "El número de habitación introducido no existe." (0,05p.) y el programa finalizará. 
	 * En caso afirmativo, es necesario preguntar al usuario: "Introduzca el nuevo nº de ocupantes:" (0,05p.) y el programa deberá 
	 * capturar el dato (0,05p.) y validar que el número de ocupantes introducido esté entre 1 y 4 (0,15p.). En caso negativo, 
	 * mostrará el mensaje "El número de ocupantes introducido no es correcto." (0,05p.) y el programa finalizará. En caso afirmativo, 
	 * el programa deberá modificar el dato en el objeto en el ArrayList y calcular e imprimir el nuevo precio de la habitación (0,15p.), 
	 * imprimir el contenido del ArrayList de nuevo (0,20p.), guardar el contenido del ArrayList de habitaciones en el fichero (0,65p.) y el programa finalizará.
	 */
	
	public void modificarHabitacion(ArrayList<Habitacion> habitacionList, Scanner sc, File file) {
		System.out.println("\n\n ======== INTRODUCE Nº DE HABITACION DE CUYOS DATOS QUIERAS MODIFICAR ========");
		int introdNH = Integer.parseInt(sc.nextLine());
		int introdNO;
		int pos = -1;
		
		for(int i = 0; i < habitacionList.size(); i++) {
			if(introdNH == habitacionList.get(i).getnHabitacion()) {
				pos = i;
			}
		}
		if(pos == -1){
			System.out.println("[!] ERROR : No hay habitación con ese índice...");
			return;
		}
		System.out.println("Introduzca la nueva cantidad de ocupantes: ");
		introdNO = Integer.parseInt(sc.nextLine());
		if(introdNO <= 0 || introdNO >=5) {
			System.out.println("[!] ERROR : Introduzca un número válido");
			return;
		}
		habitacionList.get(pos).setnOcupantes(introdNO);
		System.out.println("El nuevo precio total es el siguiente: \n--------------------------------");
		for(int i = 0; i < introdNO; i++) {
			System.out.println( "+" + habitacionList.get(pos).getPrecioPersona() + "      (una persona)");
		}
		System.out.println("=============================");
		System.out.println(habitacionList.get(pos).obtenerPrecioHabitacion() + "€");
		
		try {
			PrintWriter pw = new PrintWriter(file);
			String cabeza = "numeroHabitacion:numeroOcupantes:precioPersona";
			pw.println(cabeza);
			for(int i = 0; i < habitacionList.size(); i++) {
				pw.println(habitacionList.get(i).getnHabitacion() + ":" + habitacionList.get(i).getnOcupantes() + ":" + habitacionList.get(i).getPrecioPersona());
			}
			pw.close();
			System.out.println("[?] AVISO : Se ha guardado correctamente...");
		} catch (FileNotFoundException e) {
			System.out.println("[!] ERROR : No se ha podido guardar porque el archivo no ha sido encontrado...");
		}
		
	}
}
