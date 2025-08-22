package hiber.dao;

import hiber.model.User;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

@Repository
public class UserDaoImp implements UserDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void add(User user) {
        sessionFactory.getCurrentSession().save(user);
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<User> listUsers() {
        TypedQuery<User> query = sessionFactory.getCurrentSession().createQuery("from User");
        return query.getResultList();
    }

    @Override
    public Optional<User> getUserByCarModelAndSeries(String model, int series) {
        try {
            User user = sessionFactory.getCurrentSession()
                    .createQuery("FROM User u WHERE u.car.model = :model AND u.car.series = :series", User.class)
                    .setParameter("model", model)
                    .setParameter("series", series)
                    .setMaxResults(1)
                    .uniqueResult();
            return Optional.ofNullable(user);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public void clearAll() {
        sessionFactory.getCurrentSession()
                .createQuery("DELETE FROM User")
                .executeUpdate();
        sessionFactory.getCurrentSession()
                .createQuery("DELETE FROM Car")
                .executeUpdate();
    }

}
