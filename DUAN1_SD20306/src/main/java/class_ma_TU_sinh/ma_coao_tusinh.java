/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package class_ma_TU_sinh;

import entity.SanPham;
import entity.coao;
import util.XQuery;

/**
 *
 * @author admin
 */
public class ma_coao_tusinh {
     
    public static String generatecoao() {
        int i = 1;
        while (true) {
            String ma = String.format("CA%05d", i);
            coao sp = XQuery.getSingleBean(coao.class,
                "SELECT * FROM co_ao WHERE ma_co_ao = ?", ma);
            if (sp == null) {
                return ma; // Trả về mã chưa tồn tại
            }
            i++;
        }
    }
}
