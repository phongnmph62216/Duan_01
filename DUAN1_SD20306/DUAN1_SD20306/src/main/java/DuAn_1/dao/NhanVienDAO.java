/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DuAn_1.dao;

import DuAn1.entity.NhanVien;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface NhanVienDAO {
    NhanVien create(NhanVien nv);

    void update(NhanVien nv);

    void deleteByMaNhanVien(String ma);

    NhanVien findById(String ma);

    List<NhanVien> findAll();

    List<NhanVien> findByTen(String keywork);

    NhanVien findByMaNhanVien(String ma);
     NhanVien findByUsernameAndPassword(String username, String password);
    public String layMatKhauTheoMa(String maNV);
    NhanVien findByUsername(String username);
NhanVien findByEmail(String email);
}
