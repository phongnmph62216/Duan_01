/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import class_ma_TU_sinh.matusinh_hoadon;
import entity.hoadon;
import entity.ety.nv;
import entity.lichsuhoadon;
import java.sql.Connection;
import java.sql.DriverManager;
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
    String getAllhoadonsql="select hd.ma_hoa_don,hd.id_nhan_vien,hd.ten_nguoi_nhan,hd.so_dien_thoai,hd.ngay_tao,hd.ngay_nhan_hang,hd.thanh_tien,tt.Phuong_thuc,hd.trang_thai_don_hang from hoa_don hd join thanh_toan tt on tt.id_hoa_don=hd.id";
    return XQuery.getBeanList(hoadon.class, getAllhoadonsql);
    }
    public nv fillidnv(String id){
    String fillnvsql="select ma_nhan_vien from nhan_vien where id=?";
    return XQuery.getSingleBean(nv.class, fillnvsql, id);
    }
  
public List<hoadon> getHoaDonTheoTrangThai(String trangThai) {
    List<hoadon> list = new ArrayList<>();
    String sql = "select hd.ma_hoa_don,hd.id_nhan_vien,hd.ten_nguoi_nhan,hd.so_dien_thoai,hd.ngay_tao,hd.ngay_nhan_hang,hd.thanh_tien,tt.Phuong_thuc,hd.trang_thai_don_hang from hoa_don hd join thanh_toan tt on tt.id_hoa_don=hd.id WHERE trang_thai_don_hang like ?";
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
            hd.setThanh_tien(rs.getBigDecimal("thanh_tien")); // Đúng tên cột
            hd.setPhuong_thuc(rs.getString("Phuong_thuc"));   // Đúng tên cột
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
    String sql = "select hd.ma_hoa_don,hd.id_nhan_vien,hd.ten_nguoi_nhan,hd.so_dien_thoai,hd.ngay_tao,hd.ngay_nhan_hang,hd.thanh_tien,tt.Phuong_thuc,hd.trang_thai_don_hang from hoa_don hd join thanh_toan tt on tt.id_hoa_don=hd.id WHERE tt.phuong_thuc like ?";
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
            hd.setThanh_tien(rs.getBigDecimal("thanh_tien")); // Đúng tên cột
            hd.setPhuong_thuc(rs.getString("Phuong_thuc"));   // Đúng tên cột
            hd.setTrang_thai_don_hang(rs.getString("trang_thai_don_hang"));
            list.add(hd);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
 public Integer getIdByMa(String maHoaDon) {
        String sql = "SELECT id FROM hoa_don WHERE ma_hoa_don = ?";
        try (Connection con = XJdbc.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maHoaDon);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // Không tìm thấy
    }

    // Cập nhật trạng thái hóa đơn
    public void updateTrangThai(int idHoaDon, int trangThai) {
        String sql = "UPDATE hoa_don SET trang_thai = ? WHERE id = ?";
        try (Connection con = XJdbc.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, trangThai);
            ps.setInt(2, idHoaDon);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
public List<hoadon> getHoaDonDangChoThanhToan() {
    List<hoadon> list = new ArrayList<>();
    String sql = "SELECT ma_hoa_don, id_nhan_vien, ngay_tao, trang_thai_don_hang " +
                 "FROM hoa_don WHERE trang_thai_don_hang = N'Chờ thanh toán'";
    try {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        Connection conn = DriverManager.getConnection(
            "jdbc:sqlserver://localhost:1433;databaseName=DUAN1;encrypt=false",
            "sa", "123" // thay user/pass đúng
        );
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            hoadon hd = new hoadon();
            hd.setMa_hoa_don(rs.getString("ma_hoa_don"));
            hd.setId_nhan_vien(rs.getInt("id_nhan_vien"));
            hd.setNgay_tao(rs.getDate("ngay_tao"));
            hd.setTrang_thai_don_hang(rs.getString("trang_thai_don_hang"));
            list.add(hd);
        }

        rs.close();
        ps.close();
        conn.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
public hoadon taohd(hoadon hd){
//hd.setMa_hoa_don(matusinh_hoadon.generatehoadon());
String sql="insert into hoa_don(ma_hoa_don,id_nhan_vien,ngay_tao,trang_thai_don_hang)values(?,?,?,?)";
Object[] values={
hd.getMa_hoa_don(),hd.getId_nhan_vien(),hd.getNgay_tao(),hd.getTrang_thai_don_hang()};
XJdbc.executeUpdate(sql, values);
return hd;
}

     


}
