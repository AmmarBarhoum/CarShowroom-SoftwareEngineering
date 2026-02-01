package creational.singleton;

public class SingletonDemo {

    public static void main(String[] args) {
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        db1.executeQuery("SELECT * FROM Cars");

        DatabaseConnection db2 = DatabaseConnection.getInstance();
        db2.executeQuery("SELECT * FROM Users");

        System.out.println("Same instance? " + (db1 == db2));
    }
}
