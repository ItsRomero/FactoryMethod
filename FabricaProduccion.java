public class FabricaProduccion extends FabricaConexion {
    public ConexionBD crearConexion() {
        return new ConexionProduccion(ConfigConexion.HOST_PROD, ConfigConexion.PUERTO_PROD, ConfigConexion.DB_PROD);
    }
}