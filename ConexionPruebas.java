public class ConexionPruebas implements ConexionBD {
    private String host;
    private int puerto;
    private String baseDatos;
    public ConexionPruebas(String host, int puerto, String baseDatos) {
        this.host = host;
        this.puerto = puerto;
        this.baseDatos = baseDatos;
    }
    public String conectar() {
        return "Conectado a MariaDB de PRUEBAS en " + host + ":" + puerto + "/" + baseDatos;
    }
}