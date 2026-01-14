/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entity.loaisanpham;
import entity.vaiao;
import util.XQuery;

/**
 *
 * @author admin
 */
public class ma_vaiao_tusinh {
      public static String generatevaiao() {
        int i = 1;
        while (true) {
            String ma = String.format("VA%05d", i);
            vaiao sp = XQuery.getSingleBean(vaiao.class,
                "SELECT * FROM vai_ao WHERE ma_vai_ao = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
    
}
