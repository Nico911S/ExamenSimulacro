import java.util.Scanner;

class Main {

    public static void menu() {

        System.out.println("Ingrese una opcion:");
        System.out.println("1. Crear Lector");
        System.out.println("2. Registrar prestamo");
        System.out.println("3. Mostrar ranking");
        System.out.println("4. Buscar Lector");
        System.out.println("5. Mostrar historial");
        System.out.println("6. Salir");

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Biblioteca b = new Biblioteca();
        int opcion = 0;

        do {

            try {
                menu();
                opcion = sc.nextInt();

            } catch (Exception exception) {
                System.out.println("Ingrese un numero por favor.");
                sc.nextLine();
                continue;
            }
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("Ingrese el nombre del lector");
                    String nombre = sc.nextLine();

                    if (nombre == null || nombre.isBlank()) {
                        System.out.println("El nombre no puede estar vacio");
                        break;
                    }

                    System.out.println("Ingrese el codigo del lector");
                    String codigoLector = sc.nextLine();

                    if (codigoLector == null || codigoLector.isBlank()) {
                        System.out.println("El codigo lector no puede estar vacio");
                        break;
                    }

                    System.out.println("Ingrese sus puntos de lectura");
                    int puntosLectura = sc.nextInt();

                    if (puntosLectura < 0) {
                        System.out.println("No pueden ingresarse puntos negativos");
                        break;
                    }

                    System.out.println("Ingrese la edad del lector");
                    int edad = sc.nextInt();
                    sc.nextLine();

                    if (edad < 0) {
                        System.out.println("La edad no puede ser negativa");
                        break;
                    }

                    if (edad >= 0 && edad <= 7) {
                        Lector lector = new Lector(nombre, codigoLector, edad, puntosLectura, CategoriaLector.INFANTIL);
                        b.aniadirLector(lector);
                    }

                    if (edad >= 8 && edad <= 17) {
                        Lector lector = new Lector(nombre, codigoLector, edad, puntosLectura, CategoriaLector.JUVENIL);
                        b.aniadirLector(lector);
                    }

                    if (edad >= 18 && edad <= 50) {
                        Lector lector = new Lector(nombre, codigoLector, edad, puntosLectura, CategoriaLector.ADULTO);
                        b.aniadirLector(lector);
                    }

                    if (edad >= 51) {
                        Lector lector = new Lector(nombre, codigoLector, edad, puntosLectura, CategoriaLector.INVESTIGADOR);
                        b.aniadirLector(lector);
                    }

                    break;

                case 2:
                    System.out.println("Ingrese el codigo lector");
                    String codigoLector1 = sc.nextLine();

                    System.out.println("Ingrese el nombre del libro");
                    String libro = sc.nextLine();

                    b.registrarPrestamo(codigoLector1, libro);

                    break;

                case 3:
                    b.calcularRanking();
                    break;

                case 4:
                    System.out.println("Ingrese el codigo lector");
                    String codigoLector3 = sc.nextLine();

                    b.buscarLector(codigoLector3);
                    break;

                case 5:
                    System.out.println("Ingrese el codigo lector");
                    String codigoLector2 = sc.nextLine();
                    b.mostrarHistorial(codigoLector2);
                    break;

                case 6:
                    System.out.println("Salir");
                    break;

                default:
                    System.out.println("Ingrese un numero del 1 al 6 por favor");
                    break;

            }
        } while (opcion != 6);
    }
}