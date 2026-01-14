/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DuAn1.entity;

import java.math.BigDecimal;
import java.sql.Date;

/**
 *
 * @author Admin
 */
public class GiaoDich {
    private int id;
    private String ho_va_ten;
    private String ma_hoa_don;
    private String dia_chi;
    private Date ngay_tao;
    private BigDecimal thanh_tien;
    private String trang_thai_don_hang;

    public GiaoDich() {
    }

    public GiaoDich(int id, String ho_va_ten, String ma_hoa_don, String dia_chi, Date ngay_tao, BigDecimal thanh_tien, String trang_thai_don_hang) {
        this.id = id;
        this.ho_va_ten = ho_va_ten;
        this.ma_hoa_don = ma_hoa_don;
        this.dia_chi = dia_chi;
        this.ngay_tao = ngay_tao;
        this.thanh_tien = thanh_tien;
        this.trang_thai_don_hang = trang_thai_don_hang;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHo_va_ten() {
        return ho_va_ten;
    }

    public void setHo_va_ten(String ho_va_ten) {
        this.ho_va_ten = ho_va_ten;
    }

    public String getMa_hoa_don() {
        return ma_hoa_don;
    }

    public void setMa_hoa_don(String ma_hoa_don) {
        this.ma_hoa_don = ma_hoa_don;
    }

    public String getDia_chi() {
        return dia_chi;
    }

    public void setDia_chi(String dia_chi) {
        this.dia_chi = dia_chi;
    }

    public Date getNgay_tao() {
        return ngay_tao;
    }

    public void setNgay_tao(Date ngay_tao) {
        this.ngay_tao = ngay_tao;
    }

    public BigDecimal getThanh_tien() {
        return thanh_tien;
    }

    public void setThanh_tien(BigDecimal thanh_tien) {
        this.thanh_tien = thanh_tien;
    }

    public String getTrang_thai_don_hang() {
        return trang_thai_don_hang;
    }

    public void setTrang_thai_don_hang(String trang_thai_don_hang) {
        this.trang_thai_don_hang = trang_thai_don_hang;
    }

    
    
}
