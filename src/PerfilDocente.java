public class PerfilDocente implements PerfilUsuario {
    @Override
    public void mostrarRolYPermisos(){
        System.out.println("Rol: Docente | Permisos: Subir calificaciones, crear cursos y gestionar exámenes.");
    }
}