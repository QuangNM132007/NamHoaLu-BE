package com.example.namhoalu.repositories;

import com.example.namhoalu.repositories.customs.UsersRepositoryCustom;
import com.example.namhoalu.repositories.entity.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsersRepository extends JpaRepository<UsersEntity, Integer>, UsersRepositoryCustom {
    Optional<UsersEntity> findByEmail(String email);

    boolean existsByEmail(String email);


}
