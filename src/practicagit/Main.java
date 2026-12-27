package practicagit;

public class Main {

    public static void main(String[] args) {

        Estudiante estudiante = new Estudiante(
                "Estudiante",
                20,
                "Tecnologias de la Informacion"
        );

        estudiante.mostrarInformacion();
    }
}