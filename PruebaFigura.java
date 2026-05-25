public class PruebaFigura {

    private static final String PEDIR_BASE = "Introduce la base: ";
    private static final String PEDIR_ALTURA = "Introduce la altura: ";
    private static final String PEDIR_LADO = "Introduce el lado: ";

    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        PruebaFigura programa = new PruebaFigura();
        programa.ejecutar();
    }

    private void ejecutar() {

        int opcion = pedirOpcion();

        switch (opcion) {
            case 1 -> procesarTriangulo();
            case 2 -> procesarRectangulo();
            case 3 -> procesarCuadrado();
            default -> System.out.println("Opción no válida");
        }
    }

    private int pedirOpcion() {
        System.out.println("Elige una figura:");
        System.out.println("1. Triángulo");
        System.out.println("2. Rectángulo");
        System.out.println("3. Cuadrado");
        System.out.print("Opción: ");
        return scanner.nextInt();
    }

    private void procesarTriangulo() {
        double base = pedirValor(PEDIR_BASE);
        double altura = pedirValor(PEDIR_ALTURA);

        double area = (base * altura) / 2;
        System.out.println("EL Área del triángulo: " + area);
    }

    private void procesarRectangulo() {
        double base = pedirValor(PEDIR_BASE);
        double altura = pedirValor(PEDIR_ALTURA);

        double area = base * altura;
        System.out.println("El Área del rectángulo: " + area);
    }

    private void procesarCuadrado() {
        double lado = pedirValor(PEDIR_LADO);

        double area = lado * lado;
        System.out.println("El Área del cuadrado: " + area);
    }

    private double pedirValor(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextDouble();
    }
}
