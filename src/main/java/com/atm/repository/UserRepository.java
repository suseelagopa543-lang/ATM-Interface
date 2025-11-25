package com.atm.repository;

import com.atm.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByAccountNo(String accountNo);

}
