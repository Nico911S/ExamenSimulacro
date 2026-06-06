public class Utilidades {

    public static double calcularMedia(int... puntos){

        int suma = 0;

        for (int punto : puntos){

            suma += punto;
        }

        double media = (double) suma / puntos.length;

        return media;
    }

}
