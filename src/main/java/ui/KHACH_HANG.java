/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package ui;

import DuAn1.dao.impl.GiaoDichDAOImpl;
import DuAn1.dao.impl.KhachHangDAOImpl;
import DuAn1.entity.GiaoDich;
import DuAn1.entity.KhachHang;
import DuAn_1.dao.GiaoDichDAO;
import DuAn_1.dao.KhachHangDAO;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.SwingUtilities;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Admin
 */
public class KHACH_HANG extends javax.swing.JInternalFrame {
    private DefaultTableModel model;
    private GiaoDichDAO giaoDichDAO = new GiaoDichDAOImpl();

    /**
     * Creates new form KHACH_HANG
     */
    private KhachHangDAO dao=new KhachHangDAOImpl();
    public KHACH_HANG() {
        initComponents();
        this.setBorder(javax.swing.BorderFactory.createEmptyBorder(0,0,0,0));
        BasicInternalFrameUI ui=(BasicInternalFrameUI)this.getUI();
        ui.setNorthPane(null);
        List<KhachHang> list=dao.findAll();
        this.fillToTable();
        loadLichSuGiaoDich();
        SwingUtilities.invokeLater(() -> {
            lbTimKiem.requestFocusInWindow();
        });
        txtTim.setText("Tìm kiếm mã KH,tên KH,....");
        txtTim.setForeground(java.awt.Color.GRAY);
        txtMa.setText("###");
    }
    private KhachHang loadForm() {
        KhachHang kh = new KhachHang();
        kh.setMa_khach_hang(txtMa.getText().trim());
        kh.setHo_va_ten(txtTen.getText().trim());
        kh.setSo_dien_thoai(txtSDT.getText().trim());
        kh.setEmail(txtEmail.getText().trim());
        kh.setGioi_tinh(rdoNam.isSelected() ? "Nam" : "Nữ");
        kh.setDia_chi(txtDiaChi.getText().trim());
        kh.setNguoi_tao("admin");
        kh.setNgay_tao(new java.sql.Date(System.currentTimeMillis()));
        return kh;
    }

    private void loadMouse(int row) {
        if (row < 0) {
            return;
        }

        txtMa.setText(tblBang.getValueAt(row, 1).toString());
        txtTen.setText(tblBang.getValueAt(row, 2).toString());
        txtSDT.setText(tblBang.getValueAt(row, 4).toString());
        txtEmail.setText(tblBang.getValueAt(row, 5).toString());

        String gioiTinh = tblBang.getValueAt(row, 3).toString();
        if ("Nam".equalsIgnoreCase(gioiTinh)) {
            rdoNam.setSelected(true);
        } else {
            rdoNu.setSelected(true);
        }

        txtDiaChi.setText(tblBang.getValueAt(row, 6).toString());
    }

    private void clearForm() {
        txtMa.setText("###");
        txtTen.setText("");
        txtSDT.setText("");
        txtEmail.setText("");
        txtDiaChi.setText("");
        buttonGroup1.clearSelection();
        rdoNam.setSelected(true);
    }

    private void fillToTable() {
    DefaultTableModel model = (DefaultTableModel) tblBang.getModel();
    model.setRowCount(0);

    List<KhachHang> list = dao.findAll();
    int stt = 1;
Collections.reverse(list);
    // Bỏ dòng Collections.reverse(list) để không đảo ngược danh sách
    for (KhachHang kh : list) {
        Object[] row = {
            stt ++,  
            kh.getMa_khach_hang(),
            kh.getHo_va_ten(),
            kh.getGioi_tinh(),
            kh.getSo_dien_thoai(),
            kh.getEmail(),
            kh.getDia_chi(),
            kh.getNgay_tao(),
            kh.getNguoi_tao()
        };
        model.addRow(row);
    }
}

    private KhachHang readForm() {
        KhachHang kh = new KhachHang();

        kh.setMa_khach_hang(txtMa.getText().trim());
        kh.setHo_va_ten(txtTen.getText().trim());
        kh.setGioi_tinh(rdoNam.isSelected() ? "Nam" : "Nữ");
        kh.setSo_dien_thoai(txtSDT.getText().trim());
        kh.setEmail(txtEmail.getText());
        kh.setDia_chi(txtDiaChi.getText().trim());
        kh.setNgay_tao(new java.sql.Date(System.currentTimeMillis()));
        kh.setNguoi_tao("admin");

        return kh;
    }
    
