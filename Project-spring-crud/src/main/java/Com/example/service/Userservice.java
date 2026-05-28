package Com.example.service;

import org.springframework.stereotype.Service;
import Com.example.repository.UserRepository;

import java.util.List;
@Service
public class Userservice {
    private UserRepository userRepository;

    public Userservice(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void addUser(String name) {
        userRepository.save(name);

    }

    public List<String> getAllUsers() {
        return userRepository.findall();

    }
}
