package com.ro.water.repository;

import com.ro.water.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByPhone(String phone);

    Optional<User> findByFirebaseUid(String firebaseUid);

    boolean existsByPhone(String phone);
}
