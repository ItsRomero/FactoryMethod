public class ConexionProduccion implements ConexionBD {
    private String host;
    private int puerto;
    private String baseDatos;
    public ConexionProduccion(String host, int puerto, String baseDatos) {
        this.host = host;
        this.puerto = puerto;
        this.baseDatos = baseDatos;
    }
    public String conectar() {
        return "Conectado a MariaDB de PRODUCCION en " + host + ":" + puerto + "/" + baseDatos;
    }
}