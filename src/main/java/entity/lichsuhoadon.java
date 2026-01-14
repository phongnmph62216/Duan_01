/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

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
public class lichsuhoadon {
     private int id_hoa_don;
      private String ma_nhan_vien;
    private Date ngay_tao;
    private Date ngay_sua;
    private String mo_ta_hoa_don;
}
