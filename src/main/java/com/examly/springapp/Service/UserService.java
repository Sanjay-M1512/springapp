package com.examly.springapp.Service;

import com.examly.springapp.Entity.UserEntity;
import com.examly.springapp.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public UserEntity saveData(UserEntity user) {
        user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        return repo.save(user);
    }

    public List<UserEntity> getAllUsers() {
        return repo.findAll();
    }

    public String deleteById(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "User deleted successfully!";
        }
        return "User ID not found: " + id;
    }

    public String updateData(Long id, UserEntity updatedUser) {
        Optional<UserEntity> existingOpt = repo.findById(id);
        if (existingOpt.isPresent()) {
            UserEntity existing = existingOpt.get();
            existing.setUsername(updatedUser.getUsername());
            existing.setEmail(updatedUser.getEmail());
            if (updatedUser.getPasswordHash() != null && !updatedUser.getPasswordHash().isEmpty()) {
                existing.setPasswordHash(passwordEncoder.encode(updatedUser.getPasswordHash()));
            }
            existing.setRole(updatedUser.getRole());
            existing.setFirstName(updatedUser.getFirstName());
            existing.setLastName(updatedUser.getLastName());
            existing.setPhoneNumber(updatedUser.getPhoneNumber());
            existing.setDepartment(updatedUser.getDepartment());
            existing.setIsActive(updatedUser.getIsActive());
            existing.setTimezone(updatedUser.getTimezone());
            repo.save(existing);
            return "User updated successfully!";
        }
        return "User ID not found: " + id;
    }

    public List<UserEntity> findByIdCustom(Long id) {
        return repo.findByIdCustom(id);
    }

    public UserEntity loginUser(String email, String password, UserEntity.Role role) {
        UserEntity user = repo.findByEmailAndRole(email, role);
        if (user != null && passwordEncoder.matches(password, user.getPasswordHash())) {
            return user;
        }
        return null;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserEntity user = repo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPasswordHash())
                .roles(user.getRole().name())
                .build();
    }

}
