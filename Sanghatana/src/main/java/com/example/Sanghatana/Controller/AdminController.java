package com.example.Sanghatana.Controller;

import com.example.Sanghatana.Entity.Admin;
import com.example.Sanghatana.Entity.User;
import com.example.Sanghatana.Service.AdminService;
import com.example.Sanghatana.Service.ImageService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;


    @Autowired
    private ImageService imageService;

    // ✅ REGISTER ADMIN WITH IMAGE
    @PostMapping(value = "/register", consumes = "multipart/form-data")
    public ResponseEntity<?> register(
            @RequestParam("name") String name,
            @RequestParam("phone") String phone,
            @RequestParam("address") String address,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("image") MultipartFile image
    ) {
        try {
            String fileName = imageService.uploadImage(image);

            Admin admin = new Admin();
            admin.setName(name);
            admin.setPhone(phone);
            admin.setAddress(address);
            admin.setEmail(email);
            admin.setPassword(password);
            admin.setImage(fileName);

            return adminService.register(admin);

        } catch (Exception e) {
            e.printStackTrace(); // ✅ debug
            return ResponseEntity.internalServerError()
                    .body("Registration Failed ❌: " + e.getMessage());
        }
    }

    // ✅ LOGIN WITH FORM-DATA (FINAL FIX)
    @PostMapping(value = "/login", consumes = "multipart/form-data")
    public ResponseEntity<?> login(
            @RequestParam("email") String email,
            @RequestParam("password") String password
    ) {

        System.out.println("LOGIN: " + email + " " + password); // ✅ debug

        return adminService.login(email, password);
    }

    // ✅ GET USERS
    @GetMapping("/getAllUsers")
    public ResponseEntity<List<User>> getAllUsers() {
        return adminService.getAllUsers();
    }

    @PutMapping(value = "/update/{id}", consumes = "multipart/form-data")
    public ResponseEntity<?> updateAdmin(
            @PathVariable int id,
            @RequestParam("name") String name,
            @RequestParam("phone") String phone,
            @RequestParam("address") String address,
            @RequestParam("email") String email,
            @RequestParam(value = "image", required = false) MultipartFile image
    ) {
        try {
            String fileName = null;

            if (image != null && !image.isEmpty()) {
                fileName = imageService.uploadImage(image);
            }

            return adminService.updateAdmin(id, name, phone, address, email, fileName);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Update Failed ❌");
        }

        }


@GetMapping("/profile/{id}")
public ResponseEntity<?> getAdminById(@PathVariable int id) {
    return adminService.getAdminById(id);
}

}