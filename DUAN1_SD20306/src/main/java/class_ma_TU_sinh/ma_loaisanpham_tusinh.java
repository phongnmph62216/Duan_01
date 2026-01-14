/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entity.kichthuoc;
import entity.loaisanpham;
import util.XQuery;

/**
 *
 * @author admin
 */
public class ma_loaisanpham_tusinh {
     public static String generateloaisanpham() {
        int i = 1;
        while (true) {
            String ma = String.format("LSP%05d", i);
            loaisanpham sp = XQuery.getSingleBean(loaisanpham.class,
                "SELECT * FROM loai_san_pham WHERE ma_loai_san_pham = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
    
    
}
