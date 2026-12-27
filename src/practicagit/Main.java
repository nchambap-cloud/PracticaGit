package practicagit;

public class Main {

    public static void main(String[] args) {

        Estudiante estudiante = new Estudiante(
                "Estudiante",
                20,
                "Desarrollo de Software - UTEQ"
        );

        estudiante.mostrarInformacion();
    }
}