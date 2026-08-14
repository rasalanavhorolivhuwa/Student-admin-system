/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.studentadministration.dao;

import com.mycompany.studentadministration.database.Config;
import com.mycompany.studentadministration.model.StudentModule;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class StudentModuleDao {

    // ==========================================
    // ADD MODULE TO STUDENT
    // ==========================================
    public boolean addStudentModule(StudentModule studentModule) {

        String sql = "INSERT INTO student_modules "
                   + "(studentNumber, moduleCode, semester) "
                   + "VALUES (?, ?, ?)";

        try {

            Connection connection = Config.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(
                    1,
                    studentModule.getStudentNumber()
            );

            statement.setString(
                    2,
                    studentModule.getModuleCode()
            );

            statement.setString(
                    3,
                    studentModule.getSemester()
            );

            int rowsInserted =
                    statement.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.out.println(e.getMessage());
            return false;
        }
    }


    // ==========================================
    // GET ONE STUDENT MODULE
    // ==========================================
    public StudentModule getStudentModule(
            String studentNumber,
            String moduleCode,String semester) {

        String sql =
                "SELECT * FROM student_modules "
              + "WHERE studentNumber = ? "
              + "AND moduleCode = ?";

        try {

            Connection connection =
                    Config.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, studentNumber);
            statement.setString(2, moduleCode);
            

            ResultSet resultset =
                    statement.executeQuery();

            if (resultset.next()) {

                StudentModule studentModule =
                        new StudentModule(studentNumber, moduleCode,semester);

                studentModule.setStudentNumber(
                        resultset.getString("studentNumber")
                );

                studentModule.setModuleCode(
                        resultset.getString("moduleCode")
                );

                studentModule.setSemester(
                        resultset.getString("semester")
                );

                return studentModule;
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }

        return null;
    }


    // ==========================================
    // GET ALL MODULES FOR ONE STUDENT
    // ==========================================
    public void getStudentModules(
            String studentNumber,
            DefaultTableModel model) {

        // Clear existing rows
        model.setRowCount(0);

        String sql =
                "SELECT sm.moduleCode, m.moduleName, sm.semester "
              + "FROM student_modules sm "
              + "JOIN modules m "
              + "ON sm.moduleCode = m.moduleCode "
              + "WHERE sm.studentNumber = ?";

        try {

            Connection connection =
                    Config.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, studentNumber);

            ResultSet resultset =
                    statement.executeQuery();

            while (resultset.next()) {

                model.addRow(new Object[]{
                    resultset.getString("moduleCode"),
                    resultset.getString("moduleName"),
                    resultset.getString("semester")
                });
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }


    // ==========================================
    // UPDATE STUDENT MODULE semester
    // ==========================================
    public boolean updateStudentModule(
            StudentModule studentModule) {

        String sql =
                "UPDATE student_modules "
              + "SET semester = ? "
              + "WHERE studentNumber = ? "
              + "AND moduleCode = ?";

        try {

            Connection connection =
                    Config.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(
                    1,
                    studentModule.getSemester()
            );

            statement.setString(
                    2,
                    studentModule.getStudentNumber()
            );

            statement.setString(
                    3,
                    studentModule.getModuleCode()
            );

            int rowsUpdated =
                    statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println(e.getMessage());
            return false;
        }
    }


    // ==========================================
    // DELETE MODULE FROM STUDENT
    // ==========================================
    public boolean deleteStudentModule(
            String studentNumber,
            String moduleCode) {

        String sql =
                "DELETE FROM student_modules "
              + "WHERE studentNumber = ? "
              + "AND moduleCode = ?";

        try {

            Connection connection =
                    Config.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, studentNumber);
            statement.setString(2, moduleCode);

            int rowsDeleted =
                    statement.executeUpdate();

            return rowsDeleted > 0;

        } catch (SQLException e) {

            System.out.println(e.getMessage());
            return false;
        }
    }
}