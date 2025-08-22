package hiber.service;

import hiber.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<User> getUserByCarModelAndSeries(String model, int series);

    void add(User user);

    List<User> listUsers();

    void clearAll();
}
