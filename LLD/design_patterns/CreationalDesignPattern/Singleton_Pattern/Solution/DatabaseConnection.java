package LLD.design_patterns.CreationalDesignPattern.Singleton_Pattern.Solution;

public class DatabaseConnection {

    private String url;
    private String username;
    private String password;

    private  static DatabaseConnection databaseConnection;

    private DatabaseConnection(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }


    public static DatabaseConnection getDatabaseConnection(String url, String username, String password){

        if(databaseConnection == null){
            databaseConnection = new DatabaseConnection(url, username, password);
        }
        return databaseConnection;
    }


    

    
}
