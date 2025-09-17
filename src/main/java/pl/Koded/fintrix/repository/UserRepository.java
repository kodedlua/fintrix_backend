package pl.Koded.fintrix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.Koded.fintrix.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}
