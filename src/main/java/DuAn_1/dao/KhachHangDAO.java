/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DuAn_1.dao;

import DuAn1.entity.KhachHang;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface KhachHangDAO {
    KhachHang create(KhachHang kh);

    void update(KhachHang kh);

    void deleteByMaKH(KhachHang kh);

    KhachHang findById(int id);

    List<KhachHang> findAll();

    List<KhachHang> findByTen(String ten);
    List<KhachHang> findAllNewestFirst(); // Mới nhất lên đầu
    List<KhachHang> findAllNaturalOrder();
}
