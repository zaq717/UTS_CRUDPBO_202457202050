/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kelas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class user extends koneksi {

    private String userName, userEmail, userPassword, userFullName;
    private int userStatus;
    private final Connection koneksi;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String qwery;

    public user() {
        koneksi = super.configDB();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

    public int getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(int userStatus) {
        this.userStatus = userStatus;
    }

    public void tambahUser() {
        qwery = "INSERT INTO user VALUES(?,?,MD5(?),?,?)";
        try {
            ps = koneksi.prepareStatement(qwery);
            ps.setString(1, userName);
            ps.setString(2, userEmail);
            ps.setString(3, userPassword);
            ps.setString(4, userFullName);
            ps.setInt(5, userStatus);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data gagal ditambahkan");
        }

    }

    public void ubahUser() {
        try {
            // Jika password kosong, jangan ubah password
            if (userPassword.isEmpty()) {
                qwery = "UPDATE user SET userEmail=?, userFullName=?, userStatus=? WHERE userName=?";
                ps = koneksi.prepareStatement(qwery);
                ps.setString(1, userEmail);
                ps.setString(2, userFullName);
                ps.setInt(3, userStatus);
                ps.setString(4, userName);
            } else {
                // Jika password diisi, update sekaligus password (gunakan MD5)
                qwery = "UPDATE user SET userEmail=?, userPassword=MD5(?), userFullName=?, userStatus=? WHERE userName=?";
                ps = koneksi.prepareStatement(qwery);
                ps.setString(1, userEmail);
                ps.setString(2, userPassword);
                ps.setString(3, userFullName);
                ps.setInt(4, userStatus);
                ps.setString(5, userName);
            }

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Data gagal diubah: " + ex.getMessage());
        }

    }

    public void hapusUser() {
        qwery = "DELETE FROM user WHERE userName=?";
        try {
            ps = koneksi.prepareStatement(qwery);
            ps.setString(1, userName);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data gagal dihapus");
        }

    }

    public ResultSet tampilUser() {
        qwery = "SELECT*FROM user";
        try {
            st = koneksi.createStatement();
            rs = st.executeQuery(qwery);
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "data gagal di tampilkan");
        }
        return rs;
    }

    public void LogIn() {
        qwery = "SELECT*FROM user WHERE userName=? AND userPassword=MD5(?)";
        try {
            ps = koneksi.prepareStatement(qwery);
            ps.setString(1, userName);
            ps.setString(2, userPassword);
            rs = ps.executeQuery();
            if (rs.next()) {
                sesion.setUsername(rs.getString("userName"));
                sesion.setUseremail(rs.getString("userEmail"));
                sesion.setFullnama(rs.getString("userFullName"));
                sesion.setStatus("Active");
            } else {
                sesion.setStatus("Inactive");
                JOptionPane.showMessageDialog(null, "Login Gagal");
            }
        } catch (SQLException sQLException) {
        }
    }

    public void LogOut() {
        sesion.setUsername("");
        sesion.setUseremail("");
        sesion.setFullnama("");
        sesion.setStatus("");

    }
}
