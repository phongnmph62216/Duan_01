/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entyti;


import java.math.BigDecimal;
import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author ADMIN
 */
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class phieu_giam_gia_entyti {
    private String ma_phieu_giam_gia;
    private String ten_phieu_giam_gia;
    private Date ngay_bat_dau;
    private Date ngay_ket_thuc;
    private boolean loai_giam_gia;
    private BigDecimal gia_giam;
    private BigDecimal dieu_kien_giam;
    private int so_lan;
    private String trang_thai;
}