    private void timKiem() {
    String keyword = txtTim.getText().trim().toLowerCase();
    DefaultTableModel model = (DefaultTableModel) tblBang.getModel();
    model.setRowCount(0);

    List<KhachHang> danhSach = dao.findAll();
    int stt = 1;

    for (KhachHang kh : danhSach) {
        String MaKH = kh.getMa_khach_hang().toLowerCase();
        String HoTen = kh.getHo_va_ten().toLowerCase();
        String gioiTinh = kh.getGioi_tinh();
        String DiaChi = kh.getDia_chi();
        String email = kh.getEmail();
        String sdt = kh.getSo_dien_thoai();
        
        if (MaKH.toLowerCase().contains(keyword.toLowerCase()) ||
            HoTen.toLowerCase().contains(keyword.toLowerCase()) ||
            DiaChi.toLowerCase().contains(keyword.toLowerCase()) ||
            email.toLowerCase().contains(keyword.toLowerCase()) ||   
            sdt.contains(keyword) ||    
            gioiTinh.toLowerCase().contains(keyword)) {
            
            model.addRow(new Object[]{
                stt++,
                kh.getMa_khach_hang(),
                kh.getHo_va_ten(),
                kh.getGioi_tinh(),
                kh.getSo_dien_thoai(),
                kh.getEmail(),
                kh.getDia_chi()
            });
        }
    }
}
    
    
    private void hienThiLichSuGiaoDichTheoKhachHang(String ma) {
    List<GiaoDich> ls = giaoDichDAO.findBymakh(ma);

    DefaultTableModel model = (DefaultTableModel) tblBangLS.getModel();
    model.setRowCount(0);

    int stt = 1;
    for (GiaoDich gd : ls) {
        model.addRow(new Object[]{
            stt++,
            gd.getHo_va_ten(),
            gd.getMa_hoa_don(),
            gd.getDia_chi(),
            gd.getNgay_tao(),
            dinhDangTienViet(gd.getThanh_tien()),
            gd.getTrang_thai_don_hang()
        });
    }
}

    private String dinhDangTienViet(BigDecimal soTien) {
    if (soTien == null) return "0 VND";

    DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("vi", "VN"));
    symbols.setGroupingSeparator('.'); // Dấu ngăn cách hàng nghìn là dấu chấm

