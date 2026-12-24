/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Laptop extends ThietBi{
    private String CauHinh;
    
    public Laptop(String ma_tb, String ten_tb, String hang_sx, String CauHinh, double gia_thue_ngay, String trang_thai) {
        super(ma_tb, ten_tb, "Laptop", hang_sx, gia_thue_ngay, trang_thai);
        this.CauHinh = CauHinh;
    }
    
    @Override 
    public String getThongSoRieng() {
        return CauHinh;
    }
    
    @Override
    public double tinhTienThue(int so_ngay) {
        return getGiaThueNgay() * so_ngay;
    }
    // Getter & Setter của thuộc tính riêng
    public String getCauHinh() {
        return CauHinh;
    }
    public void setCauHinh(String cauHinh) {
        this.CauHinh = CauHinh;
    }
}
