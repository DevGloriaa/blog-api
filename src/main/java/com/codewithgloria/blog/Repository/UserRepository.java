package com.codewithgloria.blog.Repository;

import com.codewithgloria.blog.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository  extends JpaRepository<Users,String> {



    Optional<Users> findByEmailIgnoreCase(String s);
}
