/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.studentadministration.dao;

import com.mycompany.studentadministration.database.Config;
import com.mycompany.studentadministration.model.Module;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class ModuleDao {
     //
    // ==============================
    // ADD MODULE
    // ==============================
    public boolean addModule(Module module) {

        String sql = "INSERT INTO modules(moduleCode, moduleName) "
                   + "VALUES(?, ?)";

        try {

            Connection connection = Config.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, module.getModuleCode());
            statement.setString(2, module.getModuleName());

            int rowsInserted =
                    statement.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {

            System.out.println(e.getMessage());
            return false;
        }
    }


    // ==============================
    // GET MODULE BY CODE
    // ==============================
    public Module getModule(String moduleCode) {

        String sql =
                "SELECT * FROM modules WHERE moduleCode = ?";

        try {

            Connection connection = Config.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, moduleCode);

            ResultSet resultset =
                    statement.executeQuery();

            if (resultset.next()) {

                Module module = new Module();

                module.setModuleCode(
                        resultset.getString("moduleCode")
                );

                module.setModuleName(
                        resultset.getString("moduleName")
                );

                return module;
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }

        return null;
    }


    // ==============================
    // GET ALL MODULES
    // ==============================
    public void getAllModules(DefaultTableModel model) {

        // Clear existing rows
        model.setRowCount(0);

        String sql = "SELECT * FROM modules";

        try {

            Connection connection = Config.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            ResultSet resultset =
                    statement.executeQuery();

            while (resultset.next()) {

                model.addRow(new Object[]{
                    resultset.getString("moduleCode"),
                    resultset.getString("moduleName")
                });
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }


    // ==============================
    // UPDATE MODULE
    // ==============================
    public boolean updateModule(Module module) {

        String sql =
                "UPDATE modules SET moduleName = ? "
              + "WHERE moduleCode = ?";

        try {

            Connection connection = Config.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, module.getModuleName());
            statement.setString(2, module.getModuleCode());

            int rowsUpdated =
                    statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            System.out.println(e.getMessage());
            return false;
        }
    }


    // ==============================
    // DELETE MODULE
    // ==============================
    public boolean deleteModule(String moduleCode) {

        String sql =
                "DELETE FROM modules WHERE moduleCode = ?";

        try {

            Connection connection = Config.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, moduleCode);

            int rowsDeleted =
                    statement.executeUpdate();

            return rowsDeleted > 0;

        } catch (SQLException e) {

            System.out.println(e.getMessage());
            return false;
        }
    }
}