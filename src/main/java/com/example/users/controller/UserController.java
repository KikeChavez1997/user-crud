package com.example.users.controller;

import com.example.users.model.User;
import com.example.users.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

  private final UserRepository repo;

  public UserController(UserRepository repo) {
    this.repo = repo;
  }

  @GetMapping
  public List<User> list() {
    return repo.findAll();
  }

  @GetMapping("/{id}")
  public User get(@PathVariable Long id) {
    return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
  }

  @PostMapping
  public User create(@Valid @RequestBody User user) {
    user.setName(user.getName().trim());
    user.setEmail(user.getEmail().trim().toLowerCase());
    return repo.save(user);
  }

  @PutMapping("/{id}")
  public User update(@PathVariable Long id, @Valid @RequestBody User user) {
    User existing = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    existing.setName(user.getName().trim());
    existing.setEmail(user.getEmail().trim().toLowerCase());
    return repo.save(existing);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) {
    if (!repo.existsById(id)) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
    }
    repo.deleteById(id);
  }
}
