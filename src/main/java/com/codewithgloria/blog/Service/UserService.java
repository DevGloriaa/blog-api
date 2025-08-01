package com.codewithgloria.blog.Service;

import com.codewithgloria.blog.Model.Users;
import com.codewithgloria.blog.dto.Logindto;

public interface UserService {

    Users userRegistration(Users user);

    String loginUser(Logindto user);
}
