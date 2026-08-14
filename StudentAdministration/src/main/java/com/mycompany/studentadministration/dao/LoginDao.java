/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentadministration.dao;

import com.mycompany.studentadministration.database.Config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author User
 */
public class LoginDao {
      public boolean login(String username, String password) {

        String sql = "SELECT * FROM login WHERE username = ? AND password = ?";

        try {

            Connection connection = Config.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet resultSet =
                    statement.executeQuery();

            return resultSet.next();

        } catch (SQLException e) {

            System.out.println("Login error: " + e.getMessage());
            return false;
        }
      } 
}
