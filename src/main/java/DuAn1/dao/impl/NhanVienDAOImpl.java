package DuAn1.dao.impl;




import java.util.List;
import DuAn1.entity.NhanVien;

import class_ma_TU_sinh.ma_tusinh_nhanvien;
import DuAn_1.dao.NhanVienDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import util.XJdbc;
import util.XQuery;
import java.sql.SQLException;

public class NhanVienDAOImpl implements NhanVienDAO {

    private final String FIND_ALL_SQL = "SELECT * FROM nhan_vien";
    private final String FIND_BY_ID = "SELECT * FROM nhan_vien WHERE ma_nhan_vien = ?";
    private final String FIND_BY_MANV = "SELECT * FROM nhan_vien WHERE ma_nhan_vien = ?";
    private final String findByTen = "SELECT * FROM nhan_vien WHERE ho_va_ten like ?";
    private final String FIND_BY_USERNAME = "SELECT * FROM nhan_vien WHERE ten_dang_nhap = ?";
    
    private final String CREATE_SQL = "INSERT INTO nhan_vien (ma_nhan_vien, ho_va_ten, Chuc_vu, ngay_sinh, gioi_tinh, trang_thai, dia_chi, can_cuoc, email, so_dien_thoai, ngay_tuyen_dung, ten_dang_nhap, mat_khau, anh, ngay_tao, ngay_sua, nguoi_tao, nguoi_sua) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private final String UPDATE_SQL = "UPDATE nhan_vien SET ho_va_ten=?, Chuc_vu=?, ngay_sinh=?, gioi_tinh=?, trang_thai=?, dia_chi=?, can_cuoc=?, email=?, so_dien_thoai=?, ngay_tuyen_dung=?, ten_dang_nhap=?, mat_khau=?, anh=?, ngay_tao=?, ngay_sua=?, nguoi_tao=?, nguoi_sua=? WHERE ma_nhan_vien = ?";

    private final String DELETE_SQL = "DELETE FROM nhan_vien WHERE ma_nhan_vien=?";

    @Override
    public NhanVien create(NhanVien nv) {
        nv.setMa_nhan_vien(ma_tusinh_nhanvien.generatenhanvien());
        Object[] values = {
            nv.getMa_nhan_vien(), nv.getHo_va_ten(), nv.isChuc_vu(), nv.getNgay_sinh(), nv.getGioi_tinh(),
            nv.isTrang_thai(), nv.getDia_chi(), nv.getCan_cuoc(), nv.getEmail(), nv.getSo_dien_thoai(),
            nv.getNgay_tuyen_dung(), nv.getTen_dang_nhap(), nv.getMat_khau(), nv.getAnh(), nv.getNgay_tao(),
            nv.getNgay_sua(), nv.getNguoi_sua(), nv.getNguoi_sua()
        };
        XJdbc.executeUpdate(CREATE_SQL, values);
        return nv;
    }

    @Override
    public void update(NhanVien nv) {
        Object[] values = {
            nv.getHo_va_ten(), nv.isChuc_vu(), nv.getNgay_sinh(), nv.getGioi_tinh(),
            nv.isTrang_thai(), nv.getDia_chi(), nv.getCan_cuoc(), nv.getEmail(), nv.getSo_dien_thoai(),
            nv.getNgay_tuyen_dung(), nv.getTen_dang_nhap(), nv.getMat_khau(), nv.getAnh(), nv.getNgay_tao(),
            nv.getNgay_sua(), nv.getNguoi_sua(), nv.getNguoi_sua(),nv.getMa_nhan_vien()
        };
        XJdbc.executeUpdate(UPDATE_SQL, values);
    }

    @Override
    public void deleteByMaNhanVien(String ma) {
        XJdbc.executeUpdate(DELETE_SQL, ma);
    }

    @Override
    public NhanVien findById(String ma) {
        return XQuery.getSingleBean(NhanVien.class, FIND_BY_ID, ma);
    }

