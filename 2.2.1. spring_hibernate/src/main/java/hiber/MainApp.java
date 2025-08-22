package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.Optional;

public class MainApp {
   public static void main(String[] args) {
      AnnotationConfigApplicationContext context =
              new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      userService.clearAll();

      Car car1 = new Car("Tesla Model S", 2020);
      Car car2 = new Car("BMW X5", 2021);
      Car car3 = new Car("Audi A6", 2019);

      userService.add(new User("User1", "Lastname1", "user1@mail.ru", car1));
      userService.add(new User("User2", "Lastname2", "user2@mail.ru", car2));
      userService.add(new User("User3", "Lastname3", "user3@mail.ru", car3));
      userService.add(new User("User4", "Lastname4", "user4@mail.ru"));

      System.out.println("=== All users ===");
      List<User> users = userService.listUsers();
      for (User user : users) {
         System.out.println(user);
         if (user.getCar() != null) {
            System.out.println("Car: " + user.getCar());
         } else {
            System.out.println("Car: no car");
         }
      }

      System.out.println("\n=== Find user by car ===");
      Optional<User> bmwOwner = userService.getUserByCarModelAndSeries("BMW X5", 2021);
      if (bmwOwner != null) {
         System.out.println("BMW owner found: " + bmwOwner);
      } else {
         System.out.println("BMW owner not found!");

         System.out.println("\nDebug info:");
         System.out.println("Total users: " + users.size());
         for (User u : users) {
            if (u.getCar() != null) {
               System.out.println(u.getFirstName() + "'s car: " + u.getCar());
            }
         }
      }

      context.close();
   }
}