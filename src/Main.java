
public class Main {
    public static void main(String[] args) {

        estudiante e1 = new estudiante("carol",3.5,3.9,4.5);
        e1.mostrarInformacion();
        System.out.println("el promedio es: " + e1.calcularPromedio());

        System.out.println(e1.estaAprobado(3.0));

        estudiante e2 = new estudiante("vanesa");
        e2.asignarNotas(4.5,2.9,1.5);

        e2.mostrarInformacion();
        System.out.println("el promedio es: " + e2.calcularPromedio());

        System.out.println(e2.estaAprobado(3.0));

    }
}

