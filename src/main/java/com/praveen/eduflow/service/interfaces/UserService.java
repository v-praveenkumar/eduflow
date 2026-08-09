package com.praveen.eduflow.service.interfaces;

import com.praveen.eduflow.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;


public interface UserService {

    public User createUser(User user);
    public User getUserById(Long id);
    public User getUserByEmail(String email);
    public void deleteUserById(Long id);

}
