/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DuAn1.dao.impl;

import DuAn1.entity.GiaoDich;
import DuAn_1.dao.GiaoDichDAO;
import DuAn_1.dao.KhachHangDAO;
import java.util.List;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class GiaoDichDAOImpl implements GiaoDichDAO {

    String SELECT_ALL = """
    select khach_hang.id, khach_hang.ho_va_ten, hoa_don.ma_hoa_don, khach_hang.dia_chi, khach_hang.ngay_tao, hoa_don.thanh_tien, hoa_don.trang_thai_don_hang from khach_hang join hoa_don on khach_hang.id = hoa_don.id
""";

    String SELECT_BY_ID = SELECT_ALL + " WHERE khach_hang.id = ?";

    String SELECT_BY_TEN = SELECT_ALL + " WHERE khach_hang.ho_va_ten LIKE ?";

    @Override
    public List<GiaoDich> findAll() {
        return XQuery.getBeanList(GiaoDich.class, SELECT_ALL);
    }

    @Override
    public List<GiaoDich> findById(int id) {
        return XQuery.getBeanList(GiaoDich.class, SELECT_BY_ID, id);
    }

    @Override
    public List<GiaoDich> findByTen(String ten) {
        return XQuery.getBeanList(GiaoDich.class, SELECT_BY_TEN, "%" + ten + "%");
    }

}
