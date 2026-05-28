package Com.example.DB;


import org.springframework.stereotype.Component;

import java.util.List;
import java.util.ArrayList;
@Component
public class DatabaseConnection {
    private List<String> users;

    public void init(){
        users=new ArrayList<>();
        System.out.println("DB Connected (Simulated)");
    }

    public List<String> getUsers() {
        return users;
    }

    public void addUser(String user){
        users.add(user);
    }
    public void cleanUp(){
        System.out.println("DB Disconnected(Simulated)");
    }
}
