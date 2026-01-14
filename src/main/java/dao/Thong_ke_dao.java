package dao;

import entity.hoadon;
import entyti.thong_ke_entyti;
import entyti.thongke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JPanel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import util.XJdbc;
import util.XQuery;

public class Thong_ke_dao {
 public List<thong_ke_entyti>getAllthong_ke(){
        String getAllthong_kesql="SELECT sp.ten_san_pham, SUM(ct.so_luong) AS so_luong, SUM(ct.thanh_tien) AS tong_tien \n" +
"       FROM hoa_don hd\n" +
"         JOIN hoa_don_chi_tiet ct ON hd.id = ct.id_hoa_don \n" +
"\n" +
"          JOIN san_pham sp ON ct.id_chi_tiet_san_pham = sp.id \n" +
"           where trang_thai_don_hang like N'Đã thanh toán' GROUP BY sp.ten_san_pham";
        return XQuery.getBeanList(thong_ke_entyti.class, getAllthong_kesql);
    }
public List<thongke>getAlldoanhthu(){
    String getAllhoadonsql="select hd.ma_hoa_don,hd.ngay_nhan_hang,hd.thanh_tien from hoa_don hd where trang_thai_don_hang like N'Đã thanh toán' ";
    return XQuery.getBeanList(thongke.class, getAllhoadonsql);
    }
 
  public BigDecimal getTongTien(Date tuNgay, Date denNgay) {
        String sql = "SELECT SUM(thanh_tien)\n" +
"FROM hoa_don\n" +
"WHERE ngay_tao BETWEEN ? AND ?\n" +
"  and trang_thai_don_hang like N'Đã thanh toán'";
        try (Connection con = XJdbc.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, new java.sql.Date(tuNgay.getTime()));
            ps.setDate(2, new java.sql.Date(denNgay.getTime()));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                BigDecimal result = rs.getBigDecimal(1);
                return result != null ? result : BigDecimal.ZERO;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BigDecimal.ZERO;
    }

