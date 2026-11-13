public class CreadorEstudiante extends CreadorPerfil {
    @Override
    public PerfilUsuario crearPerfil(){
        return new PerfilEstudiante(); //Fábrica especializada en crear perfil de Estudiante
    }
}