/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_coao_tusinh;
import class_ma_TU_sinh.ma_vaiao_tusinh;
import entity.chiTietSanPham;
import entity.coao;
import entity.vaiao;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daovaiao {
    
    String fill_all_vaiao_sql = """
                               select * from vai_ao
                               """;
    String fill_by_id_vaiao = """
                             select * from vai_ao where id = ?
                             """;
    
    public  List<vaiao> fillAllvaiao(){
    
    return XQuery.getBeanList(vaiao.class, fill_all_vaiao_sql);
    
    }
    
    public vaiao fillByidvaiao(int id){
    
    
    return  XQuery.getSingleBean(vaiao.class, fill_by_id_vaiao, id);
    }

    
    
       public vaiao creatvaiao(vaiao vaiao){
    
   // Tự sinh mã
        vaiao.setMa_vai_ao(ma_vaiao_tusinh.generatevaiao());

      
        String sqlInsertcoao = """
            INSERT INTO vai_ao(ma_vai_ao, vai_ao)
                                                VALUES (?, ?)
        """;
        Object[] Values = {
          vaiao.getMa_vai_ao(),
          vaiao.getVai_ao()
        };
        XJdbc.executeUpdate(sqlInsertcoao, Values);

       
        return vaiao;
    
    
    }
    
}
