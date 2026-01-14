/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_coao_tusinh;
import class_ma_TU_sinh.ma_thuonghieu_tusinh;
import entity.chiTietSanPham;
import entity.coao;
import entity.thuonghieu;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daothuonghieu {
    
     String fill_all_thuonghieu_sql = """
                               select * from thuong_hieu
                               """;
    String fill_by_id_thuonghieu = """
                             select * from thuong_hieu where id = ?
                             """;
    
    public  List<thuonghieu> fillAllthuonghieu(){
    
    return XQuery.getBeanList(thuonghieu.class, fill_all_thuonghieu_sql);
    
    }
    
    public thuonghieu fillByidthuonghieu(int id){
    
    
    return  XQuery.getSingleBean(thuonghieu.class, fill_by_id_thuonghieu, id);
    }
   
    
       public thuonghieu creatthuonghieu(thuonghieu thuonghieu){
    
   // Tự sinh mã
        thuonghieu.setMa_thuong_hieu(ma_thuonghieu_tusinh.generatethuonghieu());

      
        String sqlInsertcoao = """
            INSERT INTO thuong_hieu(ma_thuong_hieu, ten_thuong_hieu)
                                                VALUES (?, ?)
        """;
        Object[] Values = {
           thuonghieu.getMa_thuong_hieu(),
            thuonghieu.getTen_thuong_hieu()
        };
        XJdbc.executeUpdate(sqlInsertcoao, Values);

       
        return thuonghieu;
    
    
    }
    
    
}
