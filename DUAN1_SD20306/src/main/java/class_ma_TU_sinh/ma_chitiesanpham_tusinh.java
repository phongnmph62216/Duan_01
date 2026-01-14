/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;


import entity.chiTietSanPham;
import util.XQuery;

/**
 *
 * @author admin
 */
public class ma_chitiesanpham_tusinh {
     public static String generateCTSP() {
        int i = 1;
        while (true) {
            String ma = String.format("CTSP%05d", i);
            chiTietSanPham sp = XQuery.getSingleBean(chiTietSanPham.class,
                "SELECT * FROM chi_tiet_san_pham WHERE ma_chi_tiet_san_pham = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
    
}
