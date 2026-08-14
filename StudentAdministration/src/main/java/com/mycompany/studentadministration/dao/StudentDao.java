/*  
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentadministration.dao;

import com.mycompany.studentadministration.database.Config;
import com.mycompany.studentadministration.model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author User
 */
public class StudentDao {

    ///
    ///THIS CLASS IF FOR ACCESSING DATABASE
    /// @param student
    ///
  
        ///
        ///ADDING STUDENTS
        ///
    /// @param student
    /// @return  
    public Boolean addStudent(Student student) {

        String sql = "INSERT INTO students(studentNumber,  surname,name,gender,course , email,contact) VALUES(?,?,?,?,?,?,?)";
        ///INSERTING QUERY
        
        try {
            Connection connection = Config.getConnection();
            ///calling database
            PreparedStatement statement = connection.prepareStatement(sql);
            ///prepare sql statement......this line also prevent sql injection
      
            statement.setString(1, student.getStudentNumber());
            ///it add values to the statement since they are empty
            statement.setString(2, student.getSurname());
            statement.setString(3, student.getName());
            ///the numbers are for position
            statement.setString(4, student.getGender());
            statement.setString(5, student.getCourse());
            statement.setString(6, student.getEmail());
            statement.setString(7, student.getContact());

            statement.executeUpdate();
         ///it modify data ,when u delete,add,update,
            return true;
        }catch (SQLException e) {
            System.out.println(e.getMessage());
        
            return false;

    ///get message error is more detailed
        }
    }
    
    
    ///
    ///LISTING STUDENTS
    /// @param model
    ///
    
  public void listStudent(DefaultTableModel model) {

        ///it clear existing rows
      model.setRowCount(0);

        String sql = "SELECT * FROM students";

        try {
            Connection connection = Config.getConnection();
            /// im calling database
           PreparedStatement statement = connection.prepareStatement(sql);
            ///prepare sql statement......this line also prevent sql injection
          
           ResultSet resultset = statement.executeQuery();                      //Resultset itis a library thhaat holds the rows returned by my select query

            while (resultset.next()) {
                ///loops through the rows til it returns false
               model.addRow(new Object[]{
                    resultset.getString("studentNumber"),
                    resultset.getString("surname"),
                    resultset.getString("name"),
                    resultset.getString("gender"),
                    resultset.getString("course"),
                    resultset.getString("email"),
                    resultset.getString("contact"),});
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    ///
  ///DELETING STUDENT
    /// @param studentNumber
    /// @return 
  ///
    
  
  public boolean deleteStudent(String studentNumber) {

        String sql = "DELETE FROM students  WHERE studentNumber =?";

        try {
            Connection connection = Config.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, studentNumber);

            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    ///
  ///UPDATE
    /// @param student
    /// @return 
  ///
  public boolean updateStudent(Student student) {

        String sql = " UPDATE students SET surname = ? , name = ? ,gender = ?,course = ? ,email = ? ,contact = ? WHERE studentNumber = ? ";

        try {

            Connection connection = Config.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, student.getSurname());
            statement.setString(2, student.getName());
            ///the numbers are for position of place holder
            statement.setString(3, student.getGender());
            statement.setString(4, student.getCourse());
            statement.setString(5, student.getEmail());
            statement.setString(6, student.getContact());
            statement.setString(7, student.getStudentNumber());

            int rowsUpdated = statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;

        }

    }


///
///SEARCH
    /// @param searchText
    /// @param model
///
  
  public void searchStudents(String searchText ,DefaultTableModel model){
      
      model.setRowCount(0);
      
     
      String sql = "SELECT * FROM students WHERE studentNumber LIKE ? OR surname LIKE ? OR name LIKE ? OR gender LIKE ? OR course LIKE ? OR email LIKE ? OR contact LIKE ?";
                                      
      
      try{
      Connection connection = Config.getConnection();
      PreparedStatement statement = connection.prepareStatement(sql);
      
      
       // Puting my searchText into the ?
       
       
        String searchValue = "%" + searchText + "%";

        statement.setString(1, searchValue);
        statement.setString(2, searchValue);
        statement.setString(3, searchValue);
        statement.setString(4, searchValue);
        statement.setString(5, searchValue);
        statement.setString(6, searchValue);
        statement.setString(7, searchValue);
        
       ResultSet resultset = statement.executeQuery();

        while (resultset.next()) {

            model.addRow(new Object[] {
                resultset.getString("studentNumber"),
                resultset.getString("surname"),
                resultset.getString("name"),
                resultset.getString("gender"),
                resultset.getString("course"),
                resultset.getString("email"),
                resultset.getString("contact")
            });
        }
      
      }catch(SQLException e){
          System.out.println(e.getMessage());
          
          
      }
      
  }
  
  
  
  
  }
  
    

