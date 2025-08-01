package com.codewithgloria.blog.Serviceimpl;

import com.codewithgloria.blog.Exception.UserDoesNotExistException;
import com.codewithgloria.blog.Model.Users;
import com.codewithgloria.blog.Model.Users;
import com.codewithgloria.blog.Repository.UserRepository;
import com.codewithgloria.blog.Service.UserService;
import com.codewithgloria.blog.dto.Logindto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class UserServiceimpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public Users userRegistration(Users user) {
        Users user1 = new Users();

        user1.setEmail(user.getEmail());
        user1.setPassword(user.getPassword());
        user1.setLast_name(user.getLast_name());
        user1.setFirst_name(user.getFirst_name());
        user1.setPhone(user.getPhone());

        userRepository.save(user1);

        return user1;
    }
    @Override
    public String loginUser(Logindto user) {
       Users existing = userRepository.findByEmailIgnoreCase(String.valueOf(user.getEmail()))
                .orElseThrow(() -> new UserDoesNotExistException("Password Incorrect"));

       if (!existing.getPassword().equals(user.getPassword())){
           throw new UserDoesNotExistException("Password Incorrect");
       }

        return "Login Successful";


    }
}



