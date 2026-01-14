/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_loaisanpham_tusinh;
import entity.loaisanpham;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daoloaisanpham {
    
    String fill_all_loaiSP_sql = """
        SELECT * FROM loai_san_pham
    """;
    String fill_by_id_loaiSP = """
        SELECT * FROM loai_san_pham WHERE id = ?
    """;
    String fill_by_ma_loaiSP = """
        SELECT * FROM loai_san_pham WHERE ma_loai_san_pham = ?
    """;
    
    public List<loaisanpham> fillAllloaiSP() {
        return XQuery.getBeanList(loaisanpham.class, fill_all_loaiSP_sql);
    }
    
    public loaisanpham fillByidLoaiSP(int id) {
        return XQuery.getSingleBean(loaisanpham.class, fill_by_id_loaiSP, id);
    }

    // Tìm theo mã (dùng cho update/xóa)
    public loaisanpham fillByMaLoaiSP(String ma) {
        return XQuery.getSingleBean(loaisanpham.class, fill_by_ma_loaiSP, ma);
    }
    
    public loaisanpham creatloaisanpham(loaisanpham loaisanpham) {
        // Tự sinh mã
        loaisanpham.setMa_loai_san_pham(ma_loaisanpham_tusinh.generateloaisanpham());

        String sqlInsert = """
            INSERT INTO loai_san_pham (ma_loai_san_pham, ten_loai_san_pham)
            VALUES (?, ?)
        """;
        Object[] values = {
            loaisanpham.getMa_loai_san_pham(),
            loaisanpham.getTen_loai_san_pham()
        };
        XJdbc.executeUpdate(sqlInsert, values);

        return loaisanpham;
    }

    // ===== Cập nhật theo mã =====
    public void updateLoaiSPByMa(loaisanpham loai) {
        String sqlUpdate = """
            UPDATE loai_san_pham
            SET ten_loai_san_pham = ?
            WHERE ma_loai_san_pham = ?
        """;
        Object[] values = {
            loai.getTen_loai_san_pham(),
            loai.getMa_loai_san_pham()
        };
        XJdbc.executeUpdate(sqlUpdate, values);
    }

    // ===== Xóa theo mã =====
    public void deleteByMa(String maLoaiSP) {
        String sqlDelete = """
            DELETE FROM loai_san_pham
            WHERE ma_loai_san_pham = ?
        """;
        XJdbc.executeUpdate(sqlDelete, maLoaiSP);
    }
}
