package LLD.design_patterns.CreationalDesignPattern.Singleton_Pattern.Problem;

public class Client {

    public static void main(String[] args) {

        DatabaseConnection databaseConnection = new DatabaseConnection("http://localhost:8080", "gkp", "123456");

        DatabaseConnection databaseConnection2 = new DatabaseConnection("http://localhost:8080", "gkp", "123456");

        System.out.println(databaseConnection == databaseConnection2);// but here I should get true because I want a
                                                                      // single connection of db accross the application
                                                                      // this is problem
                                                                      // how we can solve it using singleton pattern
    }
}
