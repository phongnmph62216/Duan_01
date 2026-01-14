/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controller;

import DuAn1.entity.NhanVien;
import java.util.List;
import javax.swing.JTable;

/**
 *
 * @author Admin
 */
public interface NhanVienController {
    List<NhanVien> getAll();

    void loadDataToTable(JTable table);

    boolean addNhanVien(NhanVien nv);

    boolean updateNhanVien(NhanVien nv);

    boolean deleteNhanVien(String maNV);

    void searchNhanVien(String keyword, JTable table);

    NhanVien getByMaNV(String maNV);
}
