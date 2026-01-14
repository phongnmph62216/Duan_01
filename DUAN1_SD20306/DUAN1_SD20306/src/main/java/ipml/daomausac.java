/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_coao_tusinh;
import class_ma_TU_sinh.ma_mausac_tusinh;
import entity.chiTietSanPham;
import entity.coao;
import entity.mausac;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daomausac {
    
     String fill_all_mausac_sql = """
                               select * from mau_sac
                               """;
    String fill_by_id_mausac = """
                             select * from mau_sac where id = ?
                             """;
    
    public  List<mausac> fillAllmausac(){
    
    return XQuery.getBeanList(mausac.class, fill_all_mausac_sql);
    
    }
    
    public mausac fillByidmausac(int id){
    
    
    return  XQuery.getSingleBean(mausac.class, fill_by_id_mausac, id);
    }
    
    
    
     public mausac creatmausac(mausac mausac){
    
   // Tự sinh mã
        mausac.setMa_mau_sac(ma_mausac_tusinh.generatemausac());

      
        String sqlInsertcoao = """
             INSERT INTO mau_sac(ma_mau_sac, ten_mau)
                                                VALUES (?, ?)
        """;
        Object[] Values = {
          mausac.getMa_mau_sac(),
           mausac.getTen_mau()
        };
        XJdbc.executeUpdate(sqlInsertcoao, Values);

       
        return mausac;
    
    
    }
    
}
