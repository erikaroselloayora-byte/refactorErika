package refactor_examen;

public class RefactorExamen {
	
    public static double calcularArea(double radio) {
        return 3.1416 * radio * radio;
    }

    public static double longitud(double radio, int x) {
        return 2 * 3.1416 * radio;
    }

    public static double calcularVolumenEsfera(double radio) {
        return (4.0 / 3.0) * 3.14 * radio * radio * radio;
    }

    public static void main(String[] args) {
        double radio = 5.0;
        System.out.println("Radio: " + radio);
        System.out.println("Área: " + calcularArea(radio));
        System.out.println("Longitud: " + longitud(radio, 0));
        System.out.println("Semicircunferencia: " + (3.1416 * radio));
        System.out.println("Volumen de la esfera: " + calcularVolumenEsfera(radio));
    }
}
