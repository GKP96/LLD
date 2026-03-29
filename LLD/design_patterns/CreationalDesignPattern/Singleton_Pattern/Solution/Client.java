package LLD.design_patterns.CreationalDesignPattern.Singleton_Pattern.Solution;

public class Client {
    
    public static void main(String[] args) {
        DatabaseConnection databaseConnection = DatabaseConnection.getDatabaseConnection("http://localhost:8080", "gkp", "123456");

        DatabaseConnection databaseConnection2 = DatabaseConnection.getDatabaseConnection("http://localhost:8080", "gkp", "123456");

        System.out.println(databaseConnection == databaseConnection2);// It means now we are getting the same instance of the connections
        // which is required.
        
    }
}
