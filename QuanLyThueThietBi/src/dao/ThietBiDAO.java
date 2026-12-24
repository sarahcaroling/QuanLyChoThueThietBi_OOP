/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Laptop;
import model.MayAnh;
import model.Projector;
import model.ThietBi;
import utils.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ThietBiDAO {
    // Lấy toàn bộ danh sách thiết bị từ MySQL
    public List<ThietBi> getAll() {
        List<ThietBi> list = new ArrayList<>();
        String sql = "SELECT * FROM thiet_bi";
        
        try (Connection con = DB_Connection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);    
            ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                list.add(taoDoiTuongTuResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Thêm thiết bị mới
    public boolean insert(ThietBi tb) {
        String sql = "INSERT INTO thiet_bi (ma_tb, ten_tb, loai_tb, hang_sx, thong_so_rieng, gia_thue_ngay, trang_thai) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DB_Connection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
        
            ps.setString(1, tb.getMaTB());
            ps.setString(2, tb.getTenTB());
            ps.setString(3, tb.getLoaiTB());
            ps.setString(4, tb.getHangSX());
            ps.setString(5, tb.getThongSoRieng());
            ps.setDouble(6, tb.getGiaThueNgay());
            ps.setString(7, tb.getTrangThai());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Cập nhật thông tin thiết bị
    public boolean update(ThietBi tb) {
        String sql = "UPDATE thiet_bi SET ten_tb=?, loai_tb=?, hang_sx=?, thong_so_rieng=?, gia_thue_ngay=?, trang_thai=? WHERE ma_tb=?";
        try (Connection con = DB_Connection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
        
            ps.setString(1, tb.getTenTB());
            ps.setString(2, tb.getLoaiTB());
            ps.setString(3, tb.getHangSX());
            ps.setString(4, tb.getThongSoRieng());
            ps.setDouble(5, tb.getGiaThueNgay());
            ps.setString(6, tb.getTrangThai());
            ps.setString(7, tb.getMaTB());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Xóa thiết bị theo mã
    public boolean delete(String ma_tb) {
        String sql = "DELETE FROM thiet_bi WHERE ma_tb=?";
        try (Connection conn = DB_Connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ma_tb);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Tìm kiếm thiết bị theo mã hoặc tên
    public List<ThietBi> search(String keyword) {
        List<ThietBi> list = new ArrayList<>();
        String sql = "SELECT * FROM thiet_bi WHERE ma_tb LIKE ? OR ten_tb LIKE ?";

        try (Connection conn = DB_Connection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(taoDoiTuongTuResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Hàm hỗ trợ: Chuyển 1 dòng dữ liệu SQL thành đúng đối tượng con (MayAnh / Laptop / Projector)
    private ThietBi taoDoiTuongTuResultSet(ResultSet rs) throws SQLException {
        String ma = rs.getString("ma_tb");
        String ten = rs.getString("ten_tb");
        String loai = rs.getString("loai_tb");
        String hang = rs.getString("hang_sx");
        String thongSo = rs.getString("thong_so_rieng");
        double gia = rs.getDouble("gia_thue_ngay");
        String trangThai = rs.getString("trang_thai");

        switch (loai) {
            case "Máy ảnh":
                return new MayAnh(ma, ten, hang, thongSo, gia, trangThai);
            case "Laptop":
                return new Laptop(ma, ten, hang, thongSo, gia, trangThai);
            default:
                return new Projector(ma, ten, hang, thongSo, gia, trangThai);
        }
    }
    
    
    
}
