package com.example.repository;

import com.example.models.UserEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Long> {


    Optional<UserEntity> findByUsername(String usrname);


}
