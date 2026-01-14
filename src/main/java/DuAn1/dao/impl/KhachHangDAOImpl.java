/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DuAn1.dao.impl;

import class_ma_TU_sinh.ma_khachhang_tusinh;
import DuAn1.entity.KhachHang;
import DuAn_1.dao.KhachHangDAO;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author Admin
 */
public class KhachHangDAOImpl implements KhachHangDAO{
    String INSERT = "INSERT INTO khach_hang (ma_khach_hang, ho_va_ten, so_dien_thoai, email, gioi_tinh, dia_chi, ngay_tao, nguoi_tao) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    String UPDATE = "UPDATE khach_hang SET ho_va_ten=?, so_dien_thoai=?, email=?, gioi_tinh=?, dia_chi=?, ngay_sua=?, nguoi_sua=? WHERE ma_khach_hang=?";
    String DELETE = " UPDATE khach_hang SET trang_thai =0 WHERE ma_khach_hang=? ";
    String SELECT_ALL = "SELECT * FROM khach_hang where trang_thai =1";
    String SELECT_BY_ID = "SELECT * FROM khach_hang WHERE id=?";
    String SELECT_BY_TEN = "SELECT * FROM khach_hang WHERE ho_va_ten LIKE ? and trang_thai =1";

    @Override
    public KhachHang create(KhachHang kh) {
        kh.setMa_khach_hang(ma_khachhang_tusinh.generatekhachhang());
        XJdbc.executeUpdate(INSERT,
            kh.getMa_khach_hang(), kh.getHo_va_ten(), kh.getSo_dien_thoai(), kh.getEmail(),
            kh.getGioi_tinh(), kh.getDia_chi(), kh.getNgay_tao(), kh.getNguoi_tao());
        return kh;
    }

    @Override
public void update(KhachHang kh) {
    XJdbc.executeUpdate(UPDATE,
        kh.getHo_va_ten(), kh.getSo_dien_thoai(), kh.getEmail(),
        kh.getGioi_tinh(), kh.getDia_chi(), kh.getNgay_sua(), kh.getNguoi_sua(),
        kh.getMa_khach_hang());
}

@Override
    public void deleteByMaKH(KhachHang kh) {
    XJdbc.executeUpdate(DELETE,
        kh.getMa_khach_hang());
}

    @Override
    public KhachHang findById(int id) {
        List<KhachHang> list = XQuery.getBeanList(KhachHang.class,SELECT_BY_ID, id);
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public List<KhachHang> findAll() {
        return XQuery.getBeanList(KhachHang.class,SELECT_ALL);
    }

    @Override
    public List<KhachHang> findByTen(String ten) {
        return XQuery.getBeanList( KhachHang.class,SELECT_BY_TEN, "%" + ten + "%");
    }

    @Override
    public List<KhachHang> findAllNewestFirst() {
    String sql = "SELECT * FROM khach_hang ORDER BY ngay_tao DESC";
    return XQuery.getBeanList(KhachHang.class, sql);
}

    @Override
    public List<KhachHang> findAllNaturalOrder() {
        String sql = "SELECT * FROM khach_hang ORDER BY id ASC";
    return XQuery.getBeanList(KhachHang.class, sql);
    }
    
    
}
