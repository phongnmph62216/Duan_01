/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entity.loaisanpham;
import entity.thuonghieu;
import util.XQuery;

/**
 *
 * @author admin
 */
public class ma_thuonghieu_tusinh {
     public static String generatethuonghieu() {
        int i = 1;
        while (true) {
            String ma = String.format("TH%05d", i);
            thuonghieu sp = XQuery.getSingleBean(thuonghieu.class,
                "SELECT * FROM thuong_hieu WHERE ma_thuong_hieu = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
    
}
