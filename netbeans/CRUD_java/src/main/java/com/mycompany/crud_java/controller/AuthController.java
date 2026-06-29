/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crud_java.controller;
import com.mycompany.crud_java.model.dao.AuthDAO;
import com.mycompany.crud_java.model.entity.User;
/**
 *
 * @author karis
 */
public class AuthController {
    private AuthDAO authDao;

    public AuthController() throws Exception {
        authDao = new AuthDAO();
    }

    public User login(String email, String password) {
        return authDao.login(email, password);
    }
}
