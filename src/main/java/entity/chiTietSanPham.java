/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;
import java.math.BigDecimal;
import lombok.*;
/**
 *
 * @author admin
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class chiTietSanPham {
        

    private int id_san_pham;
    private int id_vat_lieu;
    private int id_kich_thuoc;
    private int id_mau;
    private int id_loai_san_pham;
    private int id_thuong_hieu;
    private int id_co_ao;
    private int id_tay_ao;
    private int id_vai_ao;
    private String  ma_chi_tiet_san_pham;
    private int so_luong_ton_kho;
    private BigDecimal gia_nhap;
   private boolean trang_thai ;
   
    
   
   
  
    
   
    
    
    
    
    
    
    
}
