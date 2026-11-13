public abstract class CreadorPerfil {
    public abstract PerfilUsuario crearPerfil(); //Metodo fábrica: Las subclases deciden qué perfil instanciar
    //Lógica de negocio central que registra el usuario
    public void registrarUsuario(){
        System.out.println("Iniciando validación de credenciales en el sistema...");
        PerfilUsuario perfil = crearPerfil(); //Pide el objeto a la fábrica correspondiente
        perfil.mostrarRolYPermisos(); //Usa el perfil de forma genérica
    }
}