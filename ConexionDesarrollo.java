public class ConexionDesarrollo implements ConexionBD {
    private String host;
    private int puerto;
    private String baseDatos;
    public ConexionDesarrollo(String host, int puerto, String baseDatos) {
        this.host = host;
        this.puerto = puerto;
        this.baseDatos = baseDatos;
    }
    public String conectar() {
        return "Conectado a MariaDB de DESARROLLO en " + host + ":" + puerto + "/" + baseDatos;
    }
}