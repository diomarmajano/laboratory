package com.laboratory.laboratory.repository;

import org.springframework.stereotype.Repository;
import com.laboratory.laboratory.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface UserInterface extends JpaRepository<User, Long>{

}
