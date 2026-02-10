public class Principal {
    public static void main(String[] args) {

        Empresa empresa = new Empresa();

        Empleado e1 = new Programador("Ana", 2000, "Java");
        Empleado e2 = new Gerente("Luis", 3000, 1000);

        empresa.contratarEmpleado(e1);
        empresa.contratarEmpleado(e2);
        System.out.println(empresa);

    }
}
