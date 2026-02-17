package com.hhj.dao;

import java.sql.*;
import java.util.*;
import com.hhj.util.HashUtil;

public class RegistrationDAO {

    public boolean insertFromForm(String username, String password,
                                  String mobile, String email) {

        String sql = "INSERT INTO registration " +
                "(userid, password, name, address, country, zip, email, sex, language, about) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        String hashed = HashUtil.sha256(password);

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, hashed);
            ps.setString(3, username);
            ps.setNull(4, Types.VARCHAR);
            ps.setString(5, "Canada");
            ps.setString(6, "00000");
            ps.setString(7, email);
            ps.setString(8, "NA");
            ps.setString(9, "English");
            ps.setString(10, "Mobile: " + mobile);

            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Map<String,String>> selectAll() {

        String sql = "SELECT userid, password, email, about FROM registration";

        List<Map<String,String>> list = new ArrayList<>();

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while(rs.next()){
                Map<String,String> row = new LinkedHashMap<>();
                row.put("userid", rs.getString("userid"));
                row.put("password", rs.getString("password"));
                row.put("email", rs.getString("email"));
                row.put("about", rs.getString("about"));
                list.add(row);
            }

        } catch (Exception e){
            e.printStackTrace();
        }

        return list;
    }
}