package com.example.Sanghatana.Service;

import com.example.Sanghatana.Entity.User;
import com.example.Sanghatana.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ImageService imageService;

    public ResponseEntity<User> createUser(User user) {
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    public ResponseEntity<User> getUserById(int id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        return ResponseEntity.ok(user);
    }


    public ResponseEntity<String> deleteUser(int id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        userRepository.delete(user);

        return ResponseEntity.ok("User deleted successfully");
    }
    public User updateUser(
            int id,
            String fullName,
            String email,
            String mobileNumber,
            String dateOfBirth,
            String gender,
            String city,
            String address,
            MultipartFile image
    ) throws Exception {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Update fields
        user.setFullName(fullName);
        user.setEmail(email);
        user.setMobileNumber(mobileNumber);
        user.setDateOfBirth(java.time.LocalDate.parse(dateOfBirth));
        user.setGender(gender);
        user.setCity(city);
        user.setAddress(address);

        // ✅ Update image only if provided
        if (image != null && !image.isEmpty()) {
            String fileName = imageService.uploadImage(image);
            user.setImage(fileName);
        }

        return userRepository.save(user);
    }

}