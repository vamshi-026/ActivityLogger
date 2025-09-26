package com.al.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.al.model.ActivityModel;
import com.al.utility.DAOConnector;

public class ActivityDAO {

    public void logActivity(String username, String description) {
        try (Connection con = DAOConnector.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO user_activity_log (user_name, description) VALUES (?, ?)"
            );
            ps.setString(1, username);
            ps.setString(2, description);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<ActivityModel> getAllActivities() {
        List<ActivityModel> activities = new ArrayList<>();
        try (Connection con = DAOConnector.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM user_activity_log ORDER BY timestamp DESC");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ActivityModel am = new ActivityModel();
                am.setId(rs.getInt("activity_id"));
                am.setUsername(rs.getString("user_name"));
                am.setDescription(rs.getString("description"));
                am.setTimestamp(rs.getTimestamp("timestamp"));
                activities.add(am);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return activities;
    }
    public ActivityModel getActivityById(int id) {
        ActivityModel act = new ActivityModel();
        try (Connection con = DAOConnector.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM user_activity_log WHERE activity_id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                act.setId(rs.getInt("activity_id"));
                act.setUsername(rs.getString("user_name"));
                act.setDescription(rs.getString("description"));
                act.setTimestamp(rs.getTimestamp("timestamp"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return act;
    }

    public void updateActivity(int id, String newDesc) {
        try (Connection con = DAOConnector.getConnection()) {
            PreparedStatement ps = con.prepareStatement("UPDATE user_activity_log SET description = ? WHERE activity_id = ?");
            ps.setString(1, newDesc);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteActivity(int id) {
        try (Connection con = DAOConnector.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM user_activity_log WHERE activity_id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}