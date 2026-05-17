package com.example.Sanghatana.Controller;

import com.example.Sanghatana.Entity.User;
import com.example.Sanghatana.Service.ImageService;
import com.example.Sanghatana.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private ImageService imageService;

    // ✅ CREATE USER WITH IMAGE
    @PostMapping("/addUser")
    public ResponseEntity<User> createUser(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String mobileNumber,
            @RequestParam String dateOfBirth,
            @RequestParam String gender,
            @RequestParam String city,
            @RequestParam String address,
            @RequestParam("image") MultipartFile image   // 🔥 image file
    ) {
        try {
            // 🔹 upload image
            String fileName = imageService.uploadImage(image);

            // 🔹 set user data
            User user = new User();
            user.setFullName(fullName);
            user.setEmail(email);
            user.setMobileNumber(mobileNumber);
            user.setDateOfBirth(java.time.LocalDate.parse(dateOfBirth));
            user.setGender(gender);
            user.setCity(city);
            user.setAddress(address);

            // 🔥 save image path
            user.setImage(fileName);

            return userService.createUser(user);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // ✅ GET ALL USERS
    @GetMapping("/getAllUser")
    public ResponseEntity<List<User>> getAllUsers() {
        return userService.getAllUsers();
    }

    // ✅ GET USER BY ID
    @GetMapping("/getUserById/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {
        return userService.getUserById(id);
    }

    // ✅ DELETE USER
    @DeleteMapping("/deleteUserId/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/updateUser/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable int id,
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String mobileNumber,
            @RequestParam String dateOfBirth,
            @RequestParam String gender,
            @RequestParam String city,
            @RequestParam String address,
            @RequestParam(value = "image", required = false) MultipartFile image
    ) {
        try {
            User updatedUser = userService.updateUser(
                    id, fullName, email, mobileNumber,
                    dateOfBirth, gender, city, address, image
            );

            return ResponseEntity.ok(updatedUser);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}