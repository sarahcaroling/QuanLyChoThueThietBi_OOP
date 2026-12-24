/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class MayAnh extends ThietBi {
    private String ThongSoOngKinh;
    
    public MayAnh(String ma_tb, String ten_tb, String hang_sx, String ThongSoOngKinh, double gia_thue_ngay, String trang_thai) {
        super(ma_tb, ten_tb, "Máy ảnh", hang_sx, gia_thue_ngay, trang_thai);
        this.ThongSoOngKinh = ThongSoOngKinh;
    }
    
    @Override 
    public String getThongSoRieng() {
        return ThongSoOngKinh;
    }
    
    @Override
    public double tinhTienThue(int so_ngay) {
        return getGiaThueNgay() * so_ngay;
    }
    
    // Getter & Setter của thuộc tính riêng
    public String getThongSoOngKinh() {
        return ThongSoOngKinh;
    }
    public void setThongSoOngKinh(String thongSoOngKinh) {
        this.ThongSoOngKinh = ThongSoOngKinh;
    }
}
