/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import com.sun.jdi.connect.spi.Connection;
import entyti.phieu_giam_gia_entyti;
import java.net.ConnectException;
import java.util.List;
import util.XJdbc;
import util.XQuery;
import class_ma_TU_sinh.ma_phieugiamgia_tusinh;
import java.sql.PreparedStatement;
/**
 *
 * @author ADMIN
 */
public class phieu_giam_giadao {
   public List<phieu_giam_gia_entyti>getAllphieu_giam_gia(){
        String getAllphieu_giam_giasql="select pgg.ma_phieu_giam_gia,pgg.ten_phieu_giam_gia,pgg.loai_giam_gia,pgg.gia_giam,pgg.ngay_bat_dau,pgg.ngay_ket_thuc,pgg.dieu_kien_giam,pgg.so_lan,pgg.trang_thai from phieu_giam_gia pgg";
        return XQuery.getBeanList(phieu_giam_gia_entyti.class, getAllphieu_giam_giasql);
    }
  
   public phieu_giam_gia_entyti them(phieu_giam_gia_entyti entyti){
       entyti.setMa_phieu_giam_gia(ma_phieugiamgia_tusinh.generatepgg());             
               
       String themsql="INSERT INTO phieu_giam_gia (ma_phieu_giam_gia, ten_phieu_giam_gia,  loai_giam_gia, gia_giam,ngay_bat_dau, ngay_ket_thuc, dieu_kien_giam, so_lan,  trang_thai)VALUES(?,?,?,? , ?, ?,? ,?, ?)";
        Object[] values={
            entyti.getMa_phieu_giam_gia(),
            entyti.getTen_phieu_giam_gia(),
            entyti.isLoai_giam_gia(),
            entyti.getGia_giam(),
            entyti.getNgay_bat_dau(),
            entyti.getNgay_ket_thuc(),
            entyti.getDieu_kien_giam(),
            entyti.getSo_lan(),
            entyti.getTrang_thai()
        };
       XJdbc.executeUpdate(themsql,values);
       return entyti;
   }
   public void sua(phieu_giam_gia_entyti pgg,String ma){
    String suasql="UPDATE phieu_giam_gia SET ten_phieu_giam_gia=?,loai_giam_gia=?,gia_giam=? ,ngay_bat_dau=?,ngay_ket_thuc=?,dieu_kien_giam=?,so_lan=?,trang_thai= ? where ma_phieu_giam_gia=?";
    XJdbc.executeUpdate(suasql,
        pgg.getTen_phieu_giam_gia(),
        pgg.isLoai_giam_gia(),
        pgg.getGia_giam(),
        pgg.getNgay_bat_dau(),
        pgg.getNgay_ket_thuc(),
        pgg.getDieu_kien_giam(),
        pgg.getSo_lan(),
        pgg.getTrang_thai(),
        ma
    );
}
 public int delete(String ma){
    String deletesql="delete from phieu_giam_gia WHERE ma_phieu_giam_gia=?";
    return XJdbc.executeUpdate(deletesql,ma);
   }

}