package util;

public class TestDBConnection {
    public static void main(String[] args) {
        try {
            System.out.println(DBConnection.getInstance().getConnection());
            System.out.println("DB CONNECTED OK");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
