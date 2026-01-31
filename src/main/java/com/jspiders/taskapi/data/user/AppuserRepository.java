package com.jspiders.taskapi.data.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AppuserRepository extends JpaRepository<AppUser,Long> {
    Optional<AppUser> findByEmail(String email);
boolean existsByEmailAndPassword(String email, String password);
boolean existsByEmailAndMobile(String email, String mobile);
Optional<AppUser> findByEmailAndUserId(String email,Long userId);
Optional<AppUser> findByMobileAndUserId(String mobile,Long userId);
Optional<AppUser> findByNameAndUserId(String name,Long userId);
}
