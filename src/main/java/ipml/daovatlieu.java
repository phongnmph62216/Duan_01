/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_vatlieu_tusinh;
import entity.vatlieu;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daovatlieu {
    
    String fill_all_vatlieu_sql = """
        SELECT * FROM vat_lieu
    """;
    String fill_by_id_vatlieu = """
        SELECT * FROM vat_lieu WHERE id = ?
    """;
    String fill_by_ma_vatlieu = """
        SELECT * FROM vat_lieu WHERE ma_vat_lieu = ?
    """;
    
    public List<vatlieu> fillAllvatlieu() {
        return XQuery.getBeanList(vatlieu.class, fill_all_vatlieu_sql);
    }
    
    public vatlieu fillByidvatlieu(int id) {
        return XQuery.getSingleBean(vatlieu.class, fill_by_id_vatlieu, id);
    }

    // Tìm theo mã (dùng cho update/xóa)
    public vatlieu fillByMaVatLieu(String ma) {
        return XQuery.getSingleBean(vatlieu.class, fill_by_ma_vatlieu, ma);
    }

    public vatlieu creatvatlieu(vatlieu vatlieu) {
        // Tự sinh mã
        vatlieu.setMa_vat_lieu(ma_vatlieu_tusinh.generatevatlieu());

        String sqlInsert = """
            INSERT INTO vat_lieu (ma_vat_lieu, ten_vat_lieu)
            VALUES (?, ?)
        """;
        Object[] values = {
            vatlieu.getMa_vat_lieu(),
            vatlieu.getTen_vat_lieu()
        };
        XJdbc.executeUpdate(sqlInsert, values);

        return vatlieu;
    }
    
    // ===== Cập nhật theo mã =====
    public void updateVatLieuByMa(vatlieu vl) {
        String sqlUpdate = """
            UPDATE vat_lieu
            SET ten_vat_lieu = ?
            WHERE ma_vat_lieu = ?
        """;
        Object[] values = {
            vl.getTen_vat_lieu(),
            vl.getMa_vat_lieu()
        };
        XJdbc.executeUpdate(sqlUpdate, values);
    }

    // ===== Xóa theo mã =====
    public void deleteByMa(String maVatLieu) {
        String sqlDelete = """
            DELETE FROM vat_lieu
            WHERE ma_vat_lieu = ?
        """;
        XJdbc.executeUpdate(sqlDelete, maVatLieu);
    }
}
