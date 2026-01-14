/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entity.SanPham;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class ma_sanpham_tusinh {
    
    public static String generatesp() {
        int i = 1;
        while (true) {
            String ma = String.format("SP%05d", i);
            SanPham sp = XQuery.getSingleBean(SanPham.class,
                "SELECT * FROM san_pham WHERE ma_san_pham = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
    
}
