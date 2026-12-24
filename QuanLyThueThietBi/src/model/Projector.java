/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Projector extends ThietBi{
    private String DoSangLumen;
    
    public Projector(String ma_tb, String ten_tb, String hang_sx, String DoSangLumen, double gia_thue_ngay, String trang_thai) {
        super(ma_tb, ten_tb, "Projector", hang_sx, gia_thue_ngay, trang_thai);
        this.DoSangLumen = DoSangLumen;
    }
    
    @Override 
    public String getThongSoRieng() {
        return DoSangLumen;
    }
    
    @Override
    public double tinhTienThue(int so_ngay) {
        return getGiaThueNgay() * so_ngay;
    }
    // Getter & Setter của thuộc tính riêng
    public String getDoSangLumen() {
        return DoSangLumen;
    }
    public void setDoSangLumen(String DoSangLumen) {
        this.DoSangLumen = DoSangLumen;
    }
}

