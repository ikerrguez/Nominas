public class Programador extends Empleado{

    private String lenguaje;

    public Programador(String nombre, double salarioBase,String lenguaje) {
        super(nombre, salarioBase);
        this.lenguaje = lenguaje;
    }

    @Override
    public String toString() {
        return "Programador{" +
                "lenguaje='" + lenguaje + '\'' +
                '}';
    }
}
