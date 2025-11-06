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
public class product extends koneksi {

    private int productID, productCategory, productPrice;
    private String productName, productDescription;
    private final Connection koneksi;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String qwery;

    public product() {
        koneksi = super.configDB();
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public int getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(int productCategory) {
        this.productCategory = productCategory;
    }

    public int getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public void tambahProduct() {
        qwery = "INSERT INTO product VALUES(?,?,?,?,?)";
        try {
            ps = koneksi.prepareStatement(qwery);
            ps.setInt(1, productID);
            ps.setString(2, productName);
            ps.setInt(3, productCategory);
            ps.setString(4, productDescription);
            ps.setInt(5, productPrice);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data gagal ditambahkan");
        }

    }

    public void ubahProduct() {
        qwery = "UPDATE product SET productName=?, productCategory=?, productDescription=?, productPrice=? WHERE productId=?";
        try {
            ps = koneksi.prepareStatement(qwery);
            ps.setString(1, productName);
            ps.setInt(2, productCategory);
            ps.setString(3, productDescription);
            ps.setInt(4, productPrice);
            ps.setInt(5, productID);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data gagal diubah");
        }

    }

    public void hapusProduct() {
        qwery = "DELETE FROM product WHERE productId=?";
        try {
            ps = koneksi.prepareStatement(qwery);
            ps.setInt(1, productID);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data gagal dihapus");
        }

    }

    public ResultSet tampilProduct() {
        qwery = "SELECT p.productId, p.productName, c.categoryName AS productCategory, "
                + "p.productDescription, p.productPrice "
                + "FROM product p "
                + "JOIN category c ON p.productCategory = c.categoryId";
        try {
            st = koneksi.createStatement();
            rs = st.executeQuery(qwery);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menampilkan data: " + e.getMessage());
        }
        return rs;
    }

    public ResultSet tampilComboBox() {
        qwery = "SELECT categoryId, categoryName FROM category";
        try {
            st = koneksi.createStatement();
            rs = st.executeQuery(qwery);
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data gagal ditampilkan: " + sQLException.getMessage());
        }
        return rs;
    }

    public void setProductCategory(String namaCategory) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
