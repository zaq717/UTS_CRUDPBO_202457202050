/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

/**
 *
 * @author HP
 */
public class category extends koneksi {

    private int categoryID;
    private String categoryName;
    private final Connection koneksi;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String qwery;

    public category() {
        this.koneksi = super.configDB();
    }

    public int getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(int categoryID) {
        this.categoryID = categoryID;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
     public void tambahCategory() {
        qwery = "INSERT INTO category VALUES(?,?)";
        try {
            ps = koneksi.prepareStatement(qwery);
            ps.setInt(1, categoryID);
            ps.setString(2, categoryName);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data gagal ditambahkan");
        }

    }

    public void ubahCategory() {
        qwery = "UPDATE category SET categoryName=? WHERE categoryId=?";
        try {
            ps = koneksi.prepareStatement(qwery);
            ps.setString(1, categoryName);
            ps.setInt(2, categoryID);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data gagal diubah");
        }

    }

    public void hapusCategory() {
        qwery = "DELETE FROM category WHERE categoryId=?";
        try {
            ps = koneksi.prepareStatement(qwery);
            ps.setInt(1, categoryID);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data gagal dihapus");
        }

    }

    public ResultSet tampilCategory() {
        qwery = "SELECT*FROM category";
        try {
            st = koneksi.createStatement();
            rs = st.executeQuery(qwery);
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "data gagal di tampilkan");
        }
        return rs;
    }

}
