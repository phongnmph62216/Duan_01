/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.ety.mau;
import entity.hoadonchitiet;

import entity.ety.nv;
import entity.ety.thuong;
import entity.ety.vatl;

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
public class hoadonchitietdao {
   
     public List<hoadonchitiet> selectByMaHoaDon(String maHD) {
        List<hoadonchitiet> list = new ArrayList<>();
        String sql = "SELECT  \n" +
"    ctsp.ma_chi_tiet_san_pham, \n" +
"    sp.ten_san_pham,  \n" +
"	ctsp.id_mau, \n" +
"	ctsp.id_vat_lieu,\n" +
"	ctsp.id_thuong_hieu,\n" +
"    hct.don_gia, \n" +
"    hct.so_luong, \n" +
"    hct.thanh_tien, \n" +
"    hct.trang_thai \n" +
"FROM hoa_don_chi_tiet hct \n" +
"JOIN chi_tiet_san_pham ctsp ON hct.id_chi_tiet_san_pham = ctsp.id \n" +
"JOIN san_pham sp ON ctsp.id_san_pham = sp.id \n" +
"WHERE hct.id_hoa_don = ?";
        try {
            ResultSet rs = XJdbc.executeQuery(sql, maHD);
            while (rs.next()) {
                hoadonchitiet ct = new hoadonchitiet();
                ct.setMa_chi_tiet_san_pham(rs.getString(1));
                ct.setTen_san_pham(rs.getString(2));
                ct.setId_mau(rs.getInt(3));
                ct.setId_vat_lieu(rs.getInt(4));
                ct.setId_thuong_hieu(rs.getInt(5));
                ct.setDon_gia(rs.getBigDecimal(6));
                ct.setSo_luong(rs.getInt(7));
                ct.setThanh_tien(rs.getBigDecimal(8));
                list.add(ct);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
      public mau fillidmau(String id){
    String fillnvsql="select ten_mau from mau_sac where id=?";
    return XQuery.getSingleBean( mau.class, fillnvsql, id);
    }
       public vatl fillidvatlieu(String id){
    String fillnvsql="select ten_vat_lieu from vat_lieu where id=?";
    return XQuery.getSingleBean(vatl.class, fillnvsql, id);
    }
        public thuong fillidthuonghieu(String id){
    String fillnvsql="select ten_thuong_hieu from thuong_hieu where id=?";
    return XQuery.getSingleBean(thuong.class, fillnvsql, id);
    }
}
