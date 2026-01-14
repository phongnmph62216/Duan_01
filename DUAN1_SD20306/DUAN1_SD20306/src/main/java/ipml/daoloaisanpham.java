/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_coao_tusinh;
import class_ma_TU_sinh.ma_kichthuoc_tusinh;
import class_ma_TU_sinh.ma_loaisanpham_tusinh;
import entity.chiTietSanPham;
import entity.coao;
import entity.kichthuoc;
import entity.loaisanpham;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daoloaisanpham {
    
     String fill_all_loaiSP_sql = """
                               select * from loai_san_pham
                               """;
    String fill_by_id_loaiSP = """
                             select * from loai_san_pham where id = ?
                             """;
    
    public  List<loaisanpham> fillAllloaiSP(){
    
    return XQuery.getBeanList(loaisanpham.class, fill_all_loaiSP_sql);
    
    }
    
    public loaisanpham fillByidLoaiSP(int id){
    
    
    return  XQuery.getSingleBean(loaisanpham.class, fill_by_id_loaiSP, id);
    }
    
    
      public loaisanpham creatloaisanpham(loaisanpham loaisanpham){
    
   // Tự sinh mã
        loaisanpham.setMa_loai_san_pham(ma_loaisanpham_tusinh.generateloaisanpham());

      
        String sqlInsertcoao = """
             INSERT INTO loai_san_pham(ma_loai_san_pham, ten_loai_san_pham)
                                                VALUES (?, ?)
        """;
        Object[] Values = {
          loaisanpham.getMa_loai_san_pham(),
          loaisanpham.getTen_loai_san_pham()
        };
        XJdbc.executeUpdate(sqlInsertcoao, Values);

       
        return loaisanpham;
    
    
    }
}
