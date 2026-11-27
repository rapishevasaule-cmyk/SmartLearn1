package kz.smartlearn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import kz.smartlearn.model.*;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
