/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import DuAn1.entity.NhanVien;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class ma_tusinh_nhanvien {
    public static String generatenhanvien() {
        int i = 1;
        while (true) {
            String ma = String.format("NV%05d", i);
            NhanVien nv = XQuery.getSingleBean(NhanVien.class,
                "SELECT * FROM nhan_vien WHERE ma_nhan_vien = ?", ma);
            if (nv == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
}
