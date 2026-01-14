/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entity.chiTietSanPham;
import entity.hoadon;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class matusinh_hoadon {
     public static String generatehoadon() {
        int i = 1;
        while (true) {
            String ma = String.format("HD%05d", i);
            hoadon sp = XQuery.getSingleBean(hoadon.class,
                "SELECT * FROM hoa_don WHERE ma_hoa_don = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
}
