public class FabricaPruebas extends FabricaConexion {
    public ConexionBD crearConexion() {
        return new ConexionPruebas(ConfigConexion.HOST_TEST, ConfigConexion.PUERTO_TEST, ConfigConexion.DB_TEST);
    }
}