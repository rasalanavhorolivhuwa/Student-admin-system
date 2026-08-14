/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentadministration.database;

import com.mycompany.studentadministration.model.Student;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author User
 */
public class Config {
    
    ///
    ///this one establish connection between database and java
    ///
    
       

    private static final String URL
            = "jdbc:mysql://localhost:3306/student_management";

    private static final String USERNAME = "aldora";
    private static final String PASSWORD = "14@Rolivhuwa#2001";

    public static Connection getConnection() {

        try {

            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connected");
            return connection;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }

    }
}
