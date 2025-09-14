package com.javanbaker.blogprogram.dao;

import com.javanbaker.blogprogram.entity.Role;

public interface RoleDao {
    public Role findRoleByName(String roleName);
}
