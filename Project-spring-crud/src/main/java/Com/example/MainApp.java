package Com.example;

import Com.example.Config.AppConfig;
import Com.example.controller.UserController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext applicationContext
                = new AnnotationConfigApplicationContext(AppConfig.class);
        UserController controller = applicationContext.getBean(UserController.class);
        controller.createuser("Bhanu");
        controller.createuser("Vinayak");
        controller.createuser("Vansh");
        controller.listusers();
    }

}
