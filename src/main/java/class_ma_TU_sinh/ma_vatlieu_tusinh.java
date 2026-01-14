/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entity.loaisanpham;
import entity.vatlieu;
import util.XQuery;

/**
 *
 * @author admin
 */
public class ma_vatlieu_tusinh {
    public static String generatevatlieu() {
        int i = 1;
        while (true) {
            String ma = String.format("VL%05d", i);
            vatlieu sp = XQuery.getSingleBean(vatlieu.class,
                "SELECT * FROM vat_lieu WHERE ma_vat_lieu = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
    
}
