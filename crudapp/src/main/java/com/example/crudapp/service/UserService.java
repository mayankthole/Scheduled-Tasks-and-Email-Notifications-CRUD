package com.example.crudapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.crudapp.model.User;
import com.example.crudapp.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;
    private final EmailService emailService;

    public UserService(UserRepository repository, EmailService emailService) {
        this.repository = repository;
        this.emailService = emailService;
    }

    public User saveUser(User user) {
        User savedUser = repository.save(user);

        // Send email to your friend
        String friendEmail = "mayank.thole@somaiya.edu"; // replace with your friend's email
        String subject = "New User Added!";
        String body = "Hi! A new user has been added:\nName: " + savedUser.getName() +
                      "\nEmail: " + savedUser.getEmail();

        emailService.sendEmail(friendEmail, subject, body);

        return savedUser;
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User getUserById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}
