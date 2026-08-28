package rs.ac.singidunum.restaurant_api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rs.ac.singidunum.restaurant_api.entities.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    // Учим базу данных искать пользователя по email
    Optional<User> findByEmail(String email);
}