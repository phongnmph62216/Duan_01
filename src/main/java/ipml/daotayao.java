/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_tayao_tusinh;
import entity.tayao;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daotayao {
    String fill_all_tayao_sql = """
        SELECT * FROM tay_ao
    """;
    String fill_by_id_tayao = """
        SELECT * FROM tay_ao WHERE id = ?
    """;
    String fill_by_ma_tayao = """
        SELECT * FROM tay_ao WHERE ma_tay_ao = ?
    """;

    public List<tayao> fillAlltayao() {
        return XQuery.getBeanList(tayao.class, fill_all_tayao_sql);
    }

    public tayao fillByidtayao(int id) {
        return XQuery.getSingleBean(tayao.class, fill_by_id_tayao, id);
    }

    // Tìm theo mã (phục vụ Update/Xóa theo mã)
    public tayao fillByMaTayAo(String ma) {
        return XQuery.getSingleBean(tayao.class, fill_by_ma_tayao, ma);
    }

    public tayao creattayao(tayao tayao) {
        // Tự sinh mã
        tayao.setMa_tay_ao(ma_tayao_tusinh.generatetayao());

        String sqlInsert = """
            INSERT INTO tay_ao (ma_tay_ao, tay_ao)
            VALUES (?, ?)
        """;
        Object[] values = {
            tayao.getMa_tay_ao(),
            tayao.getTay_ao()
        };
        XJdbc.executeUpdate(sqlInsert, values);

        return tayao;
    }

    // ===== Cập nhật theo mã =====
    public void updateTayAoByMa(tayao ta) {
        String sqlUpdate = """
            UPDATE tay_ao
            SET tay_ao = ?
            WHERE ma_tay_ao = ?
        """;
        Object[] values = {
            ta.getTay_ao(),
            ta.getMa_tay_ao()
        };
        XJdbc.executeUpdate(sqlUpdate, values);
    }

    // ===== Xóa theo mã =====
    public void deleteByMa(String maTayAo) {
        String sqlDelete = """
            DELETE FROM tay_ao
            WHERE ma_tay_ao = ?
        """;
        XJdbc.executeUpdate(sqlDelete, maTayAo);
    }
}
