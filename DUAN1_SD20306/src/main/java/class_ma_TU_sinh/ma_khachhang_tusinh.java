/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import DuAn1.entity.KhachHang;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class ma_khachhang_tusinh {
     public static String generatekhachhang() {
        int i = 1;
        while (true) {
            String ma = String.format("KH%05d", i);
            KhachHang sp = XQuery.getSingleBean(KhachHang.class,
                "SELECT * FROM khach_hang WHERE ma_khach_hang = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
}
