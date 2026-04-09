package com.ume.petsalon.service;

import com.ume.petsalon.entity.User;
import com.ume.petsalon.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .id(1L)
                .email("test@example.com")
                .password("encoded_password")
                .fullName("Nguyen Van A")
                .phoneNumber("0901234567")
                .role(User.Role.CUSTOMER)
                .isActive(true)
                .build();
    }

    @Test
    void register_shouldCreateNewUser() {
        when(userRepository.existsByEmail("new@example.com")).thenReturn(false);
        when(passwordEncoder.encode("password123")).thenReturn("encoded_password");
        when(userRepository.save(any(User.class))).thenReturn(user);

        User result = userService.register("new@example.com", "password123", "Nguyen Van A", "0901234567");

        assertNotNull(result);
        verify(userRepository).save(any(User.class));
        verify(passwordEncoder).encode("password123");
    }

    @Test
    void register_shouldThrowWhenEmailExists() {
        when(userRepository.existsByEmail("test@example.com")).thenReturn(true);

        assertThrows(RuntimeException.class,
                () -> userService.register("test@example.com", "password123", "Nguyen Van A", "0901234567"));
    }

    @Test
    void findByEmail_shouldReturnUser() {
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(user));

        Optional<User> result = userService.findByEmail("test@example.com");

        assertTrue(result.isPresent());
        assertEquals("Nguyen Van A", result.get().getFullName());
    }

    @Test
    void findByEmail_shouldReturnEmptyWhenNotFound() {
        when(userRepository.findByEmail("notfound@example.com")).thenReturn(Optional.empty());

        Optional<User> result = userService.findByEmail("notfound@example.com");

        assertFalse(result.isPresent());
    }

    @Test
    void findById_shouldReturnUser() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        Optional<User> result = userService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
    }

    @Test
    void findAll_shouldReturnAllUsers() {
        when(userRepository.findAll()).thenReturn(List.of(user));

        List<User> result = userService.findAll();

        assertEquals(1, result.size());
    }

    @Test
    void checkPassword_shouldReturnTrueForCorrectPassword() {
        when(passwordEncoder.matches("password123", "encoded_password")).thenReturn(true);

        assertTrue(userService.checkPassword(user, "password123"));
    }

    @Test
    void checkPassword_shouldReturnFalseForWrongPassword() {
        when(passwordEncoder.matches("wrong", "encoded_password")).thenReturn(false);

        assertFalse(userService.checkPassword(user, "wrong"));
    }

    @Test
    void changePassword_shouldEncodeAndSave() {
        when(passwordEncoder.encode("newpass")).thenReturn("new_encoded");

        userService.changePassword(user, "newpass");

        assertEquals("new_encoded", user.getPassword());
        verify(userRepository).save(user);
    }

    @Test
    void deleteById_shouldCallRepository() {
        userService.deleteById(1L);

        verify(userRepository).deleteById(1L);
    }

    @Test
    void countActiveUsers_shouldReturnCount() {
        when(userRepository.countByIsActiveTrue()).thenReturn(5L);

        assertEquals(5L, userService.countActiveUsers());
    }
}
