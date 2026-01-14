/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.hoadon;
import entity.ety.nv;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class hoadondao {
    public List<hoadon>getAllhoadon(){
    String getAllhoadonsql="select hd.ma_hoa_don,hd.id_nhan_vien,hd.ten_nguoi_nhan,hd.so_dien_thoai,hd.ngay_tao,hd.ngay_nhan_hang,hd.thanh_tien,tt.phuong_thuc,hd.trang_thai_don_hang from hoa_don hd join thanh_toan tt on tt.id_hoa_don=hd.id";
    return XQuery.getBeanList(hoadon.class, getAllhoadonsql);
    }
    public nv fillidnv(String id){
    String fillnvsql="select ma_nhan_vien from nhan_vien where id=?";
    return XQuery.getSingleBean(nv.class, fillnvsql, id);
    }
  
public List<hoadon> getHoaDonTheoTrangThai(String trangThai) {
    List<hoadon> list = new ArrayList<>();
    String sql = "select hd.ma_hoa_don,hd.id_nhan_vien,hd.ten_nguoi_nhan,hd.so_dien_thoai,hd.ngay_tao,hd.ngay_nhan_hang,hd.thanh_tien,tt.phuong_thuc,hd.trang_thai_don_hang from hoa_don hd join thanh_toan tt on tt.id_hoa_don=hd.id WHERE trang_thai_don_hang like ?";
    try {
        ResultSet rs = XJdbc.executeQuery(sql, trangThai);
        while (rs.next()) {
            hoadon hd = new hoadon();
          
            hd.setMa_hoa_don(rs.getString("ma_hoa_don"));
            hd.setId_nhan_vien(rs.getInt("id_nhan_vien"));
            hd.setTen_nguoi_nhan(rs.getString("ten_nguoi_nhan"));
            hd.setSo_dien_thoai(rs.getString("so_dien_thoai"));
            hd.setNgay_tao(rs.getDate("ngay_tao"));
            hd.setNgay_nhan_hang(rs.getDate("ngay_nhan_hang"));
            hd.setThanh_tien(rs.getBigDecimal("thanh_tien"));
            hd.setPhuong_thuc(rs.getString("phuong_thuc"));
            hd.setTrang_thai_don_hang(rs.getString("trang_thai_don_hang"));
            list.add(hd);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
public List<hoadon> getHoaDonTheohinhthuc(String hinhthuc) {
    List<hoadon> list = new ArrayList<>();
    String sql = "select hd.ma_hoa_don,hd.id_nhan_vien,hd.ten_nguoi_nhan,hd.so_dien_thoai,hd.ngay_tao,hd.ngay_nhan_hang,hd.thanh_tien,tt.phuong_thuc,hd.trang_thai_don_hang from hoa_don hd join thanh_toan tt on tt.id_hoa_don=hd.id WHERE tt.phuong_thuc like ?";
    try {
        ResultSet rs = XJdbc.executeQuery(sql, hinhthuc);
        while (rs.next()) {
            hoadon hd = new hoadon();
          
            hd.setMa_hoa_don(rs.getString("ma_hoa_don"));
            hd.setId_nhan_vien(rs.getInt("id_nhan_vien"));
            hd.setTen_nguoi_nhan(rs.getString("ten_nguoi_nhan"));
            hd.setSo_dien_thoai(rs.getString("so_dien_thoai"));
            hd.setNgay_tao(rs.getDate("ngay_tao"));
            hd.setNgay_nhan_hang(rs.getDate("ngay_nhan_hang"));
            hd.setThanh_tien(rs.getBigDecimal("thanh_tien"));
            hd.setPhuong_thuc(rs.getString("phuong_thuc"));
            hd.setTrang_thai_don_hang(rs.getString("trang_thai_don_hang"));
            list.add(hd);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
}
