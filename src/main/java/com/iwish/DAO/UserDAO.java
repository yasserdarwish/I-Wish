/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.iwish.DAO;

import com.iwish.Database.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author Yasser
 */
public class UserDAO {
    
    public static int register(String name, String email, String password){
        String sql = "Insert Into USERS (name, email, password) Values(?, ?, ?)";
        int result = 0;
        try(Connection connection = Database.getConnection()){
            PreparedStatement statement = connection.prepareStatement(sql);
            
            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, password);
            
            result = statement.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(UserDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return result;
    }
}
