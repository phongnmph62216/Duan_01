/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entity.coao;
import entity.kichthuoc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class ma_kichthuoc_tusinh {
     public static String generatekichthuoc() {
        int i = 1;
        while (true) {
            String ma = String.format("KT%05d", i);
            kichthuoc sp = XQuery.getSingleBean(kichthuoc.class,
                "SELECT * FROM kich_thuoc WHERE ma_kich_thuoc = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
}
