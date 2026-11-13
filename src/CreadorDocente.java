public class CreadorDocente extends CreadorPerfil {
    @Override
    public PerfilUsuario crearPerfil(){
        return new PerfilDocente(); //Fábrica especializada en crear perfil de Docente
    }
}