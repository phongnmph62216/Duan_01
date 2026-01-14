/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_coao_tusinh;
import class_ma_TU_sinh.ma_sanpham_tusinh;
import entity.SanPham;
import entity.chiTietSanPham;
import entity.coao;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daocoao {
    
    String fill_all_coao_sql = """
                               select * from co_ao
                               """;
    String fill_by_id_coao = """
                             select * from co_ao where id = ?
                             """;
    
    public  List<coao> fillAllcoao(){
    
    return XQuery.getBeanList(coao.class, fill_all_coao_sql);
    
    }
    
    public coao fillByidcoao(int id){
    
    
    return  XQuery.getSingleBean(coao.class, fill_by_id_coao, id);
    }
    
       public coao creatcoao(coao coao){
    
   // Tự sinh mã
        coao.setMa_co_ao(ma_coao_tusinh.generatecoao());

      
        String sqlInsertcoao = """
            INSERT INTO co_ao(ma_co_ao, co_ao)
                        VALUES (?, ?)
        """;
        Object[] Values = {
           coao.getMa_co_ao(),
           coao.getCo_ao()
        };
        XJdbc.executeUpdate(sqlInsertcoao, Values);

       
        return coao;
    
    
    }

    
}
