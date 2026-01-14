/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.math.BigDecimal;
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
public class hoadonchitiet {
    private int id_hoa_don;
    private String ma_chi_tiet_san_pham;
    private String ten_san_pham;
    private int id_mau;
    private int id_vat_lieu;
    private int id_thuong_hieu;
    private int so_luong;
    private BigDecimal don_gia;
    private BigDecimal thanh_tien;
    
}
