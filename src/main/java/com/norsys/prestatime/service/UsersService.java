package com.norsys.prestatime.service;

import com.norsys.prestatime.entity.Users;

import java.util.List;

public interface UsersService {

    List<Users> findAll();

    Users findById(Long id);

    Users createUser(Users user);

    Users updateUser(Long id, Users user);

    void deleteUser(Long id);

    Users activateUser(Long id);

    Users deactivateUser(Long id);
}
