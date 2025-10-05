package entrega1gh;
import java.util.Scanner;

public class Lapiz {
	protected String color;
	protected String dureza; 
	protected double longitud;

	    public Lapiz(String color, String dureza, double longitud) {
	        this.color = color;
	        this.dureza = dureza;
	        this.longitud = longitud;
	    }

	    public void escribir(String texto) {
	    	Scanner sc = new Scanner(System.in);
	        System.out.print("Introduce el texto que quieres escribir con el lápiz (" + dureza + "): ");
	        String texto1 = sc.nextLine();
	        System.out.println("Escribiendo: \"" + texto1 + "\"");
	    }

	    public void mostrarInfo() {
	        System.out.println("Lápiz [Color: " + color + ", Dureza: " + dureza +
	                ", Longitud: " + longitud + " cm)");
	    }
	}

	class LapizColor extends Lapiz {
	    private String tipoColor; 

	    public LapizColor(String tipoColor, double longitud) {
	        super("Madera", "Color", longitud);
	        this.tipoColor = tipoColor;
	    }

	    public void pintar(String dibujo) {
	        System.out.println("Pintando '" + dibujo + "' con lápiz de color " + tipoColor + ".");
	    }

	    public void mostrarInfo() {
	        System.out.println("Lápiz de Color [Color: " + tipoColor + ", Longitud: " + longitud +
	                " cm");
	    }
	}

	class LapizCarbon extends Lapiz {
	    private boolean esProfesional;

	    public LapizCarbon(String dureza, double longitud, boolean esProfesional) {
	        super("Negro", dureza, longitud);
	        this.esProfesional = esProfesional;
	    }

	    public void escribir(String texto) {
	        String tipo = esProfesional ? "profesional" : "estándar";
	        System.out.println("Escribiendo (carbón " + tipo + ") con dureza " + dureza + ": " + texto);
	    }

	    public void mostrarInfo() {
	        System.out.println("Lápiz de Carbón [Dureza: " + dureza + ", Profesional: " + esProfesional +
	                ", Longitud: " + longitud + " cm]");
	    }
	    
	    
}
