public class FabricaDesarrollo extends FabricaConexion {
    public ConexionBD crearConexion() {
        return new ConexionDesarrollo(ConfigConexion.HOST_DEV, ConfigConexion.PUERTO_DEV, ConfigConexion.DB_DEV);
    }
}