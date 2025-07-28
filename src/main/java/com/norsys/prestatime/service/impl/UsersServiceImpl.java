package com.norsys.prestatime.service.impl;

import com.norsys.prestatime.entity.Users;
import com.norsys.prestatime.repository.UsersRepository;
import com.norsys.prestatime.service.UsersService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsersServiceImpl implements UsersService {

    private final UsersRepository usersRepository;

    public UsersServiceImpl(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public List<Users> findAll() {
        return usersRepository.findAll();
    }

    @Override
    public Users findById(Long id) {
        return usersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public Users createUser(Users user) {
        user.setDeleted(false);
        return usersRepository.save(user);
    }

    @Override
    public Users updateUser(Long id, Users user) {
        Users existingUser = findById(id);
        existingUser.setUsername(user.getUsername());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());
        existingUser.setActive(user.isActive());
        return usersRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {
        Users existingUser = findById(id);
        existingUser.setDeleted(true);  // Soft delete
        usersRepository.save(existingUser);
    }

    @Override
    public Users activateUser(Long id) {
        Users user = findById(id);
        user.setActive(true);
        return usersRepository.save(user);
    }

    @Override
    public Users deactivateUser(Long id) {
        Users user = findById(id);
        user.setActive(false);
        return usersRepository.save(user);
    }
}
