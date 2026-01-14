/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_coao_tusinh;
import class_ma_TU_sinh.ma_tayao_tusinh;
import entity.chiTietSanPham;
import entity.coao;
import entity.tayao;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daotayao {
     String fill_all_tayao_sql = """
                               select * from tay_ao
                               """;
    String fill_by_id_tayao = """
                             select * from tay_ao where id = ?
                             """;
    
    public  List<tayao> fillAlltayao(){
    
    return XQuery.getBeanList(tayao.class, fill_all_tayao_sql);
    
    }
    
    public tayao fillByidtayao(int id){
    
    
    return  XQuery.getSingleBean(tayao.class, fill_by_id_tayao, id);
    }
    
    
       public tayao creattayao(tayao tayao){
    
   // Tự sinh mã
        tayao.setMa_tay_ao(ma_tayao_tusinh.generatetayao());

      
        String sqlInsertcoao = """
            INSERT INTO tay_ao(ma_tay_ao, tay_ao)
                                                VALUES (?, ?)
        """;
        Object[] Values = {
           tayao.getMa_tay_ao(),
            tayao.getTay_ao()
           
        };
        XJdbc.executeUpdate(sqlInsertcoao, Values);

       
        return tayao;
    
    
    }
    
}
