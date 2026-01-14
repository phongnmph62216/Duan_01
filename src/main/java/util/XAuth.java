/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import DuAn1.entity.NhanVien;


/**
 *
 * @author PC
 */
public class XAuth {
 
       public static NhanVien user = NhanVien.builder() 
            .ten_dang_nhap("user1@gmail.com") 
            .mat_khau("123") 
            .trang_thai(true) 
            .Chuc_vu(true) 
            .ho_va_ten("Nguyễn Văn Tèo") 
            .anh("trump.png") 
            .build(); 
       
       
       
       
       
       public static void clear() {
        user = null;
    }

    public static boolean isLogin() {
        return user != null;
    }
}
