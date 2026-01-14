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

      public List<lichsuhoadon> selectByIdHoaDon(int idHoaDon) {
        List<lichsuhoadon> list = new ArrayList<>();
        String sql = """
            SELECT lshd.id_hoa_don, nv.ma_nhan_vien, lshd.ngay_tao, lshd.ngay_sua, lshd.mo_ta_hoa_don
            FROM lich_su_hoa_don lshd
            JOIN hoa_don hd ON lshd.id_hoa_don = hd.id
            JOIN nhan_vien nv ON hd.id_nhan_vien = nv.id
            WHERE lshd.id_hoa_don = ?
            ORDER BY lshd.ngay_tao
        """;
        try (
            Connection con = XJdbc.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, idHoaDon);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lichsuhoadon lshd = new lichsuhoadon();
                    lshd.setId_hoa_don(rs.getInt("id_hoa_don"));
                    lshd.setMa_nhan_vien(rs.getString("ma_nhan_vien"));
                    lshd.setNgay_tao(rs.getTimestamp("ngay_tao"));
                    lshd.setNgay_sua(rs.getTimestamp("ngay_sua"));
                    lshd.setMo_ta_hoa_don(rs.getString("mo_ta_hoa_don"));
                    list.add(lshd);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insert(lichsuhoadon lshd) {
        String sql = "INSERT INTO lich_su_hoa_don (id_hoa_don, ngay_tao, ngay_sua, mo_ta_hoa_don) VALUES (?, ?, ?, ?)";
        try (
            Connection con = XJdbc.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, lshd.getId_hoa_don());
            ps.setTimestamp(2, new java.sql.Timestamp(lshd.getNgay_tao().getTime()));
            ps.setTimestamp(3, new java.sql.Timestamp(lshd.getNgay_sua().getTime()));
            ps.setString(4, lshd.getMo_ta_hoa_don());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }}