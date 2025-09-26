package com.al.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.al.model.LoginModel;
import com.al.model.RegisterModel;
import com.al.utility.DAOConnector;

public class RegisterDAO {
    String status = "false";

    public String insertIntoUser(RegisterModel rm) {
        try (Connection con = DAOConnector.getConnection()) {
            if (con == null) {
                System.out.println("Failed to establish DB connection.");
                return status;
            }

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users (user_name, first_name, last_name, password, email, phonenumber, age, fullname) VALUES (?, ?, ?, ?, ?, ?, ?, ?)"
            );
            ps.setString(1, rm.getUsername());
            ps.setString(2, rm.getFirstname());
            ps.setString(3, rm.getLastname());
            ps.setString(4, rm.getPassword());
            ps.setString(5, rm.getEmail());
            ps.setLong(6, rm.getPhonenumber());
            ps.setInt(7, rm.getAge());
            ps.setString(8, rm.getFullname());

            int n = ps.executeUpdate();
            if (n >= 1) status = "true";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    public String selectFromUser(LoginModel lm) {
        try (Connection con = DAOConnector.getConnection()) {
            if (con == null) {
                System.out.println("Failed to establish DB connection.");
                return status;
            }

            PreparedStatement ps = con.prepareStatement(
                "SELECT count(*) FROM users WHERE user_name = ? AND password = ?"
            );
            ps.setString(1, lm.getUsername());
            ps.setString(2, lm.getPassword());
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int count = rs.getInt(1);
                if (count >= 1) status = "true";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}