/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipml;

import class_ma_TU_sinh.ma_sanpham_tusinh;
import entity.SanPham;
import java.util.List;
import ui.BANG_SAN_PHAM;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author admin
 */
public class daoSanPham {
    
    
    String fill_all_sp_sql = """
            select * from san_pham
                               
                          """;
    String fill_by_id_sp ="""
                               select * from san_pham where id = ?
                             """;
    
     String sqlUpdateSP = """
                         UPDATE [dbo].[san_pham]
                              SET  ten_san_pham=?
                            WHERE ma_san_pham=?
                          
                          """;
     
     String sqlxoaSP = """
                       DELETE FROM san_pham  where ma_san_pham = ?
                          
                          """;
  
    
    public  List<SanPham> fillallsp (){
    
    
    return XQuery.getBeanList(SanPham.class, fill_all_sp_sql);
  
  
    
    }
    
    public SanPham fillByidSp (int id){
    
    return XQuery.getSingleBean(SanPham.class, fill_by_id_sp, id);
    }
    
    
   public SanPham creatSP(SanPham sanpham) {
    sanpham.setMa_san_pham(ma_sanpham_tusinh.generatesp());

    String sql = """
      INSERT INTO [dbo].[san_pham]
                           (
                           [ma_san_pham]
                           ,[ten_san_pham]
                           ,[so_luong]
                           ,[trang_thai])
                     VALUES
                           (?,?,?,?)
    """;
    Object[] values = {
        sanpham.getMa_san_pham(),
        sanpham.getTen_san_pham(),
        sanpham.getSo_luong(),
        sanpham.isTrang_thai()
    };
    
       XJdbc.executeUpdate(sql, values);
    
    return sanpham;
}


     public SanPham  updateSP(SanPham sanpham){
    
    

      
       
        Object[] spValues = {
            sanpham.getTen_san_pham(),
            sanpham.getMa_san_pham(),
        };
        XJdbc.executeUpdate(sqlUpdateSP, spValues);

      

        return sanpham;
    
    }
    
     
     
       public SanPham  xoaSP(SanPham sanpham){
    
    

      
       
        Object[] spValues = {
          
            sanpham.getMa_san_pham(),
        };
        XJdbc.executeUpdate(sqlxoaSP, spValues);

      

        return sanpham;
    
    }
       
     
    
}
