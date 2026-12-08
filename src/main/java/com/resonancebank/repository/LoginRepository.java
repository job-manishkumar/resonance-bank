package com.resonancebank.repository;

import com.resonancebank.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoginRepository extends JpaRepository<Users,Integer> {

    Optional<Users> findByUserName(String userName);
}
