/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_mausac_tusinh;
import entity.mausac;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daomausac {
    
    String fill_all_mausac_sql = """
        SELECT * FROM mau_sac
    """;
    String fill_by_id_mausac = """
        SELECT * FROM mau_sac WHERE id = ?
    """;
    String fill_by_ma_mausac = """
        SELECT * FROM mau_sac WHERE ma_mau_sac = ?
    """;
    
    public List<mausac> fillAllmausac() {
        return XQuery.getBeanList(mausac.class, fill_all_mausac_sql);
    }
    
    public mausac fillByidmausac(int id) {
        return XQuery.getSingleBean(mausac.class, fill_by_id_mausac, id);
    }

    // Tìm theo mã (tiện cho update/xóa)
    public mausac fillByMaMauSac(String ma) {
        return XQuery.getSingleBean(mausac.class, fill_by_ma_mausac, ma);
    }
    
    public mausac creatmausac(mausac mausac) {
        // Tự sinh mã
        mausac.setMa_mau_sac(ma_mausac_tusinh.generatemausac());

        String sqlInsert = """
            INSERT INTO mau_sac (ma_mau_sac, ten_mau)
            VALUES (?, ?)
        """;
        Object[] values = {
            mausac.getMa_mau_sac(),
            mausac.getTen_mau()
        };
        XJdbc.executeUpdate(sqlInsert, values);

        return mausac;
    }

    // ===== Cập nhật theo mã =====
    public void updateMauSacByMa(mausac ms) {
        String sqlUpdate = """
            UPDATE mau_sac
            SET ten_mau = ?
            WHERE ma_mau_sac = ?
        """;
        Object[] values = {
            ms.getTen_mau(),
            ms.getMa_mau_sac()
        };
        XJdbc.executeUpdate(sqlUpdate, values);
    }

    // ===== Xóa theo mã =====
    public void deleteByMa(String maMauSac) {
        String sqlDelete = """
            DELETE FROM mau_sac
            WHERE ma_mau_sac = ?
        """;
        XJdbc.executeUpdate(sqlDelete, maMauSac);
    }
}
