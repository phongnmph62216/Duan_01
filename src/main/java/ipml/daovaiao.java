/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_vaiao_tusinh;
import entity.vaiao;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daovaiao {
    
    String fill_all_vaiao_sql = """
        SELECT * FROM vai_ao
    """;
    String fill_by_id_vaiao = """
        SELECT * FROM vai_ao WHERE id = ?
    """;
    String fill_by_ma_vaiao = """
        SELECT * FROM vai_ao WHERE ma_vai_ao = ?
    """;
    
    public List<vaiao> fillAllvaiao() {
        return XQuery.getBeanList(vaiao.class, fill_all_vaiao_sql);
    }
    
    public vaiao fillByidvaiao(int id) {
        return XQuery.getSingleBean(vaiao.class, fill_by_id_vaiao, id);
    }

    // Tìm theo mã (phục vụ Update/Xóa theo mã)
    public vaiao fillByMaVaiAo(String ma) {
        return XQuery.getSingleBean(vaiao.class, fill_by_ma_vaiao, ma);
    }

    public vaiao creatvaiao(vaiao vaiao) {
        // Tự sinh mã
        vaiao.setMa_vai_ao(ma_vaiao_tusinh.generatevaiao());

        String sqlInsert = """
            INSERT INTO vai_ao (ma_vai_ao, vai_ao)
            VALUES (?, ?)
        """;
        Object[] values = {
            vaiao.getMa_vai_ao(),
            vaiao.getVai_ao()
        };
        XJdbc.executeUpdate(sqlInsert, values);

        return vaiao;
    }

    // ===== Cập nhật theo mã =====
    public void updateVaiAoByMa(vaiao v) {
        String sqlUpdate = """
            UPDATE vai_ao
            SET vai_ao = ?
            WHERE ma_vai_ao = ?
        """;
        Object[] values = {
            v.getVai_ao(),
            v.getMa_vai_ao()
        };
        XJdbc.executeUpdate(sqlUpdate, values);
    }

    // ===== Xóa theo mã =====
    public void deleteByMa(String maVaiAo) {
        String sqlDelete = """
            DELETE FROM vai_ao
            WHERE ma_vai_ao = ?
        """;
        XJdbc.executeUpdate(sqlDelete, maVaiAo);
    }
}
