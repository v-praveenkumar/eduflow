package com.praveen.eduflow.entity;

import com.praveen.eduflow.enums.Role;
import com.praveen.eduflow.enums.UserStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class User extends BaseEntity {

    String username;
    String firstName;
    String lastName;
    String password;
    @Email
    String email;
    @Enumerated(EnumType.STRING)
    @Column(name="role")
    Role role;

    @Enumerated(EnumType.STRING)
    @Column(name="status")
    UserStatus status;



}
