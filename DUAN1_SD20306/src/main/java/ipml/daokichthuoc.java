/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_coao_tusinh;
import class_ma_TU_sinh.ma_kichthuoc_tusinh;
import entity.chiTietSanPham;
import entity.coao;
import entity.kichthuoc;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daokichthuoc {
    
    String fill_all_kichthuoc_sql = """
                               select * from kich_thuoc
                               """;
    String fill_by_id_kichthuoc = """
                             select * from kich_thuoc where id = ?
                             """;
    
    public  List<kichthuoc> fillAllkichthuoc(){
    
    return XQuery.getBeanList(kichthuoc.class, fill_all_kichthuoc_sql);
    
    }
    
    public kichthuoc fillByidkichthuoc(int id){
    
    
    return  XQuery.getSingleBean(kichthuoc.class, fill_by_id_kichthuoc, id);
    }

       public kichthuoc creatkichthuoc(kichthuoc kichthuoc){
    
   // Tự sinh mã
        kichthuoc.setMa_kich_thuoc(ma_kichthuoc_tusinh.generatekichthuoc());

      
        String sqlInsertkichthuoc = """
           INSERT INTO kich_thuoc(ma_kich_thuoc, kich_thuoc)
                                                VALUES (?, ?)
        """;
        Object[] Values = {
           kichthuoc.getMa_kich_thuoc(),
           kichthuoc.getKich_thuoc()
        };
        XJdbc.executeUpdate(sqlInsertkichthuoc, Values);

       
        return kichthuoc;
    
    
    }
}
