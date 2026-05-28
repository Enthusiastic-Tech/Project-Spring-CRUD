package Com.example.repository;

import Com.example.DB.DatabaseConnection;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {
    private DatabaseConnection DB;


    public UserRepository(DatabaseConnection DB) {
        this.DB = DB;
    }

    public List<String> findall(){
        return DB.getUsers();
    }

    public void save(String user){
        DB.addUser(user);
    }
}
