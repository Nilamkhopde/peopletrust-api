package com.example.Sanghatana.Service;

import com.example.Sanghatana.Entity.Admin;
import com.example.Sanghatana.Entity.User;
import com.example.Sanghatana.Repository.AdminRepository;
import com.example.Sanghatana.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ REGISTER ADMIN (WORKING)
    public ResponseEntity<?> register(Admin admin) {

        try {
            if (admin.getEmail() == null || admin.getPassword() == null) {
                return ResponseEntity.badRequest().body("Email or Password missing ❌");
            }

            Optional<Admin> existingAdmin =
                    adminRepository.findByEmail(admin.getEmail());

            if (existingAdmin.isPresent()) {
                return ResponseEntity.badRequest().body("Email already exists ❌");
            }

            Admin saved = adminRepository.save(admin);

            return ResponseEntity.ok(saved);

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Server Error while saving admin ❌");
        }
    }
    public ResponseEntity<?> login(String email, String password) {

        try {
            // ✅ validation
            if (email == null || password == null ||
                    email.isEmpty() || password.isEmpty()) {

                return ResponseEntity.badRequest()
                        .body("Email or Password missing ❌");
            }

            // ✅ find by email ONLY
            Optional<Admin> optionalAdmin = adminRepository.findByEmail(email);

            if (optionalAdmin.isEmpty()) {
                return ResponseEntity.status(401)
                        .body("Invalid Email ❌");
            }

            Admin admin = optionalAdmin.get();

            // ✅ check password manually
            if (!admin.getPassword().equals(password)) {
                return ResponseEntity.status(401)
                        .body("Invalid Password ❌");
            }

            // ✅ SUCCESS → return full admin object
            return ResponseEntity.ok(admin);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body("Login error ❌");
        }
    }

    // ✅ GET ALL USERS
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    // ✅ UPDATE ADMIN (IMPORTANT)
    public ResponseEntity<?> updateAdmin(int id, String name, String phone,
                                         String address, String email, String image) {

        Optional<Admin> optionalAdmin = adminRepository.findById(id);

        if (!optionalAdmin.isPresent()) {
            return ResponseEntity.badRequest().body("Admin not found ❌");
        }

        Admin admin = optionalAdmin.get();

        // 🔹 Update fields
        admin.setName(name);
        admin.setPhone(phone);
        admin.setAddress(address);
        admin.setEmail(email);

        // 🔹 Update image only if new uploaded
        if (image != null && !image.isEmpty()) {
            admin.setImage(image);
        }

        Admin updatedAdmin = adminRepository.save(admin);

        return ResponseEntity.ok(updatedAdmin);
    }

    public ResponseEntity<?> getAdminById(int id) {
        Admin admin = adminRepository.findById(id).orElse(null);

        if (admin == null) {
            return ResponseEntity.status(404).body("Admin not found ❌");
        }

        return ResponseEntity.ok(admin);
    }



}