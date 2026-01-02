package com.nexusmart.in.userrepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nexusmart.in.userentity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{

    Optional<User>findByUsername(String username);
}
