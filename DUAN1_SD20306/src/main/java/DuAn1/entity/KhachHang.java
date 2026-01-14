/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DuAn1.entity;

import java.util.Date;

/**
 *
 * @author Admin
 */
public class KhachHang {
    private Integer id;
    private String ma_khach_hang;
    private String ho_va_ten;
    private String so_dien_thoai;
    private String email;
    private String gioi_tinh;
    private String dia_chi;
    private Date ngay_tao;
    private Date ngay_sua;
    private String nguoi_tao;
    private String nguoi_sua;

    public KhachHang() {}

    public KhachHang(Integer id, String ma_khach_hang, String ho_va_ten, String so_dien_thoai, String email, String gioi_tinh, String dia_chi, Date ngay_tao, Date ngay_sua, String nguoi_tao, String nguoi_sua) {
        this.id = id;
        this.ma_khach_hang = ma_khach_hang;
        this.ho_va_ten = ho_va_ten;
        this.so_dien_thoai = so_dien_thoai;
        this.email = email;
        this.gioi_tinh = gioi_tinh;
        this.dia_chi = dia_chi;
        this.ngay_tao = ngay_tao;
        this.ngay_sua = ngay_sua;
        this.nguoi_tao = nguoi_tao;
        this.nguoi_sua = nguoi_sua;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMa_khach_hang() {
        return ma_khach_hang;
    }

    public void setMa_khach_hang(String ma_khach_hang) {
        this.ma_khach_hang = ma_khach_hang;
    }

    public String getHo_va_ten() {
        return ho_va_ten;
    }

    public void setHo_va_ten(String ho_va_ten) {
        this.ho_va_ten = ho_va_ten;
    }

    public String getSo_dien_thoai() {
        return so_dien_thoai;
    }

    public void setSo_dien_thoai(String so_dien_thoai) {
        this.so_dien_thoai = so_dien_thoai;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGioi_tinh() {
        return gioi_tinh;
    }

    public void setGioi_tinh(String gioi_tinh) {
        this.gioi_tinh = gioi_tinh;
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

    public Date getNgay_sua() {
        return ngay_sua;
    }

    public void setNgay_sua(Date ngay_sua) {
        this.ngay_sua = ngay_sua;
    }

    public String getNguoi_tao() {
        return nguoi_tao;
    }

    public void setNguoi_tao(String nguoi_tao) {
        this.nguoi_tao = nguoi_tao;
    }

    public String getNguoi_sua() {
        return nguoi_sua;
    }

    public void setNguoi_sua(String nguoi_sua) {
        this.nguoi_sua = nguoi_sua;
    }

    
}
