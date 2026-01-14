/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_chitiesanpham_tusinh;
import entity.SanPham;
import entity.chiTietSanPham;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daoChitietsanpham {

    String fill_all_ctsp_sql = """
                               SELECT ctsp.ma_chi_tiet_san_pham,ctsp.id_san_pham,ctsp.id_mau,ctsp.id_kich_thuoc,
                               ctsp.id_thuong_hieu,ctsp.id_loai_san_pham,ctsp.id_co_ao,ctsp.id_tay_ao,ctsp.id_vai_ao,
                               ctsp.id_vat_lieu,ctsp.so_luong_ton_kho,ctsp.gia_nhap,sp.trang_thai
                                                     FROM chi_tiet_san_pham ctsp
                                                     JOIN san_pham sp ON sp.id = ctsp.id_san_pham
                               """;
    String fill_by_id_spct = """
                             select * from chi_tiet_san_pham where id = ?
                             """;

  

    public List<chiTietSanPham> fillAllctsp() {

        return XQuery.getBeanList(chiTietSanPham.class, fill_all_ctsp_sql);

    }

    public chiTietSanPham fillByidspct(int id) {

        return XQuery.getSingleBean(chiTietSanPham.class, fill_by_id_spct, id);
    }

    public chiTietSanPham creatSPCT(chiTietSanPham chitietsanpham) {
        // Tự sinh mã
        chitietsanpham.setMa_chi_tiet_san_pham(ma_chitiesanpham_tusinh.generateCTSP());

        // 1. Insert vào bảng san_pham
        String sqlInsertSP = """
           INSERT INTO [dbo].[chi_tiet_san_pham]
                       ([id_san_pham]
                       ,[id_vat_lieu]
                       ,[id_kich_thuoc]
                       ,[id_mau]
                       ,[id_loai_san_pham]
                       ,[id_thuong_hieu]
                       ,[id_co_ao]
                       ,[id_tay_ao]
                       ,[id_vai_ao]
                       ,[ma_chi_tiet_san_pham]
                       ,[so_luong_ton_kho]
                       ,[gia_nhap]
                     
                       )
                 VALUES
                       (?,?,?,?,?,?,?,?,?,?,?,?)
        """;
        Object[] spValues = {
            chitietsanpham.getId_san_pham(),
            chitietsanpham.getId_vat_lieu(),
            chitietsanpham.getId_kich_thuoc(),
            chitietsanpham.getId_mau(),
            chitietsanpham.getId_loai_san_pham(),
            chitietsanpham.getId_thuong_hieu(),
            chitietsanpham.getId_co_ao(),
            chitietsanpham.getId_tay_ao(),
            chitietsanpham.getId_vai_ao(),
            chitietsanpham.getMa_chi_tiet_san_pham(),
            chitietsanpham.getSo_luong_ton_kho(),
            chitietsanpham.getGia_nhap()
        };
        XJdbc.executeUpdate(sqlInsertSP, spValues);

        // 2. Lấy id_san_pham vừa tạo bằng ma_san_pham
        String sqlGetID = "SELECT id_san_pham FROM chi_tiet_san_pham WHERE ma_chi_tiet_san_pham = ?";
        Object result = XJdbc.getValue(sqlGetID, chitietsanpham.getMa_chi_tiet_san_pham());

        if (result == null) {
            throw new RuntimeException("Không lấy được ID sản phẩm vừa thêm!");
        }

        int id_san_pham = (int) result;

        // 3. Insert vào chi_tiet_san_pham
        String sqlUpdateSP = """
            UPDATE san_pham
                                SET trang_thai = ? 
                                WHERE id  = ?
        """;
        Object[] ctValues = {
            chitietsanpham.isTrang_thai(),
            id_san_pham,};
        XJdbc.executeUpdate(sqlUpdateSP, ctValues);

        return chitietsanpham;
    }
    
    
   public chiTietSanPham updateSPCT(chiTietSanPham chitietsanpham) {
    String sqlUpdateSPCT = """
        UPDATE [dbo].[chi_tiet_san_pham]
        SET [id_san_pham] = ?,
            [id_vat_lieu] = ?,
            [id_kich_thuoc] = ?,
            [id_mau] = ?,
            [id_loai_san_pham] = ?,
            [id_thuong_hieu] = ?,
            [id_co_ao] = ?,
            [id_tay_ao] = ?,
            [id_vai_ao] = ?,
            [so_luong_ton_kho] = ?,
            [gia_nhap] = ?
        WHERE [ma_chi_tiet_san_pham] = ?
    """;

    Object[] spctValues = {
        chitietsanpham.getId_san_pham(),
        chitietsanpham.getId_vat_lieu(),
        chitietsanpham.getId_kich_thuoc(),
        chitietsanpham.getId_mau(),
        chitietsanpham.getId_loai_san_pham(),
        chitietsanpham.getId_thuong_hieu(),
        chitietsanpham.getId_co_ao(),
        chitietsanpham.getId_tay_ao(),
        chitietsanpham.getId_vai_ao(),
        chitietsanpham.getSo_luong_ton_kho(),
        chitietsanpham.getGia_nhap(),
        chitietsanpham.getMa_chi_tiet_san_pham()
    };

    XJdbc.executeUpdate(sqlUpdateSPCT, spctValues);

    return chitietsanpham;
}

   
   public chiTietSanPham findByMaCTSP(String maCTSP) {
    String sql = """
        SELECT ctsp.ma_chi_tiet_san_pham,ctsp.id_san_pham,ctsp.id_mau,ctsp.id_kich_thuoc,
               ctsp.id_thuong_hieu,ctsp.id_loai_san_pham,ctsp.id_co_ao,ctsp.id_tay_ao,
               ctsp.id_vai_ao,ctsp.id_vat_lieu,ctsp.so_luong_ton_kho,ctsp.gia_nhap,sp.trang_thai
        FROM chi_tiet_san_pham ctsp
        JOIN san_pham sp ON sp.id = ctsp.id_san_pham
        WHERE ctsp.ma_chi_tiet_san_pham = ?
    """;

    return XQuery.getSingleBean(chiTietSanPham.class, sql, maCTSP);
}

   
   public boolean truSoLuongTonKho(String maChiTietSP, int soLuongMua) {
    String sql = """
        UPDATE chi_tiet_san_pham
        SET so_luong_ton_kho = so_luong_ton_kho - ?
        WHERE ma_chi_tiet_san_pham = ? AND so_luong_ton_kho >= ?
    """;
    int rows = XJdbc.executeUpdate(sql, soLuongMua, maChiTietSP, soLuongMua);
    return rows > 0; // thành công nếu update được
}
   
   
   public boolean updateSoLuongTon(String maChiTietSP, int soLuongThemVao) {
    String sql = "UPDATE chi_tiet_san_pham SET so_luong_ton_kho = so_luong_ton_kho + ? WHERE ma_chi_tiet_san_pham = ?";
    try (Connection conn = XJdbc.getConnection(); 
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, soLuongThemVao);
        ps.setString(2, maChiTietSP);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
   
   
   public boolean congSoLuongTonKho(String maCTSP, int soLuong) {
    String sql = "UPDATE chi_tiet_san_pham SET so_luong_ton_kho = so_luong_ton_kho + ? WHERE ma_chi_tiet_san_pham = ?";
    try (Connection conn = XJdbc.getConnection(); 
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, soLuong);
        ps.setString(2, maCTSP);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
   
   
   
   
   public void capNhatSoLuongSauKhiBan(String maCTSP, int soLuongBan) {
    String sql = "UPDATE chi_tiet_san_pham SET so_luong = so_luong - ? WHERE ma_chi_tiet_san_pham = ?";
    XJdbc.executeUpdate(sql, soLuongBan, maCTSP);
}
}
