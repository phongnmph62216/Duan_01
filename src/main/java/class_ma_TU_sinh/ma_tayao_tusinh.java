/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entity.loaisanpham;
import entity.tayao;
import util.XQuery;

/**
 *
 * @author admin
 */
public class ma_tayao_tusinh {
     public static String generatetayao() {
        int i = 1;
        while (true) {
            String ma = String.format("TA%05d", i);
            tayao sp = XQuery.getSingleBean(tayao.class,
                "SELECT * FROM tay_ao WHERE ma_tay_ao = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
    
}
