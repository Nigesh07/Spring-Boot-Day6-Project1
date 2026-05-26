package com.day6.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.day6.model.Bug;
import com.day6.util.DBUtil;

public class BugDAO {

    public void insertBug(Bug bug) {

        try {

            Connection conn = DBUtil.getConnection();

            String query =
                    "INSERT INTO bugs(title,severity,assigned_to,status) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setString(1, bug.getTitle());
            ps.setString(2, bug.getSeverity());
            ps.setString(3, bug.getAssignedTo());
            ps.setString(4, bug.getStatus());

            ps.executeUpdate();

            System.out.println("Bug Added To Database");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void getAllBugs() {

        try {

            Connection conn = DBUtil.getConnection();

            String query = "SELECT * FROM bugs";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " +
                        rs.getInt("id"));

                System.out.println("Title: " +
                        rs.getString("title"));

                System.out.println("Severity: " +
                        rs.getString("severity"));

                System.out.println("Assigned To: " +
                        rs.getString("assigned_to"));

                System.out.println("Status: " +
                        rs.getString("status"));

                System.out.println("----------------");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}