    DecimalFormat formatter = new DecimalFormat("#,###", symbols);
    return formatter.format(soTien) + " VND";
}
    private int findRowIndexById(int id) {
    DefaultTableModel model = (DefaultTableModel) tblBang.getModel();
    for (int i = 0; i < model.getRowCount(); i++) {
        if (((Integer)model.getValueAt(i, 0)) == id) {
            return i;
        }
    }
    return -1;
}
    
    
    private void fillToTableNewestFirst() {
   try {
        List<KhachHang> list = dao.findAllNewestFirst();
        DefaultTableModel model = (DefaultTableModel) tblBang.getModel();
        model.setRowCount(0);  // Xóa dữ liệu cũ
        int stt =1;
        for (KhachHang kh : list) {
            Object[] row = {
                stt ++,
                kh.getMa_khach_hang(),
                kh.getHo_va_ten(),
                kh.getGioi_tinh(),
                kh.getSo_dien_thoai(),
                kh.getEmail(),
                kh.getDia_chi(),
                kh.getNgay_tao(),
                kh.getNguoi_tao()
            };
            model.addRow(row);
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Lỗi khi tải dữ liệu: " + e.getMessage());
    }
}

private void fillToTableNaturalOrder() {
    List<KhachHang> list = dao.findAllNaturalOrder();
    fillTable(list);
}
    
    private void fillTable(List<KhachHang> list) {
    DefaultTableModel model = (DefaultTableModel) tblBang.getModel();
    model.setRowCount(0);
    
    int stt = 1;
    for (KhachHang kh : list) {
        model.addRow(new Object[]{
            stt++,
            kh.getMa_khach_hang(),
            kh.getHo_va_ten(),
            kh.getGioi_tinh(),
            kh.getSo_dien_thoai(),
            kh.getEmail(),
            kh.getDia_chi(),
            new SimpleDateFormat("dd/MM/yyyy").format(kh.getNgay_tao()),
            kh.getNguoi_tao()
        });
    }
}
    
    
    
    private int findRowIndexByMaKH(String maKH) {
    DefaultTableModel model = (DefaultTableModel) tblBang.getModel();
    for (int i = 0; i < model.getRowCount(); i++) {
        String ma = (String) model.getValueAt(i, 0);
        if (ma.equals(maKH)) {
            return i;
        }
    }
    return -1;
}

    
    
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtMa = new javax.swing.JTextField();
        txtTen = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtDiaChi = new javax.swing.JTextField();
        txtSDT = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        lbTimKiem = new javax.swing.JLabel();
        txtTim = new javax.swing.JTextField();
        tab = new javax.swing.JTabbedPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBang = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblBangLS = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        rdoNam = new javax.swing.JRadioButton();
        rdoNu = new javax.swing.JRadioButton();
        btllammoiSPchitiet = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("Mã khách hàng :");

        jLabel2.setText("Tên khách hàng :");

        jLabel4.setText("Email :");

        jLabel5.setText("SĐT :");

        jLabel6.setText("Địa chỉ :");

        jLabel7.setText("Giới tính :");

        txtMa.setEditable(false);

        btnThem.setBackground(new java.awt.Color(255, 153, 102));
        btnThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btnThem.setText("Thêm");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        btnXoa.setBackground(new java.awt.Color(255, 153, 102));
        btnXoa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/xoa.png"))); // NOI18N
        btnXoa.setText("Xóa");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        btnSua.setBackground(new java.awt.Color(255, 153, 102));
        btnSua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/update (1).png"))); // NOI18N
        btnSua.setText("Sửa");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder("Tìm kiếm khách hàng"));

        lbTimKiem.setText("Tìm kiếm :");

        txtTim.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtTim.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtTimFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtTimFocusLost(evt);
            }
        });
        txtTim.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTimKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTim, javax.swing.GroupLayout.PREFERRED_SIZE, 489, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTim, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        tab.setBackground(new java.awt.Color(255, 255, 255));

        tblBang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã khách hàng", "Tên khách hàng", "Giới tính", "SĐT", "Email", "Địa chỉ"
            }
        ));
        tblBang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBangMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                tblBangMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(tblBang);

        tab.addTab("Thông tin khách hàng", jScrollPane1);

        tblBangLS.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Tên khách hàng", "Mã hóa đơn", "Địa chỉ", "Ngày tạo", "Tổng tiền", "Trạng thái"
            }
        ));
        jScrollPane2.setViewportView(tblBangLS);

        tab.addTab("Lịch sử giao dịch", jScrollPane2);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tab, javax.swing.GroupLayout.DEFAULT_SIZE, 1091, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tab, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        buttonGroup1.add(rdoNam);
        rdoNam.setSelected(true);
        rdoNam.setText("Nam");

        buttonGroup1.add(rdoNu);
        rdoNu.setText("Nữ");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(rdoNam)
                .addGap(18, 18, 18)
                .addComponent(rdoNu, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdoNam, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(rdoNu, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        btllammoiSPchitiet.setBackground(new java.awt.Color(255, 153, 102));
        btllammoiSPchitiet.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/reset.png"))); // NOI18N
        btllammoiSPchitiet.setText("Làm mới");
        btllammoiSPchitiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btllammoiSPchitietActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(82, 82, 82)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(297, 297, 297)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtMa, javax.swing.GroupLayout.DEFAULT_SIZE, 248, Short.MAX_VALUE)
                                        .addComponent(txtTen))
                                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(45, 45, 45)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 73, Short.MAX_VALUE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(37, 37, 37)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtEmail)
                            .addComponent(txtDiaChi)
                            .addComponent(txtSDT, javax.swing.GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE))
                        .addGap(71, 71, 71)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnThem, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btllammoiSPchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        jPanel1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {jLabel1, jLabel2});

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtMa)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtTen)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(txtEmail)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtDiaChi)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtSDT))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btllammoiSPchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(33, 33, 33)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(351, Short.MAX_VALUE))
        );

        jPanel1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jLabel1, jLabel2, jLabel4, jLabel5, jLabel6, jLabel7});

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(276, 276, 276))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        try {
        int selectedRow = tblBang.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Vui lòng chọn khách hàng cần sửa.");
            return;
        }

        DefaultTableModel model = (DefaultTableModel) tblBang.getModel();

        // Lấy mã khách hàng từ cột 1 (theo bạn cột 0 là STT)
        String maKhachHangDangSua = String.valueOf(model.getValueAt(selectedRow, 1));

        KhachHang kh = readForm();
        if (kh == null) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Dữ liệu không hợp lệ!");
            return;
        }

        if (kh.getHo_va_ten().trim().isEmpty() ||
            kh.getSo_dien_thoai().trim().isEmpty() ||
            kh.getEmail().trim().isEmpty() ||
            kh.getDia_chi().trim().isEmpty()) {

            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Vui lòng điền đầy đủ thông tin!");
            return;
        }

        if (!kh.getSo_dien_thoai().matches("^\\d{10}$")) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Số điện thoại phải gồm đúng 10 chữ số!");
            return;
        }

        if (!kh.getEmail().matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Email không hợp lệ!");
            return;
        }

        // Kiểm tra trùng thông tin
        List<KhachHang> list = dao.findAll();
        for (KhachHang existing : list) {
            if (existing.getMa_khach_hang().equals(maKhachHangDangSua)) {
                continue;
            }
            if (existing.getEmail().trim().equalsIgnoreCase(kh.getEmail().trim())) {
                JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Email đã tồn tại!");
                return;
            }
            if (existing.getSo_dien_thoai().trim().equals(kh.getSo_dien_thoai().trim())) {
                JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Số điện thoại đã tồn tại!");
                return;
            }
        }

        int confirm = JOptionPane.showConfirmDialog(SwingUtilities.getWindowAncestor(this), "Bạn có chắc chắn muốn sửa thông tin khách hàng này?", "Xác nhận sửa", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        kh.setMa_khach_hang(maKhachHangDangSua);
        kh.setNgay_sua(new java.sql.Date(System.currentTimeMillis()));
        kh.setNguoi_sua("admin");

        dao.update(kh);

        model.setValueAt(kh.getHo_va_ten(), selectedRow, 2);
model.setValueAt(kh.getGioi_tinh(), selectedRow, 3);
model.setValueAt(kh.getSo_dien_thoai(), selectedRow, 4);
model.setValueAt(kh.getEmail(), selectedRow, 5);
model.setValueAt(kh.getDia_chi(), selectedRow, 6);

        tblBang.setRowSelectionInterval(selectedRow, selectedRow);
        tblBang.scrollRectToVisible(tblBang.getCellRect(selectedRow, 0, true));

        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Cập nhật khách hàng thành công!");
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Lỗi khi cập nhật khách hàng: " + e.getMessage());
    }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void tblBangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBangMouseClicked
   int row = tblBang.getSelectedRow();
    if (row == -1) return;
    loadMouse(row);
    if (evt.getClickCount() == 2) {
        try {
            String ten = (String) tblBang.getValueAt(row, 1);
            hienThiLichSuGiaoDichTheoKhachHang(ten);
            tab.setSelectedIndex(1);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Lỗi khi hiển thị lịch sử giao dịch.");
        }
    }
    }//GEN-LAST:event_tblBangMouseClicked

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        try {
        KhachHang kh = readForm();
        if (kh == null) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Dữ liệu không hợp lệ!");
            return;
        }

        if (kh.getHo_va_ten().trim().isEmpty() ||
            kh.getSo_dien_thoai().trim().isEmpty() ||
            kh.getEmail().trim().isEmpty() ||
            kh.getDia_chi().trim().isEmpty()) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Vui lòng điền đầy đủ thông tin!");
            return;
        }

        if (!kh.getSo_dien_thoai().matches("^\\d{10}$")) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Số điện thoại phải gồm đúng 10 chữ số!");
            return;
        }

        if (!kh.getEmail().matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Email không hợp lệ!");
            return;
        }

        List<KhachHang> list = dao.findAll();
        for (KhachHang existing : list) {
            if (existing.getEmail().trim().equalsIgnoreCase(kh.getEmail().trim())) {
                JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Email đã tồn tại!");
                return;
            }
            if (existing.getSo_dien_thoai().trim().equals(kh.getSo_dien_thoai().trim())) {
                JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Số điện thoại đã tồn tại!");
                return;
            }
        }

        int confirm = JOptionPane.showConfirmDialog(SwingUtilities.getWindowAncestor(this), "Bạn có chắc chắn muốn thêm khách hàng mới?", "Xác nhận thêm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        kh.setNgay_tao(new java.sql.Date(System.currentTimeMillis()));
        kh.setNguoi_tao("admin");

        dao.create(kh);

        // ---- Thay vì gọi fillToTableNewestFirst(), ta thêm trực tiếp vào model ----
        DefaultTableModel model = (DefaultTableModel) tblBang.getModel();
        int stt = 1;
        // Tạo mảng Object chứa dữ liệu của 1 dòng theo thứ tự cột
        Object[] rowData = new Object[] {
            stt ++,
            kh.getMa_khach_hang(),
            kh.getHo_va_ten(),
            kh.getGioi_tinh(),
            kh.getSo_dien_thoai(),
            kh.getEmail(),
            kh.getDia_chi(),
            kh.getNgay_tao(),
            kh.getNguoi_tao()
        };

        // Thêm dòng mới vào vị trí đầu tiên
        model.insertRow(0, rowData);

        // Chọn và cuộn tới dòng vừa thêm
        tblBang.setRowSelectionInterval(0, 0);
        tblBang.scrollRectToVisible(tblBang.getCellRect(0, 0, true));

        clearForm();
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Thêm khách hàng thành công!");
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Lỗi khi thêm khách hàng: " + e.getMessage());
    }
        fillToTable();
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        int row = tblBang.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Vui lòng chọn khách hàng cần xóa.");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(SwingUtilities.getWindowAncestor(this), "Bạn có chắc chắn muốn xóa khách hàng này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        // Lấy mã khách hàng từ cột 1 (cột 0 là STT)
        KhachHang kh = readForm();
        dao.deleteByMaKH(kh);  // Chỉ cập nhật trạng thái, không xóa thật
        fillToTable();                  // Load lại bảng, khách hàng đã xóa sẽ không hiện nữa
        clearForm();
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Xóa khách hàng thành công!");
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Lỗi khi xóa khách hàng!");
    }

    }//GEN-LAST:event_btnXoaActionPerformed

    private void txtTimFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTimFocusGained
        // TODO add your handling code here:
        if (txtTim.getText().equals("Tìm kiếm mã KH,tên KH,....")) {
    txtTim.setText("");
        txtTim.setForeground(java.awt.Color.BLACK);
    }
    }//GEN-LAST:event_txtTimFocusGained

    private void txtTimFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTimFocusLost
        // TODO add your handling code here:
        if (txtTim.getText().isEmpty()) {
    txtTim.setText("Tìm kiếm mã KH,tên KH,....");
        txtTim.setForeground(java.awt.Color.GRAY);
    }
    }//GEN-LAST:event_txtTimFocusLost

    private void txtTimKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTimKeyReleased
        // TODO add your handling code here:
        timKiem();
    }//GEN-LAST:event_txtTimKeyReleased

    private void btllammoiSPchitietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btllammoiSPchitietActionPerformed
        // TODO add your handling code here:
        this.clearForm();
    }//GEN-LAST:event_btllammoiSPchitietActionPerformed

    private void tblBangMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBangMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_tblBangMouseReleased

    public void loadLichSuGiaoDich() {
        GiaoDichDAO dao = new GiaoDichDAOImpl();
        List<GiaoDich> list = dao.findAll();

        DefaultTableModel model = (DefaultTableModel) tblBangLS.getModel();
        model.setRowCount(0);

        for (GiaoDich gd : list) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            model.addRow(new Object[]{
                gd.getId(),
                gd.getHo_va_ten(),
                gd.getMa_hoa_don(),
                gd.getDia_chi(),
                gd.getNgay_tao()!= null ? sdf.format(gd.getNgay_tao()) : "",
                gd.getThanh_tien(),
                gd.getTrang_thai_don_hang()
            });
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btllammoiSPchitiet;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lbTimKiem;
    private javax.swing.JRadioButton rdoNam;
    private javax.swing.JRadioButton rdoNu;
    private javax.swing.JTabbedPane tab;
    private javax.swing.JTable tblBang;
    private javax.swing.JTable tblBangLS;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtMa;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtTen;
    private javax.swing.JTextField txtTim;
    // End of variables declaration//GEN-END:variables
}
