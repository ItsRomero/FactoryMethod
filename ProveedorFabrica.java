public class ProveedorFabrica {
    public static FabricaConexion obtenerFabrica(int opcion) {
        switch (opcion) {
            case 1: return new FabricaProduccion();
            case 2: return new FabricaDesarrollo();
            case 3: return new FabricaPruebas();
            default: return null;
        }
    }
}