/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entyti.phieu_giam_gia_entyti;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class ma_phieugiamgia_tusinh {
    public static String generatepgg() {
        int i = 1;
        while (true) {
            String ma = String.format("PGG%05d", i);
            phieu_giam_gia_entyti pgg = XQuery.getSingleBean(phieu_giam_gia_entyti.class,
                "SELECT * FROM phieu_giam_gia WHERE ma_phieu_giam_gia = ?", ma);
            if (pgg == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
}
