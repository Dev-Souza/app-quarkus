package br.com.kauansouza.service;

import br.com.kauansouza.entity.UserEntity;
import br.com.kauansouza.exception.UserNotFoundException;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserService {
    public UserEntity create(UserEntity user) {
        UserEntity.persist(user);
        return user;
    }

    public List<UserEntity> findAll(Integer page, Integer pageSize) {
        return UserEntity.findAll()
                .page(page, pageSize)
                .list();
    }

    public UserEntity findById(UUID userId) {
        return (UserEntity) UserEntity.findByIdOptional(userId)
                .orElseThrow(UserNotFoundException::new);
    }

    public UserEntity updateUser(UUID userId, UserEntity user) {
        var usuario = findById(userId);
        usuario.username = user.username;
        UserEntity.persist(usuario);
        return usuario;
    }

    public void delete(UUID userId) {
        var usuario = findById(userId);
        UserEntity.deleteById(usuario.userId);
    }
}
