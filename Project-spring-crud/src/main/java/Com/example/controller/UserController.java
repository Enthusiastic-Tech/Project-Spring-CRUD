package Com.example.controller;

import org.springframework.stereotype.Controller;
import Com.example.service.Userservice;

import java.util.List;

@Controller
public class UserController {
    public Userservice userservice;

    public UserController(Userservice userservice) {
        this.userservice = userservice;
    }

    public void createuser(String name){
        userservice.addUser(name);
        System.out.println("User Added"+name);
    }

    public void listusers(){
        List<String> users = userservice.getAllUsers();
        System.out.println("All Users"+users);
    }
}
