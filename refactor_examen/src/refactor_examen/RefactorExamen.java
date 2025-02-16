package refactor_examen;

public class RefactorExamen {
	
    public static double calcularArea(double r) {
        return 3.1416 * r * r;
    }

    public static double longitud(double r, int x) {
        return 2 * 3.1416 * r;
    }

    public static double calcularVolumenEsfera(double r) {
        return (4.0 / 3.0) * 3.14 * r * r * r;
    }

    public static void main(String[] args) {
        double r = 5.0;
        System.out.println("Radio: " + r);
        System.out.println("Área: " + calcularArea(r));
        System.out.println("Longitud: " + longitud(r, 0));
        System.out.println("Semicircunferencia: " + (3.1416 * r));
        System.out.println("Volumen de la esfera: " + calcularVolumenEsfera(r));
    }
}
