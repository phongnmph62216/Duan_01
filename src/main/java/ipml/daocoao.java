/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_coao_tusinh;
import entity.coao;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daocoao {
    
    String fill_all_coao_sql = """
        SELECT * FROM co_ao
    """;
    String fill_by_id_coao = """
        SELECT * FROM co_ao WHERE id = ?
    """;
    String fill_by_ma_coao = """
        SELECT * FROM co_ao WHERE ma_co_ao = ?
    """;
    
    public List<coao> fillAllcoao() {
        return XQuery.getBeanList(coao.class, fill_all_coao_sql);
    }
    
    public coao fillByidcoao(int id) {
        return XQuery.getSingleBean(coao.class, fill_by_id_coao, id);
    }

    // Tìm theo mã (tiện cho Update/Xóa theo mã)
    public coao fillByMaCoAo(String ma) {
        return XQuery.getSingleBean(coao.class, fill_by_ma_coao, ma);
    }
    
    public coao creatcoao(coao coao) {
        // Tự sinh mã
        coao.setMa_co_ao(ma_coao_tusinh.generatecoao());

        String sqlInsertcoao = """
            INSERT INTO co_ao(ma_co_ao, co_ao)
            VALUES (?, ?)
        """;
        Object[] Values = {
            coao.getMa_co_ao(),
            coao.getCo_ao()
        };
        XJdbc.executeUpdate(sqlInsertcoao, Values);

        return coao;
    }

    // ===== Cập nhật theo mã =====
    public void updateCoAoByMa(coao coao) {
        String sqlUpdate = """
            UPDATE co_ao
            SET co_ao = ?
            WHERE ma_co_ao = ?
        """;
        Object[] values = {
            coao.getCo_ao(),
            coao.getMa_co_ao()
        };
        XJdbc.executeUpdate(sqlUpdate, values);
    }

    // ===== Xóa theo mã =====
    public void deleteByMa(String maCoAo) {
        String sqlDelete = """
            DELETE FROM co_ao
            WHERE ma_co_ao = ?
        """;
        XJdbc.executeUpdate(sqlDelete, maCoAo);
    }
}
