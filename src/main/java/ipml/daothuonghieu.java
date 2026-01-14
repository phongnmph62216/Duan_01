/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_thuonghieu_tusinh;
import entity.thuonghieu;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daothuonghieu {
    
    String fill_all_thuonghieu_sql = """
        SELECT * FROM thuong_hieu
    """;
    String fill_by_id_thuonghieu = """
        SELECT * FROM thuong_hieu WHERE id = ?
    """;
    String fill_by_ma_thuonghieu = """
        SELECT * FROM thuong_hieu WHERE ma_thuong_hieu = ?
    """;
    
    public List<thuonghieu> fillAllthuonghieu() {
        return XQuery.getBeanList(thuonghieu.class, fill_all_thuonghieu_sql);
    }
    
    public thuonghieu fillByidthuonghieu(int id) {
        return XQuery.getSingleBean(thuonghieu.class, fill_by_id_thuonghieu, id);
    }

    // Tìm theo mã (phục vụ Update/Xóa theo mã)
    public thuonghieu fillByMaThuongHieu(String ma) {
        return XQuery.getSingleBean(thuonghieu.class, fill_by_ma_thuonghieu, ma);
    }
   
    public thuonghieu creatthuonghieu(thuonghieu thuonghieu) {
        // Tự sinh mã
        thuonghieu.setMa_thuong_hieu(ma_thuonghieu_tusinh.generatethuonghieu());

        String sqlInsert = """
            INSERT INTO thuong_hieu (ma_thuong_hieu, ten_thuong_hieu)
            VALUES (?, ?)
        """;
        Object[] values = {
            thuonghieu.getMa_thuong_hieu(),
            thuonghieu.getTen_thuong_hieu()
        };
        XJdbc.executeUpdate(sqlInsert, values);

        return thuonghieu;
    }
    
    // ===== Cập nhật theo mã =====
    public void updateThuongHieuByMa(thuonghieu th) {
        String sqlUpdate = """
            UPDATE thuong_hieu
            SET ten_thuong_hieu = ?
            WHERE ma_thuong_hieu = ?
        """;
        Object[] values = {
            th.getTen_thuong_hieu(),
            th.getMa_thuong_hieu()
        };
        XJdbc.executeUpdate(sqlUpdate, values);
    }

    // ===== Xóa theo mã =====
    public void deleteByMa(String maThuongHieu) {
        String sqlDelete = """
            DELETE FROM thuong_hieu
            WHERE ma_thuong_hieu = ?
        """;
        XJdbc.executeUpdate(sqlDelete, maThuongHieu);
    }
}
