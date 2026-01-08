package com.example.passwordprotector.controller;

import com.example.passwordprotector.model.PasswordEntry;
import com.example.passwordprotector.repository.PasswordRepository;
import com.example.passwordprotector.util.EncryptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/api/passwords")
@CrossOrigin(origins = "*")
public class PasswordController {

    private final PasswordRepository repository;

    @Autowired
    public PasswordController(PasswordRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<PasswordEntry> getAllPasswords() {
        List<PasswordEntry> out = new ArrayList<>();
        List<PasswordEntry> all = repository.findAll();
        for (PasswordEntry e : all) {
            String decrypted = EncryptionUtil.decrypt(e.getPassword());
            out.add(new PasswordEntry(e.getSite(), e.getUsername(), decrypted));
        }
        return out;
    }

    @PostMapping
    public String savePassword(@RequestBody PasswordEntry entry) {
        // store password encrypted in DB
        String encrypted = EncryptionUtil.encrypt(entry.getPassword());
        PasswordEntry toSave = new PasswordEntry(entry.getSite(), entry.getUsername(), encrypted);
        repository.save(toSave);
        return "Saved successfully!";
    }

    @GetMapping("/generate")
    public String generatePassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%&*";
        StringBuilder sb = new StringBuilder();
        Random r = new Random();
        for (int i = 0; i < 12; i++) sb.append(chars.charAt(r.nextInt(chars.length())));
        return sb.toString();
    }
}
