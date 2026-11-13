public class Main {
    public static void main(String[] args){
        System.out.println("\nRegistrando nuevo Estudiante...");
        CreadorPerfil registroEstudiante = new CreadorEstudiante(); //Usa la fábrica de Estudiante
        registroEstudiante.registrarUsuario();

        System.out.println("\nRegistrando nuevo Docente...");
        CreadorPerfil registroDocente = new CreadorDocente(); //Usa la fábrica de Docente
        registroDocente.registrarUsuario();
    }
}