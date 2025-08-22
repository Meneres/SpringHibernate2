package hiber.dao;

import hiber.model.User;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

public interface UserDao {
    @Transactional
    void clearAll();

    void add(User user);

    List<User> listUsers();

    Optional<User> getUserByCarModelAndSeries(String model, int series);
}
