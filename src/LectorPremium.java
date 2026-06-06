public class LectorPremium extends Lector {

    private String nivelPremium;

    public LectorPremium(String nombre, String codigoLector, int edad, int puntosLectura, CategoriaLector categoriaLector, String nivelPremium) {
        super(nombre, codigoLector, edad, puntosLectura, categoriaLector);
        this.nivelPremium = nivelPremium;
    }

    @Override
    public void realizarActividad() {
        System.out.println("El lector premium esta realizando la actividad");
    }
}
