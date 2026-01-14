/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entity.lichsuhoadon;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import util.XJdbc;
import util.XQuery;


/**
 *
 * @author Admin
 */

public class lichsuhoadondao {

       public List<lichsuhoadon> selectByIdHoaDon(String mahd) {
        List<lichsuhoadon> list = new ArrayList<>();
        String sql = "SELECT nv.ma_nhan_vien, lshd.ngay_tao, lshd.ngay_sua, lshd.mo_ta_hoa_don " +
                     "FROM lich_su_hoa_don lshd " +
                     "JOIN hoa_don hd ON lshd.id_hoa_don = hd.id " +
                     "JOIN nhan_vien nv ON hd.id_nhan_vien = nv.id " +
                     "WHERE lshd.id_hoa_don = ?";

        try {
            ResultSet rs = XJdbc.executeQuery(sql, mahd);
            while (rs.next()) {
                lichsuhoadon lshd = new lichsuhoadon();
                lshd.setMa_nhan_vien(rs.getString(1));
                lshd.setNgay_tao(rs.getDate(2));
                lshd.setNgay_sua(rs.getDate(3));
                lshd.setMo_ta_hoa_don(rs.getString(4));
                list.add(lshd);
            }
            rs.getStatement().getConnection().close(); // đóng kết nối
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
