non-sealed class Lector extends Usuario {

    private String nombre, codigoLector;
    private int edad, puntosLectura;
    CategoriaLector categoriaLector;

    public Lector(String nombre, String codigoLector, int edad, int puntosLectura, CategoriaLector categoriaLector) {
        this.nombre = nombre;
        this.codigoLector = codigoLector;
        this.edad = edad;
        this.puntosLectura = puntosLectura;
        this.categoriaLector = categoriaLector;
    }

    public CategoriaLector getCategoriaLector() {
        return categoriaLector;
    }

    public void setCategoriaLector(CategoriaLector categoriaLector) {
        this.categoriaLector = categoriaLector;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigoLector() {
        return codigoLector;
    }

    public void setCodigoLector(String codigoLector) {
        this.codigoLector = codigoLector;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getPuntosLectura() {
        return puntosLectura;
    }

    public void setPuntosLectura(int puntosLectura) {
        this.puntosLectura = puntosLectura;
    }

    @Override
    public String toString() {
        return "Lector{" +
                "nombre='" + nombre + '\'' +
                ", codigoLector='" + codigoLector + '\'' +
                ", edad=" + edad +
                ", puntosLectura=" + puntosLectura +
                ", categoriaLector=" + categoriaLector +
                '}';
    }

    public void mostrarInfo(){
        System.out.println(toString());
    }

    public void sumarPuntos(int puntos){
        puntosLectura += puntos;
    }

    public void sumarPuntos(int puntos, int bonus){
        puntosLectura += puntos + bonus;
    }

    @Override
    public void realizarActividad() {
        System.out.println("El lector esta realizando la actividad");
    }
}