    @Override
    public List<NhanVien> findAll() {
        return XQuery.getBeanList(NhanVien.class, FIND_ALL_SQL);
    }

     @Override
        public List<NhanVien> findByTen(String keyword) {
            return XQuery.getBeanList(NhanVien.class, findByTen, "%" + keyword + "%");
        }

    @Override
    public NhanVien findByMaNhanVien(String ma) {
        return XQuery.getSingleBean(NhanVien.class, FIND_BY_MANV, ma);
    }
    
    @Override
public String layMatKhauTheoMa(String maNV) {
    String sql = "SELECT matkhau FROM nhan_vien WHERE manhanvien = ?";
    try (
        Connection conn = XJdbc.openConnection();
        PreparedStatement ps = conn.prepareStatement(sql)
    ) {
        ps.setString(1, maNV);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getString("matkhau");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}


private NhanVien readFromResultSet(ResultSet rs) throws SQLException {
    NhanVien nv = new NhanVien();
    nv.setMa_nhan_vien(rs.getString("ma_nhan_vien"));
    nv.setHo_va_ten(rs.getString("ho_va_ten"));
    nv.setChuc_vu(rs.getBoolean("Chuc_vu"));
    nv.setNgay_sinh(rs.getDate("ngay_sinh"));
    nv.setGioi_tinh(rs.getString("gioi_tinh"));
    nv.setTrang_thai(rs.getBoolean("trang_thai"));
    nv.setDia_chi(rs.getString("dia_chi"));
    nv.setCan_cuoc(rs.getString("can_cuoc"));
    nv.setEmail(rs.getString("email"));
    nv.setSo_dien_thoai(rs.getString("so_dien_thoai"));
    nv.setNgay_tuyen_dung(rs.getDate("ngay_tuyen_dung"));
    nv.setTen_dang_nhap(rs.getString("ten_dang_nhap"));
    nv.setMat_khau(rs.getString("mat_khau"));
    nv.setAnh(rs.getString("anh"));
    nv.setNgay_tao(rs.getTimestamp("ngay_tao"));
    nv.setNgay_sua(rs.getTimestamp("ngay_sua"));
    nv.setNguoi_tao(rs.getString("nguoi_tao"));
    nv.setNguoi_sua(rs.getString("nguoi_sua"));
    return nv;
}




public NhanVien findByUsername(String username) {
    try {
        ResultSet rs = XJdbc.executeQuery(FIND_BY_USERNAME, username);
        if (rs.next()) {
            return readFromResultSet(rs);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}


@Override
public NhanVien findByUsernameAndPassword(String username, String password) {
    String sql = "SELECT * FROM nhan_vien WHERE ten_dang_nhap = ? AND mat_khau = ?";
    try {
        ResultSet rs = XJdbc.executeQuery(sql, username, password);
        if (rs.next()) {
            return NhanVien.builder()
                .id(rs.getInt("id"))
                .ten_dang_nhap(rs.getString("ten_dang_nhap"))
                .mat_khau(rs.getString("mat_khau"))
                .ho_va_ten(rs.getString("ho_va_ten"))
                .trang_thai(rs.getBoolean("trang_thai"))
                .Chuc_vu(rs.getBoolean("chuc_vu"))
                .anh(rs.getString("anh"))
                .build();
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}

@Override
public NhanVien findByEmail(String email) {
    String sql = "SELECT * FROM nhan_vien WHERE email = ?";
    ResultSet rs = XJdbc.executeQuery(sql, email.toLowerCase());
    try {
        if (rs.next()) {
            NhanVien nv = new NhanVien();
            nv.setMa_nhan_vien(rs.getString("ma_nhan_vien"));
            nv.setHo_va_ten(rs.getString("ho_va_ten"));
            nv.setTen_dang_nhap(rs.getString("ten_dang_nhap"));
            nv.setMat_khau(rs.getString("mat_khau"));
            nv.setEmail(rs.getString("email"));
            return nv;
        }
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        try {
            rs.getStatement().getConnection().close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    return null;
}
}





   