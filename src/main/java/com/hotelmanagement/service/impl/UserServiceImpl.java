package com.hotelmanagement.service.impl;

import com.hotelmanagement.dto.LoginDTO;
import com.hotelmanagement.dto.RegisterUserDTO;
import com.hotelmanagement.model.Role;
import com.hotelmanagement.model.User;
import com.hotelmanagement.repository.interfaces.RoleRepository;
import com.hotelmanagement.repository.interfaces.UserRepository;
import com.hotelmanagement.service.interfaces.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl
        implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    @Transactional(readOnly = true)
    public User login(LoginDTO dto) {

        User user =
                userRepository.findByEmail(
                        dto.getEmail());

        if (user == null) {

            throw new RuntimeException(
                    "Invalid Email");
        }

        if (!user.getPassword()
                .equals(dto.getPassword())) {

            throw new RuntimeException(
                    "Invalid Password");
        }

        return user;
    }

    @Override
    public void register(RegisterUserDTO dto) {

        User existingUser =
                userRepository.findByEmail(
                        dto.getEmail());

        if (existingUser != null) {

            throw new RuntimeException(
                    "Email already registered");
        }

        Role customerRole =
                roleRepository.findByRoleName(
                        "CUSTOMER");

        User user = new User();

        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhone(dto.getPhone());
        user.setRole(customerRole);

        userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }
}