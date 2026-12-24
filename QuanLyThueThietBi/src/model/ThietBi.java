/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
public abstract class ThietBi {
    private String ma_tb;
    private String ten_tb;
    private String loai_tb;
    private String hang_sx;
    private double gia_thue_ngay;
    private String trang_thai;
    
    public ThietBi(String ma_tb, String ten_tb, String loai_tb, String hang_sx, double gia_thue_ngay, String trang_thai) {
        this.ma_tb = ma_tb;
        this.ten_tb = ten_tb;
        this.loai_tb = loai_tb;
        this.hang_sx = hang_sx;
        this.gia_thue_ngay = gia_thue_ngay;
        this.trang_thai = trang_thai;
    }
    // Trừu tượng
    public abstract String getThongSoRieng();
    public abstract double tinhTienThue(int so_ngay);
    // Getter & Setter
    public String getMaTB() {return ma_tb;}
    public void setMaTB(String ma_tb) {this.ma_tb = ma_tb;}
    public String getTenTB() {return ten_tb;}
    public void setTenTB(String ten_tb) {this.ten_tb = ten_tb;}
    public String getLoaiTB() {return loai_tb;}
    public void setLoaiTB(String loai_tb) {this.loai_tb = loai_tb;}
    public String getHangSX() {return hang_sx;}
    public void setHangSX(String hang_sx) {this.hang_sx = hang_sx;}
    public double getGiaThueNgay() {return gia_thue_ngay;}
    public void setGiaThueNgay(double gia_thue_ngay) {this.gia_thue_ngay = gia_thue_ngay;}
    public String getTrangThai() {return trang_thai;}
    public void setTrangThai(String trang_thai) {this.trang_thai = trang_thai;}
}
