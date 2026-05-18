// IUserDAO.java

package com.github.leo_morikio.springmural2026.Repositories;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface IUserDAO extends CrudRepository<User, Long> {

    Optional<User> findByUsername(String username);

    User save(User user);
}