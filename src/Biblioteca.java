import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class Biblioteca implements Clasificable{

    private ArrayList<Lector> lectores;
    private HashSet<String> codigoLectores;
    private HashMap<Lector, ArrayList<String>> historialPrestamos;

    public Biblioteca() {
        this.lectores = new ArrayList<Lector>();
        this.codigoLectores = new HashSet<String>();
        this.historialPrestamos = new HashMap<Lector, ArrayList<String>>();
    }

    public void aniadirLector(Lector lector) {

        if (codigoLectores.contains(lector.getCodigoLector())) {
            System.out.println("El lector ya existe");
            return;
        }

        lectores.add(lector);
        codigoLectores.add(lector.getCodigoLector());
        historialPrestamos.put(lector, new ArrayList<String>());
        System.out.println("Lector creado correctamente");
        lector.mostrarInfo();

    }

    public void registrarPrestamo(String codigoLector, String libro) {

        for (Lector lector : lectores) {

            if (lector.getCodigoLector().equalsIgnoreCase(codigoLector)) {

                historialPrestamos.get(lector).add(libro);

                System.out.println("Prestamo aprobado");
                System.out.println("Lector: " + lector.getNombre());
                System.out.println("Libro: " + libro);
                return;
            }
        }
        System.out.println("Codigo Lector no encontrado");
    }

    public void mostrarHistorial(String codigoLector) {

        for (Lector lector : lectores) {

            if (lector.getCodigoLector().equalsIgnoreCase(codigoLector)) {
                System.out.println("Lector: " + lector.getNombre());
                System.out.println("Libros prestados: ");
                System.out.println(historialPrestamos.get(lector));
                return;
            }

        }
        System.out.println("Codigo lector no encontrado");

    }

    public void buscarLector(String codigoLector) {

        for (Lector lector : lectores) {

            if (lector.getCodigoLector().equalsIgnoreCase(codigoLector)) {

                lector.mostrarInfo();
                System.out.println("Libros prestados: ");
                System.out.println(historialPrestamos.get(lector));
                return;

            }
        }
        System.out.println("Codigo lector no encontrado");
    }

    @Override
    public void calcularRanking() {

        Lector[] ranking = lectores.toArray(new Lector[0]);

        Arrays.sort(ranking, (l1, l2) -> l2.getPuntosLectura() - l1.getPuntosLectura());

        System.out.println("Ranking:");

        for (Lector lector : ranking) {

            System.out.println("Lector: " + lector.getNombre() + ". Puntos de lectura: " + lector.getPuntosLectura());

        }

    }
}