public class DBConn {

    private static DBConn instancia;

    private DBConn() {}

    public static DBConn getInstancia() {
        if (instancia == null) {
            instancia = new DBConn();
        }
        return instancia;
    }

    public void conectar() {
        System.out.println("Conectou com o a");
    }
}