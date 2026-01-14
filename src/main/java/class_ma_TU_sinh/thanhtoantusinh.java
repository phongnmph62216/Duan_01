/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entity.thanhtoan;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class thanhtoantusinh{
      public static String generatethanhtoan() {
        int i = 1;
        while (true) {
            String ma = String.format("TT%05d", i);
            thanhtoan sp = XQuery.getSingleBean(thanhtoan.class,
                "SELECT * FROM thanh_toan WHERE ma_thanh_toan = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
}
