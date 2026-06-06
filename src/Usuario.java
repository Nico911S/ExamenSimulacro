sealed abstract class Usuario permits Lector, Bibliotecario {

    public abstract void realizarActividad();

}
