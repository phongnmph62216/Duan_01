package ipml;

import class_ma_TU_sinh.ma_kichthuoc_tusinh;
import entity.kichthuoc;
import java.util.List;
import util.XJdbc;
import util.XQuery;

public class daokichthuoc {

    String fill_all_kichthuoc_sql = """
        SELECT * FROM kich_thuoc
    """;
    String fill_by_id_kichthuoc = """
        SELECT * FROM kich_thuoc WHERE id = ?
    """;
    String fill_by_ma_kichthuoc = """
        SELECT * FROM kich_thuoc WHERE ma_kich_thuoc = ?
    """;

    public List<kichthuoc> fillAllkichthuoc() {
        return XQuery.getBeanList(kichthuoc.class, fill_all_kichthuoc_sql);
    }

    public kichthuoc fillByidkichthuoc(int id) {
        return XQuery.getSingleBean(kichthuoc.class, fill_by_id_kichthuoc, id);
    }

    public kichthuoc fillByMaKichThuoc(String ma) {
        return XQuery.getSingleBean(kichthuoc.class, fill_by_ma_kichthuoc, ma);
    }

    public kichthuoc creatkichthuoc(kichthuoc kichthuoc) {
        // Tự sinh mã
        kichthuoc.setMa_kich_thuoc(ma_kichthuoc_tusinh.generatekichthuoc());

        String sqlInsertkichthuoc = """
            INSERT INTO kich_thuoc(ma_kich_thuoc, kich_thuoc)
            VALUES (?, ?)
        """;
        Object[] Values = {
            kichthuoc.getMa_kich_thuoc(),
            kichthuoc.getKich_thuoc()
        };
        XJdbc.executeUpdate(sqlInsertkichthuoc, Values);

        return kichthuoc;
    }

    // Cập nhật theo mã
    public void updateKichThuocByMa(kichthuoc kichthuoc) {
        String sqlUpdate = """
            UPDATE kich_thuoc
            SET kich_thuoc = ?
            WHERE ma_kich_thuoc = ?
        """;
        Object[] values = {
            kichthuoc.getKich_thuoc(),
            kichthuoc.getMa_kich_thuoc()
        };
        XJdbc.executeUpdate(sqlUpdate, values);
    }

    // Xóa theo mã
    public void deleteByMa(String maKichThuoc) {
        String sqlDelete = """
            DELETE FROM kich_thuoc
            WHERE ma_kich_thuoc = ?
        """;
        XJdbc.executeUpdate(sqlDelete, maKichThuoc);
    }
}
