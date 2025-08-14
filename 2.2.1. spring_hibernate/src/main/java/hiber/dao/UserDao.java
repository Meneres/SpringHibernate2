package hiber.dao;

import hiber.model.User;

import javax.transaction.Transactional;
import java.util.List;

public interface UserDao {
    @Transactional
    void clearAll();

    void add(User user);

    List<User> listUsers();

    User getUserByCarModelAndSeries(String model, int series);
}
