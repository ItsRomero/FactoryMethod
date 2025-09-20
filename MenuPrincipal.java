import java.util.Scanner;
public class MenuPrincipal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;
        while (continuar) {
            System.out.println("===== MENU DE CONEXIONES =====");
            System.out.println("1. Produccion");
            System.out.println("2. Desarrollo");
            System.out.println("3. Pruebas");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            int opcion = Integer.parseInt(sc.nextLine());
            if (opcion == 4) {
                continuar = false;
                break;
            }
            FabricaConexion fabrica = ProveedorFabrica.obtenerFabrica(opcion);
            if (fabrica != null) {
                ConexionBD conexion = fabrica.crearConexion();
                System.out.println(conexion.conectar());
            } else {
                System.out.println("Opcion invalida");
            }
            System.out.print("Desea elegir otra conexion? (s/n): ");
            String resp = sc.nextLine();
            if (!resp.equalsIgnoreCase("s")) {
                continuar = false;
            }
            System.out.println();
        }
        System.out.println("Programa finalizado");
        sc.close();
    }
}