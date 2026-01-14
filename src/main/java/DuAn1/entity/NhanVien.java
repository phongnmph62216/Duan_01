/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DuAn1.entity;

import java.util.Date;
import lombok.Builder;

@Builder
public class NhanVien {
    private int id;
    private String ma_nhan_vien;
    private String ho_va_ten;
    private boolean Chuc_vu;
    private Date ngay_sinh;
    private String gioi_tinh;
    private boolean trang_thai;
    private String dia_chi;
    private String can_cuoc;
    private String email;
    private String so_dien_thoai;
    private Date ngay_tuyen_dung;
    private String ten_dang_nhap;
    private String mat_khau;
    private String anh;
    private Date ngay_tao;
    private Date ngay_sua;
    private String nguoi_tao;
    private String nguoi_sua;

    public NhanVien() {
    }

    public NhanVien(int id, String ma_nhan_vien, String ho_va_ten, boolean Chuc_vu, Date ngay_sinh, String gioi_tinh, boolean trang_thai, String dia_chi, String can_cuoc, String email, String so_dien_thoai, Date ngay_tuyen_dung, String ten_dang_nhap, String mat_khau, String anh, Date ngay_tao, Date ngay_sua, String nguoi_tao, String nguoi_sua) {
        this.id = id;
        this.ma_nhan_vien = ma_nhan_vien;
        this.ho_va_ten = ho_va_ten;
        this.Chuc_vu = Chuc_vu;
        this.ngay_sinh = ngay_sinh;
        this.gioi_tinh = gioi_tinh;
        this.trang_thai = trang_thai;
        this.dia_chi = dia_chi;
        this.can_cuoc = can_cuoc;
        this.email = email;
        this.so_dien_thoai = so_dien_thoai;
        this.ngay_tuyen_dung = ngay_tuyen_dung;
        this.ten_dang_nhap = ten_dang_nhap;
        this.mat_khau = mat_khau;
        this.anh = anh;
        this.ngay_tao = ngay_tao;
        this.ngay_sua = ngay_sua;
        this.nguoi_tao = nguoi_tao;
        this.nguoi_sua = nguoi_sua;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMa_nhan_vien() {
        return ma_nhan_vien;
    }

    public void setMa_nhan_vien(String ma_nhan_vien) {
        this.ma_nhan_vien = ma_nhan_vien;
    }

    public String getHo_va_ten() {
        return ho_va_ten;
    }

    public void setHo_va_ten(String ho_va_ten) {
        this.ho_va_ten = ho_va_ten;
    }

    public boolean isChuc_vu() {
        return Chuc_vu;
    }

    public void setChuc_vu(boolean Chuc_vu) {
        this.Chuc_vu = Chuc_vu;
    }

    public Date getNgay_sinh() {
        return ngay_sinh;
    }

    public void setNgay_sinh(Date ngay_sinh) {
        this.ngay_sinh = ngay_sinh;
    }

    public String getGioi_tinh() {
        return gioi_tinh;
    }

    public void setGioi_tinh(String gioi_tinh) {
        this.gioi_tinh = gioi_tinh;
    }

    public boolean isTrang_thai() {
        return trang_thai;
    }

    public void setTrang_thai(boolean trang_thai) {
        this.trang_thai = trang_thai;
    }

    public String getDia_chi() {
        return dia_chi;
    }

    public void setDia_chi(String dia_chi) {
        this.dia_chi = dia_chi;
    }

    public String getCan_cuoc() {
        return can_cuoc;
    }

    public void setCan_cuoc(String can_cuoc) {
        this.can_cuoc = can_cuoc;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSo_dien_thoai() {
        return so_dien_thoai;
    }

    public void setSo_dien_thoai(String so_dien_thoai) {
        this.so_dien_thoai = so_dien_thoai;
    }

    public Date getNgay_tuyen_dung() {
        return ngay_tuyen_dung;
    }

    public void setNgay_tuyen_dung(Date ngay_tuyen_dung) {
        this.ngay_tuyen_dung = ngay_tuyen_dung;
    }

    public String getTen_dang_nhap() {
        return ten_dang_nhap;
    }

    public void setTen_dang_nhap(String ten_dang_nhap) {
        this.ten_dang_nhap = ten_dang_nhap;
    }

    public String getMat_khau() {
        return mat_khau;
    }

    public void setMat_khau(String mat_khau) {
        this.mat_khau = mat_khau;
    }

    public String getAnh() {
        return anh;
    }

    public void setAnh(String anh) {
        this.anh = anh;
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
