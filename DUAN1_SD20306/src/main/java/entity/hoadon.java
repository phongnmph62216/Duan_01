/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.math.BigDecimal;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 *
 * @author Admin
 */
@ AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class hoadon {
    
   private String ma_hoa_don;
    private int id_nhan_vien;  
    private String ten_nguoi_nhan;
    private String so_dien_thoai; 
    private Date ngay_tao;
    private Date ngay_nhan_hang;
    private BigDecimal thanh_tien;
    private String phuong_thuc;
    private String trang_thai_don_hang;


   
    
   
 
}
