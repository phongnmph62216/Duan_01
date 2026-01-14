/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entity.loaisanpham;
import entity.mausac;
import util.XQuery;

/**
 *
 * @author admin
 */
public class ma_mausac_tusinh {
     public static String generatemausac() {
        int i = 1;
        while (true) {
            String ma = String.format("MS%05d", i);
            mausac sp = XQuery.getSingleBean(mausac.class,
                "SELECT * FROM mau_sac WHERE ma_mau_sac = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
}
