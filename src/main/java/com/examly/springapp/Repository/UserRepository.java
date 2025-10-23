package com.examly.springapp.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.examly.springapp.Entity.UserEntity;
import javax.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    @Query("SELECT u FROM UserEntity u WHERE u.email = :email OR u.phoneNumber = :phoneNumber")
    List<UserEntity> findByEmailOrPhone(@Param("email") String email, @Param("phoneNumber") String phoneNumber);

    @Query("SELECT u FROM UserEntity u WHERE u.email = :email AND u.passwordHash = :password AND u.role = :role")
    UserEntity loginUser(@Param("email") String email,
                         @Param("password") String password,
                         @Param("role") UserEntity.Role role);

    @Query("SELECT u FROM UserEntity u WHERE u.id = :id")
    List<UserEntity> findByIdCustom(@Param("id") Long id);
    UserEntity findByEmailAndRole(String email, UserEntity.Role role);
    @Modifying
    @Transactional
    @Query("DELETE FROM UserEntity u WHERE u.id = :id")
    void deleteByIdCustom(@Param("id") Long id);
    Optional<UserEntity> findByEmail(String email);
}
