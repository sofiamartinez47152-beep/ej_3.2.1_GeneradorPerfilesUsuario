public class PerfilEstudiante implements PerfilUsuario {
    @Override
    public void mostrarRolYPermisos(){
        System.out.println("Rol: Estudiante | Permisos: Acceso a materias, inscripciones y apuntes.");
    }
}