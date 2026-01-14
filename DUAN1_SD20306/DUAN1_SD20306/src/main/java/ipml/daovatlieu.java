/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_coao_tusinh;
import class_ma_TU_sinh.ma_vatlieu_tusinh;
import entity.chiTietSanPham;
import entity.coao;
import entity.vatlieu;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daovatlieu {
    
    String fill_all_vatlieu_sql = """
                               select * from vat_lieu
                               """;
    String fill_by_id_vatlieu = """
                                select * from vat_lieu where id = ?
                             """;
    
    public  List<vatlieu> fillAllvatlieu(){
    
    return XQuery.getBeanList(vatlieu.class, fill_all_vatlieu_sql);
    
    }
    
    public vatlieu fillByidvatlieu(int id){
    
    
    return  XQuery.getSingleBean(vatlieu.class, fill_by_id_vatlieu, id);
    }

      public vatlieu creatvatlieu(vatlieu vatlieu){
    
   // Tự sinh mã
        vatlieu.setMa_vat_lieu(ma_vatlieu_tusinh.generatevatlieu());

      
        String sqlInsertcoao = """
           INSERT INTO vat_lieu(ma_vat_lieu, ten_vat_lieu)
                                                VALUES (?, ?)
        """;
        Object[] Values = {
         vatlieu.getMa_vat_lieu(),
         vatlieu.getTen_vat_lieu()
        };
        XJdbc.executeUpdate(sqlInsertcoao, Values);

       
        return vatlieu;
    
    
    }
    
}