    public int getSoLuongSanPham(Date tuNgay, Date denNgay) {
         String sql = "SELECT SUM(ct.so_luong) AS tong_so_luong " +
                 "FROM hoa_don_chi_tiet ct " +
                 "JOIN hoa_don hd ON ct.id_hoa_don = hd.id " +
                 "WHERE hd.ngay_tao BETWEEN ? AND ? and hd.trang_thai_don_hang like N'Đã thanh toán'";
        try (Connection con = XJdbc.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, new java.sql.Date(tuNgay.getTime()));
            ps.setDate(2, new java.sql.Date(denNgay.getTime()));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1); // Nếu null thì tự về 0
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getSoLuongHoaDon(Date tuNgay, Date denNgay) {
        String sql = "SELECT COUNT(*) FROM hoa_don WHERE ngay_tao BETWEEN ? AND ? and trang_thai_don_hang like N'Đã thanh toán'";
        try (Connection con = XJdbc.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, new java.sql.Date(tuNgay.getTime()));
            ps.setDate(2, new java.sql.Date(denNgay.getTime()));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    public BigDecimal getTongTienTheoNam(int nam) {
        String sql = "SELECT SUM(thanh_tien) FROM hoa_don WHERE YEAR(ngay_tao) = ? and trang_thai_don_hang like N'Đã thanh toán'";
        try (Connection cn = XJdbc.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, nam);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getBigDecimal(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BigDecimal.ZERO;
    }

 public int getTongSanPhamTheoNam(int nam) {
    String sql = "SELECT SUM(ct.so_luong) AS tong_so_luong " +
                 "FROM hoa_don_chi_tiet ct " +
                 "JOIN hoa_don hd ON ct.id_hoa_don = hd.id " +
                 "WHERE YEAR(hd.ngay_tao) = ? and hd.trang_thai_don_hang like N'Đã thanh toán'";
    try (Connection cn = XJdbc.getConnection();
         PreparedStatement ps = cn.prepareStatement(sql)) {
        ps.setInt(1, nam);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) return rs.getInt(1);
    } catch (Exception e) {
        e.printStackTrace();
    }
    return 0;
}

    public int getTongHoaDonTheoNam(int nam) {
        String sql = "SELECT COUNT(*) FROM hoa_don WHERE YEAR(ngay_tao) = ? and trang_thai_don_hang like N'Đã thanh toán'";
        try (Connection cn = XJdbc.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, nam);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

   public DefaultCategoryDataset getDatasetDoanhThuTheoThang(int nam) {
    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
    Map<Integer, BigDecimal> mapDoanhThu = layDuLieuDoanhThuTheoThang(nam); // Lấy từ DB, theo tháng

    for (int thang = 1; thang <= 12; thang++) {
        BigDecimal doanhThu = mapDoanhThu.getOrDefault(thang, BigDecimal.ZERO);
        dataset.addValue(doanhThu, "Doanh thu", "Th" + thang);
    }

    return dataset;
}

    // Biểu đồ theo ngày trong tháng + năm
public DefaultCategoryDataset getDatasetDoanhThuTheoNgay(int thang, int nam) {
    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
    Map<Integer, BigDecimal> mapDoanhThu = layDuLieuDoanhThuTheoNgay(thang, nam); // Lấy từ DB, theo ngày

    int soNgay = YearMonth.of(nam, thang).lengthOfMonth();

    for (int ngay = 1; ngay <= soNgay; ngay++) {
        BigDecimal doanhThu = mapDoanhThu.getOrDefault(ngay, BigDecimal.ZERO);
        dataset.addValue(doanhThu, "Doanh thu", "" + ngay);
    }

    return dataset;
}
public Map<Integer, BigDecimal> layDuLieuDoanhThuTheoThang(int nam) {
    Map<Integer, BigDecimal> map = new HashMap<>();

    String sql = "SELECT MONTH(ngay_tao) AS thang, SUM(thanh_tien) AS doanh_thu " +
                 "FROM hoa_don " +
                 "WHERE YEAR(ngay_tao) = ? and trang_thai_don_hang like N'Đã thanh toán'" +
                 "GROUP BY MONTH(ngay_tao)";

    try (Connection conn = XJdbc.getConnection(); 
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, nam);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int thang = rs.getInt("thang");
                BigDecimal doanhThu = rs.getBigDecimal("doanh_thu");
                map.put(thang, doanhThu);
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return map;
}

public Map<Integer, BigDecimal> layDuLieuDoanhThuTheoNgay(int thang, int nam) {
    Map<Integer, BigDecimal> map = new HashMap<>();

    String sql = "SELECT DAY(ngay_tao) AS ngay, SUM(thanh_tien) AS doanh_thu " +
                 "FROM hoa_don " +
                 "WHERE MONTH(ngay_tao) = ? AND YEAR(ngay_tao) = ? and trang_thai_don_hang like N'Đã thanh toán'" +
                 "GROUP BY DAY(ngay_tao)";

    try (Connection conn = XJdbc.getConnection(); 
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, thang);
        ps.setInt(2, nam);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int ngay = rs.getInt("ngay");
                BigDecimal doanhThu = rs.getBigDecimal("doanh_thu");
                map.put(ngay, doanhThu);
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return map;
}
    public void veBieuDoTongHop(JPanel panel, Integer thang, int nam) {
        DefaultCategoryDataset dataset;
        String title;
        String xAxisLabel;
        if (thang == null) {
            dataset = getDatasetDoanhThuTheoThang(nam);
            title = "Doanh thu năm " + nam;
            xAxisLabel = "Tháng";
        } else {
            dataset = getDatasetDoanhThuTheoNgay(thang, nam);
            title = "Doanh thu tháng " + thang + "/" + nam;
            xAxisLabel = "Ngày";
        }
        JFreeChart chart = ChartFactory.createBarChart(
            title,
            xAxisLabel,
            "Doanh thu (VNĐ)",
            dataset,
            PlotOrientation.VERTICAL,
            false,
            true,
            false
        );
    // Tùy chỉnh giao diện đẹp
    CategoryPlot plot = chart.getCategoryPlot();
    plot.setBackgroundPaint(Color.WHITE);
    plot.setRangeGridlinePaint(Color.LIGHT_GRAY);
    plot.setDomainGridlinePaint(Color.LIGHT_GRAY);
    BarRenderer renderer = new BarRenderer();
    renderer.setSeriesPaint(0, new Color(40, 120, 220));
    renderer.setMaximumBarWidth(0.2);
    plot.setRenderer(renderer);
    chart.getTitle().setPaint(new Color(30, 30, 30));
    chart.setBackgroundPaint(Color.WHITE);
    ChartPanel chartPanel = new ChartPanel(chart);
    chartPanel.setPreferredSize(new Dimension(900, 300));
    panel.removeAll();
    panel.setLayout(new BorderLayout());
    panel.add(chartPanel, BorderLayout.CENTER);
    panel.validate();
    panel.repaint();
    }
    
public List<thongke> getHoaDonTheoNgay(Date tuNgay, Date denNgay) {
    List<thongke> list = new ArrayList<>();
    String sql = "SELECT ma_hoa_don, ngay_nhan_hang, thanh_tien FROM hoa_don "
               + "WHERE ngay_tao BETWEEN ? AND ? and trang_thai_don_hang like N'Đã thanh toán'";

    try (Connection con = XJdbc.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setDate(1, tuNgay);
        ps.setDate(2, denNgay);

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            thongke tk = new thongke();
            tk.setMa_hoa_don(rs.getString("ma_hoa_don"));
            tk.setNgay_nhan_hang(rs.getDate("ngay_nhan_hang"));
            tk.setThanh_tien(rs.getBigDecimal("thanh_tien"));
            // Lọc lại theo ngày nhận hàng nằm trong khoảng đã chọn
            java.util.Date ngayNhan = tk.getNgay_nhan_hang();
            if (ngayNhan != null && !ngayNhan.before(tuNgay) && !ngayNhan.after(denNgay)) {
                list.add(tk);
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
public List<Object[]> getsanphambanchay(int nam) {
    List<Object[]> list = new ArrayList<>();
    String sql = "SELECT sp.ten_san_pham, SUM(hdct.so_luong * hdct.don_gia) AS doanh_thu\n" +
"FROM hoa_don hd\n" +
"JOIN hoa_don_chi_tiet hdct ON hd.id = hdct.id_hoa_don\n" +
"JOIN chi_tiet_san_pham ctsp ON hdct.id_chi_tiet_san_pham = ctsp.id\n" +
"JOIN san_pham sp ON ctsp.id_san_pham = sp.id\n" +
"WHERE YEAR(hd.ngay_nhan_hang) = ?\n" +
"GROUP BY sp.ten_san_pham\n" +
"ORDER BY doanh_thu DESC";
    try (Connection con = XJdbc.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)){
        ps.setInt(1, nam);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            String tenSP = rs.getString(1);
            double doanhThu = rs.getDouble(2);
            list.add(new Object[]{ tenSP, doanhThu });
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
 // Dataset doanh thu theo ngày trong khoảng thời gian
public DefaultCategoryDataset getDatasetDoanhThuTheoKhoangNgay(Date tuNgay, Date denNgay) {
    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
    String sql = "SELECT ngay_nhan_hang, SUM(thanh_tien) AS doanh_thu " +
                 "FROM hoa_don WHERE ngay_nhan_hang BETWEEN ? AND ? and trang_thai_don_hang like N'Đã thanh toán' " +
                 "GROUP BY ngay_nhan_hang ORDER BY ngay_nhan_hang";
    try (Connection con = XJdbc.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setDate(1, tuNgay);
        ps.setDate(2, denNgay);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            String ngay = rs.getDate("ngay_nhan_hang").toString();
            BigDecimal doanhThu = rs.getBigDecimal("doanh_thu");
            dataset.addValue(doanhThu, "Doanh thu", ngay);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return dataset;
}

// Lấy sản phẩm bán chạy theo khoảng ngày
public List<Object[]> getSanPhamBanChayTheoKhoangNgay(Date tuNgay, Date denNgay) {
    List<Object[]> list = new ArrayList<>();
    String sql = "SELECT sp.ten_san_pham, SUM(hdct.so_luong * hdct.don_gia) AS doanh_thu " +
                 "FROM hoa_don hd " +
                 "JOIN hoa_don_chi_tiet hdct ON hd.id = hdct.id_hoa_don " +
                 "JOIN chi_tiet_san_pham ctsp ON hdct.id_chi_tiet_san_pham = ctsp.id " +
                 "JOIN san_pham sp ON ctsp.id_san_pham = sp.id " +
                 "WHERE hd.ngay_nhan_hang BETWEEN ? AND ? " +
                 "GROUP BY sp.ten_san_pham " +
                 "ORDER BY doanh_thu DESC";
    try (Connection con = XJdbc.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setDate(1, tuNgay);
        ps.setDate(2, denNgay);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            String tenSP = rs.getString(1);
            double doanhThu = rs.getDouble(2);
            list.add(new Object[]{ tenSP, doanhThu });
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
} 
   
}
