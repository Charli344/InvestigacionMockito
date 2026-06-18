package ucr.ac.cr.Mockito.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ucr.ac.cr.Mockito.model.User;

import java.util.List;

@Repository
public interface UserJpaRepository extends JpaRepository<User, Integer> {
    List<User> findAll();
    User save(User user);
    User getById(Integer id);
    boolean existsById(Integer id);
    User getByName(String name);
    boolean existsByEmail(String email);
    User getByEmail(String email);
    User findById(int id);
}
