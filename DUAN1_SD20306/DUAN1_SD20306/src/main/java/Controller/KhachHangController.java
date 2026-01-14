/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controller;


import DuAn1.entity.KhachHang;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface KhachHangController {
    void create(KhachHang kh);

    void update(KhachHang kh);

    void deleteById(int id);

    KhachHang findById(int id);

    List<KhachHang> findAll();

    List<KhachHang> findByTen(String ten);
}
